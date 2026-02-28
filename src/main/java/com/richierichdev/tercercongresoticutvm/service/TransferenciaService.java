package com.richierichdev.tercercongresoticutvm.service;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.richierichdev.tercercongresoticutvm.dto.CrearTransferenciaRequest;
import com.richierichdev.tercercongresoticutvm.dto.CuentaResponse;
import com.richierichdev.tercercongresoticutvm.dto.RechazarTransferenciaRequest;
import com.richierichdev.tercercongresoticutvm.dto.TransferenciaResponse;
import com.richierichdev.tercercongresoticutvm.exception.BusinessException;
import com.richierichdev.tercercongresoticutvm.model.CuentaStatus;
import com.richierichdev.tercercongresoticutvm.model.Transferencia;
import com.richierichdev.tercercongresoticutvm.model.TransferenciaStatus;
import com.richierichdev.tercercongresoticutvm.repository.CuentaRepository;
import com.richierichdev.tercercongresoticutvm.repository.TransferenciaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TransferenciaService {

  private static final BigDecimal LIMITE_POR_OPERACION = new BigDecimal("10000.00");

  private final CuentaRepository cuentaRepository;
  private final TransferenciaRepository transferenciaRepository;

  public List<CuentaResponse> listarCuentas() {
    return cuentaRepository.findAll().stream()
        .map(c -> new CuentaResponse(c.getId(), c.getAlias(), c.getSaldo(), c.getStatus()))
        .toList();
  }

  public List<TransferenciaResponse> listarTransferencias() {
    return transferenciaRepository.findAll().stream()
        .map(this::toResponse)
        .toList();
  }

  public TransferenciaResponse crearTransferencia(CrearTransferenciaRequest req) {
    validarReglasBasicas(req.origenId(), req.destinoId(), req.monto());

    var t = Transferencia.builder()
        .cuentaOrigenId(req.origenId())
        .cuentaDestinoId(req.destinoId())
        .monto(req.monto())
        .concepto(req.concepto())
        .estatus(TransferenciaStatus.SOLICITADA)
        .fechaCreacion(OffsetDateTime.now())
        .build();

    return toResponse(transferenciaRepository.save(t));
  }

  @Transactional
  public TransferenciaResponse autorizar(Long transferenciaId) {
    var t = transferenciaRepository.findById(transferenciaId)
        .orElseThrow(() -> new BusinessException("Transferencia no encontrada"));

    if (t.getEstatus() != TransferenciaStatus.SOLICITADA) {
      throw new BusinessException("La transferencia ya fue decidida. Estatus actual: " + t.getEstatus());
    }

    var origen = cuentaRepository.findById(t.getCuentaOrigenId())
        .orElseThrow(() -> new BusinessException("Cuenta origen no existe"));
    var destino = cuentaRepository.findById(t.getCuentaDestinoId())
        .orElseThrow(() -> new BusinessException("Cuenta destino no existe"));

    if (origen.getStatus() != CuentaStatus.ACTIVA) {
      throw new BusinessException("Cuenta origen no está ACTIVA");
    }

    if (t.getMonto().compareTo(LIMITE_POR_OPERACION) > 0) {
      throw new BusinessException("Monto excede el límite por operación: " + LIMITE_POR_OPERACION);
    }

    if (origen.getSaldo().compareTo(t.getMonto()) < 0) {
      throw new BusinessException("Saldo insuficiente en cuenta origen");
    }

    // Movimiento (simulación bancaria interna)
    origen.setSaldo(origen.getSaldo().subtract(t.getMonto()));
    destino.setSaldo(destino.getSaldo().add(t.getMonto()));
    cuentaRepository.save(origen);
    cuentaRepository.save(destino);

    t.setEstatus(TransferenciaStatus.AUTORIZADA);
    t.setFechaDecision(OffsetDateTime.now());
    t.setMotivoRechazo(null);

    return toResponse(transferenciaRepository.save(t));
  }

  public TransferenciaResponse rechazar(Long transferenciaId, RechazarTransferenciaRequest req) {
    var t = transferenciaRepository.findById(transferenciaId)
        .orElseThrow(() -> new BusinessException("Transferencia no encontrada"));

    if (t.getEstatus() != TransferenciaStatus.SOLICITADA) {
      throw new BusinessException("La transferencia ya fue decidida. Estatus actual: " + t.getEstatus());
    }

    t.setEstatus(TransferenciaStatus.RECHAZADA);
    t.setMotivoRechazo(req.motivo());
    t.setFechaDecision(OffsetDateTime.now());

    return toResponse(transferenciaRepository.save(t));
  }

  private void validarReglasBasicas(Long origenId, Long destinoId, BigDecimal monto) {
    if (origenId.equals(destinoId)) {
      throw new BusinessException("La cuenta origen y destino no pueden ser la misma");
    }
    if (monto.compareTo(BigDecimal.ZERO) <= 0) {
      throw new BusinessException("Monto debe ser mayor a 0");
    }
  }

  private TransferenciaResponse toResponse(Transferencia t) {
    return new TransferenciaResponse(
        t.getId(),
        t.getCuentaOrigenId(),
        t.getCuentaDestinoId(),
        t.getMonto(),
        t.getConcepto(),
        t.getEstatus(),
        t.getMotivoRechazo(),
        t.getFechaCreacion(),
        t.getFechaDecision()
    );
  }
}
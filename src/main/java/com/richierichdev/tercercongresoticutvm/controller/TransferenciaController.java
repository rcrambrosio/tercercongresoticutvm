package com.richierichdev.tercercongresoticutvm.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.richierichdev.tercercongresoticutvm.dto.CrearTransferenciaRequest;
import com.richierichdev.tercercongresoticutvm.dto.RechazarTransferenciaRequest;
import com.richierichdev.tercercongresoticutvm.dto.TransferenciaResponse;
import com.richierichdev.tercercongresoticutvm.service.TransferenciaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/transferencias")
@RequiredArgsConstructor
@Tag(name = "Transferencias", description = "Operaciones para solicitar, autorizar o rechazar transferencias bancarias.")
public class TransferenciaController {

  private final TransferenciaService service;

  @Operation(
      summary = "Crear transferencia",
      description = """
          Registra una transferencia en estatus SOLICITADA.
          La autorización se realiza en un endpoint separado.
          """
  )
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Transferencia creada (SOLICITADA)"),
      @ApiResponse(responseCode = "400", description = "Solicitud inválida (validación)"),
      @ApiResponse(responseCode = "422", description = "Regla de negocio violada (ej. cuentas inexistentes)")
  })
  @PostMapping
  public TransferenciaResponse crear(@RequestBody @Valid CrearTransferenciaRequest req) {
    return service.crearTransferencia(req);
  }

  @Operation(
      summary = "Autorizar transferencia",
      description = """
          Autoriza una transferencia SOLICITADA aplicando reglas:
          cuenta origen activa, saldo suficiente, límite por operación y que no haya sido decidida.
          """
  )
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Transferencia AUTORIZADA"),
      @ApiResponse(responseCode = "422", description = "Regla de negocio violada (ej. saldo insuficiente, límite excedido, ya decidida)")
  })
  @PostMapping("/{id}/autorizar")
  public TransferenciaResponse autorizar(@PathVariable Long id) {
    return service.autorizar(id);
  }

  @Operation(
      summary = "Rechazar transferencia",
      description = "Rechaza una transferencia SOLICITADA y registra el motivo del rechazo."
  )
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Transferencia RECHAZADA"),
      @ApiResponse(responseCode = "400", description = "Solicitud inválida (validación)"),
      @ApiResponse(responseCode = "422", description = "Regla de negocio violada (ej. ya decidida o no existe)")
  })
  @PostMapping("/{id}/rechazar")
  public TransferenciaResponse rechazar(@PathVariable Long id,
                                       @RequestBody @Valid RechazarTransferenciaRequest req) {
    return service.rechazar(id, req);
  }

  @Operation(
      summary = "Listar transferencias",
      description = "Devuelve todas las transferencias registradas en la demo."
  )
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Listado de transferencias")
  })
  @GetMapping
  public List<TransferenciaResponse> listar() {
    return service.listarTransferencias();
  }
}
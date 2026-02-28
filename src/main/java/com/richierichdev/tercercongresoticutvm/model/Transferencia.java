package com.richierichdev.tercercongresoticutvm.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "transferencia")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Transferencia {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false)
  private Long cuentaOrigenId;

  @Column(nullable = false)
  private Long cuentaDestinoId;

  @Column(nullable = false, precision = 19, scale = 2)
  private BigDecimal monto;

  @Column(nullable = false)
  private String concepto;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private TransferenciaStatus estatus;

  @Column
  private String motivoRechazo;

  @Column(nullable = false)
  private OffsetDateTime fechaCreacion;

  @Column
  private OffsetDateTime fechaDecision;
}
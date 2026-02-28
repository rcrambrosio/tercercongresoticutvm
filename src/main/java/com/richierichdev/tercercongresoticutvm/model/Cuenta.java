package com.richierichdev.tercercongresoticutvm.model;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "cuenta")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Cuenta {

  @Id
  private Long id;

  @Column(nullable = false)
  private String alias;

  @Column(nullable = false, precision = 19, scale = 2)
  private BigDecimal saldo;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false)
  private CuentaStatus status;
}
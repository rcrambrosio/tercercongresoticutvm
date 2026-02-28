package com.richierichdev.tercercongresoticutvm.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.richierichdev.tercercongresoticutvm.model.Cuenta;

public interface CuentaRepository extends JpaRepository<Cuenta, Long> {}
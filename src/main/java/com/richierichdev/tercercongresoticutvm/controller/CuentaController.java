package com.richierichdev.tercercongresoticutvm.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.richierichdev.tercercongresoticutvm.dto.CuentaResponse;
import com.richierichdev.tercercongresoticutvm.service.TransferenciaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/cuentas")
@RequiredArgsConstructor
@Tag(name = "Cuentas", description = "Operaciones de consulta de cuentas bancarias.")
public class CuentaController {

  private final TransferenciaService service;

  @Operation(
      summary = "Listar cuentas",
      description = "Devuelve las cuentas precargadas (demo) con su saldo y estatus."
  )
  @ApiResponses({
      @ApiResponse(responseCode = "200", description = "Listado de cuentas")
  })
  @GetMapping
  public List<CuentaResponse> listar() {
    return service.listarCuentas();
  }
}
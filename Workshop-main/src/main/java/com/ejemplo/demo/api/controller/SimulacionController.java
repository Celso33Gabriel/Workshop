package com.ejemplo.demo.api.controller;

import com.ejemplo.demo.api.dto.PrestamoRequest;
import com.ejemplo.demo.api.dto.PrestamoResponse;
import com.ejemplo.demo.domain.service.SimuladorService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/simulaciones")
public class SimulacionController {

    private final SimuladorService simuladorService;

    public SimulacionController(SimuladorService simuladorService) {
        this.simuladorService = simuladorService;
    }

    @PostMapping("/prestamo")
    public PrestamoResponse simularPrestamo(@Valid @RequestBody PrestamoRequest request) {
        return simuladorService.simular(request);
    }
}
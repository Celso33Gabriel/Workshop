package com.ejemplo.demo.api.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record PrestamoRequest(
    @NotNull @Positive BigDecimal monto,
    @NotNull @Positive BigDecimal tasaAnual,
    @Min(1) @Max(360) int meses
) {}
package com.ejemplo.demo.domain.service;

import com.ejemplo.demo.api.dto.PrestamoRequest;
import com.ejemplo.demo.api.dto.PrestamoResponse;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;

@Service
public class SimuladorService {

    public PrestamoResponse simular(PrestamoRequest request) {
        BigDecimal p = request.monto();  
        BigDecimal r = request.tasaAnual()
                .divide(new BigDecimal("12"), 10, RoundingMode.HALF_UP)
                .divide(new BigDecimal("100"), 10, RoundingMode.HALF_UP);
        
        int n = request.meses();


        BigDecimal unoMasR = BigDecimal.ONE.add(r);
        BigDecimal factor = unoMasR.pow(n, MathContext.DECIMAL128);

        BigDecimal numerador = r.multiply(factor);
        BigDecimal denominador = factor.subtract(BigDecimal.ONE);
        BigDecimal cuota = p.multiply(numerador).divide(denominador, 2, RoundingMode.HALF_UP);

        BigDecimal totalPagar = cuota.multiply(new BigDecimal(n)).setScale(2, RoundingMode.HALF_UP);
        BigDecimal interesTotal = totalPagar.subtract(p).setScale(2, RoundingMode.HALF_UP);

        return new PrestamoResponse(cuota, interesTotal, totalPagar);
    }
}
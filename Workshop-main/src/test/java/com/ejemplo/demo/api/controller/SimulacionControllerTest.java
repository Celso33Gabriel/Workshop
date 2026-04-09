package com.ejemplo.demo.api.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class SimulacionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("Debe calcular préstamo correctamente")
    void debeCalcularExitoso() throws Exception {
        String json = "{\"monto\":1000, \"tasaAnual\":12, \"meses\":12}";
        mockMvc.perform(post("/api/v1/simulaciones/prestamo")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.cuotaMensual").value(88.85));
    }

    @Test
    @DisplayName("Debe fallar si los meses son mayores a 360")
    void debeFallarValidacion() throws Exception {
        String json = "{\"monto\":1000, \"tasaAnual\":12, \"meses\":400}";
        mockMvc.perform(post("/api/v1/simulaciones/prestamo")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.codigo").value("VALIDATION_ERROR"));
    }
}
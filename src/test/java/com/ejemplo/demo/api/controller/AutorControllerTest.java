package com.ejemplo.demo.api.controller;

import com.ejemplo.demo.api.dto.AutorDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class AutorControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @DisplayName("Debe retornar 201 al crear un autor válido")
    void crearAutorValido_Retorna201() throws Exception {
        String nombreUnico = "Autor Test " + System.currentTimeMillis();
        
        AutorDTO dto = new AutorDTO();
        dto.setNombre(nombreUnico);

        mockMvc.perform(post("/api/v1/autores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nombre").value(nombreUnico));
    }

    @Test
    @DisplayName("Debe retornar 400 cuando el nombre es muy corto")
    void crearAutorInvalido_Retorna400() throws Exception {
        AutorDTO dto = new AutorDTO();
        dto.setNombre("Ab"); 

        mockMvc.perform(post("/api/v1/autores")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isBadRequest());
    }

    @Test
    @DisplayName("Debe retornar 404 cuando el autor no existe")
    void buscarAutorInexistente_Retorna404() throws Exception {
        mockMvc.perform(get("/api/v1/autores/99999")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }
}
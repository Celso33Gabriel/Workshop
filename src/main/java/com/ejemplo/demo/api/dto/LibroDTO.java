package com.ejemplo.demo.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class LibroDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(min = 2, max = 150)
    private String titulo;

    @NotNull(message = "El ID del autor es obligatorio")
    private Long autorId;

    // Getters y Setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public Long getAutorId() { return autorId; }
    public void setAutorId(Long autorId) { this.autorId = autorId; }
}
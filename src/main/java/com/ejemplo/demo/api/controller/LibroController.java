package com.ejemplo.demo.api.controller;

import com.ejemplo.demo.api.dto.LibroDTO;
import com.ejemplo.demo.domain.model.Libro;
import com.ejemplo.demo.domain.service.LibroService;
import jakarta.validation.Valid;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
@Tag(name = "Libros", description = "Gestión de los libros asociados a autores")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @Operation(summary = "Listar todos los libros")
    @GetMapping
    public List<Libro> listar() {
        return libroService.listarTodos();
    }

    @Operation(summary = "Crear un nuevo libro", description = "Asocia un libro a un autor mediante el autorId")
    @ApiResponse(responseCode = "201", description = "Libro creado correctamente")
    @ApiResponse(responseCode = "404", description = "El autor especificado no existe")
    @PostMapping
    public ResponseEntity<Libro> crear(@Valid @RequestBody LibroDTO dto) {
        Libro guardado = libroService.guardar(dto);
        
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(guardado.getId())
                .toUri();
        
        return ResponseEntity.created(location).body(guardado);
    }

    @Operation(summary = "Eliminar un libro por ID")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        libroService.eliminar(id);
    }
}
package com.ejemplo.demo.api.controller;

import com.ejemplo.demo.api.dto.AutorDTO;
import com.ejemplo.demo.api.dto.AutorResponseDTO;
import com.ejemplo.demo.domain.model.Autor;
import com.ejemplo.demo.domain.service.AutorService;
import jakarta.validation.Valid; 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/autores") 
@Tag(name = "Autores", description = "Endpoints para la gestión de autores")
public class AutorController {

    @Autowired
    private AutorService autorService;

    @Operation(summary = "Listar autores paginados", description = "Retorna una página de autores (por defecto 10 por página)")
    @GetMapping
    public Page<AutorResponseDTO> listar(@PageableDefault(size = 10) Pageable pageable) {
        return autorService.listarTodos(pageable)
                .map(this::convertToDto);
    }

    @Operation(summary = "Obtener autor por ID")
    @ApiResponse(responseCode = "200", description = "Autor encontrado")
    @ApiResponse(responseCode = "404", description = "Autor no existe")
    @GetMapping("/{id}")
    public ResponseEntity<AutorResponseDTO> obtenerPorId(@PathVariable Long id) {
        Autor autor = autorService.buscarPorId(id);
        return ResponseEntity.ok(convertToDto(autor));
    }

    @Operation(summary = "Crear nuevo autor")
    @ApiResponse(responseCode = "201", description = "Autor creado con éxito")
    @PostMapping
    public ResponseEntity<AutorResponseDTO> crear(@Valid @RequestBody AutorDTO autorDto) {
        Autor autor = new Autor();
        autor.setNombre(autorDto.getNombre());
        
        Autor guardado = autorService.guardar(autor);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(guardado.getId())
                .toUri();
        
        return ResponseEntity.created(location).body(convertToDto(guardado));
    }

    @Operation(summary = "Actualizar autor existente")
    @PutMapping("/{id}")
    public ResponseEntity<AutorResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody AutorDTO autorDto) {
        Autor actualizado = autorService.actualizar(id, autorDto);
        return ResponseEntity.ok(convertToDto(actualizado));
    }

    @Operation(summary = "Eliminar un autor")
    @ApiResponse(responseCode = "204", description = "Autor eliminado")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable Long id) {
        autorService.eliminar(id);
    }

    @Operation(summary = "Buscar autor por nombre exacto")
    @GetMapping("/buscar")
    public ResponseEntity<AutorResponseDTO> buscarPorNombre(@RequestParam String nombre) {
        Autor autor = autorService.buscarPorNombre(nombre);
        return ResponseEntity.ok(convertToDto(autor));
    }

    @Operation(summary = "Filtrar autores por coincidencia de nombre")
    @GetMapping("/filtro")
    public List<AutorResponseDTO> filtrarPorNombre(@RequestParam String nombre) {
        return autorService.filtrarPorNombre(nombre).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private AutorResponseDTO convertToDto(Autor autor) {
        AutorResponseDTO dto = new AutorResponseDTO();
        dto.setId(autor.getId());
        dto.setNombre(autor.getNombre());
        dto.setCreadoEn(autor.getCreadoEn());
        return dto;
    }
}
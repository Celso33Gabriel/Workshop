package com.ejemplo.demo.domain.service;

import com.ejemplo.demo.domain.model.Autor;
import com.ejemplo.demo.domain.repository.AutorRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ejemplo.demo.api.dto.AutorDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

@Service
public class AutorService {

    @Autowired
    private AutorRepository autorRepository;

    @Transactional(readOnly = true)
    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    @Transactional
    public Autor guardar(Autor autor) {
        if (autorRepository.findByNombre(autor.getNombre()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un autor registrado con el nombre: " + autor.getNombre());
        }
        return autorRepository.save(autor);
    }

    @Transactional(readOnly = true)
    public Autor buscarPorId(Long id) {
        return autorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró el autor con ID: " + id));
    }
    
    @Transactional(readOnly = true)
    public Autor buscarPorNombre(String nombre) {
        return autorRepository.findByNombre(nombre)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró un autor llamado: " + nombre));
    }

    @Transactional(readOnly = true)
    public List<Autor> filtrarPorNombre(String nombre) {
        return autorRepository.findByNombreContainingIgnoreCase(nombre);
    }
    
    @Transactional(readOnly = true)
    public Page<Autor> listarTodos(Pageable pageable) {
        return autorRepository.findAll(pageable);
    }
    
    @Transactional
    public Autor actualizar(Long id, AutorDTO dto) {
        Autor autorExistente = buscarPorId(id); 

        if (!autorExistente.getNombre().equals(dto.getNombre()) && 
            autorRepository.findByNombre(dto.getNombre()).isPresent()) {
            throw new IllegalArgumentException("No se puede actualizar: ya existe otro autor con el nombre " + dto.getNombre());
        }

        autorExistente.setNombre(dto.getNombre());
        
        return autorRepository.save(autorExistente);
    }
    
    

    @Transactional
    public void eliminar(Long id) {

        Autor autor = buscarPorId(id);
        
        autorRepository.delete(autor);
    }
}
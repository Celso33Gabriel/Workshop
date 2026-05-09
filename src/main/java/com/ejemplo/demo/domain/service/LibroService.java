package com.ejemplo.demo.domain.service;

import com.ejemplo.demo.domain.model.Autor;
import com.ejemplo.demo.domain.model.Libro;
import com.ejemplo.demo.domain.repository.LibroRepository;
import com.ejemplo.demo.api.dto.LibroDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private AutorService autorService; 

    @Transactional(readOnly = true)
    public List<Libro> listarTodos() {
        return libroRepository.findAll();
    }

    @Transactional
    public Libro guardar(LibroDTO dto) {
        Autor autor = autorService.buscarPorId(dto.getAutorId());
        
        Libro libro = new Libro();
        libro.setTitulo(dto.getTitulo());
        libro.setAutor(autor);
        
        return libroRepository.save(libro);
    }

    @Transactional
    public void eliminar(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new EntityNotFoundException("Libro no encontrado");
        }
        libroRepository.deleteById(id);
    }
}
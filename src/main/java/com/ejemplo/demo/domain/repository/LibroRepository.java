package com.ejemplo.demo.domain.repository;

import com.ejemplo.demo.domain.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByTitulo(String titulo);

    @Query("SELECT l FROM Libro l WHERE l.autor.nombre LIKE %:nombreAutor%")
    List<Libro> buscarPorNombreDeAutor(@Param("nombreAutor") String nombreAutor);


    @Query(value = "SELECT COUNT(*) FROM libros WHERE autor_id = :autorId", nativeQuery = true)
    Long contarLibrosPorAutorIdNative(@Param("autorId") Long autorId);
}
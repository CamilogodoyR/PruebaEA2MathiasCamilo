package com.camilomathias.bookservice.Repository;

import com.camilomathias.bookservice.Entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository
        extends JpaRepository<Libro, Long> {
}

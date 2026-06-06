package com.camilomathias.bookservice.Service;

import com.camilomathias.bookservice.Entity.Libro;
import com.camilomathias.bookservice.Repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository repository;

    public List<Libro> findAll() {
        return repository.findAll();
    }

    public Libro findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Libro no encontrado"));
    }

    public Libro save(Libro libro) {
        return repository.save(libro);
    }

    public Libro update(Long id, Libro libro) {

        Libro existing = findById(id);

        existing.setTitulo(libro.getTitulo());
        existing.setAutor(libro.getAutor());
        existing.setCategoria(libro.getCategoria());
        existing.setStock(libro.getStock());

        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}

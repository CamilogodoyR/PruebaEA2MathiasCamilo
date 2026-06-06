package com.camilomathias.bookservice.Controller;

import com.camilomathias.bookservice.Entity.Libro;
import com.camilomathias.bookservice.Service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/books")
public class LibroController {

    @Autowired
    private LibroService service;

    @GetMapping
    public List<Libro> findAll() {
        return service.findAll();
    }

    @GetMapping("/{id}")
    public Libro findById(
            @PathVariable Long id
    ) {
        return service.findById(id);
    }

    @PostMapping
    public Libro save(
            @RequestBody Libro libro
    ) {
        return service.save(libro);
    }

    @PutMapping("/{id}")
    public Libro update(
            @PathVariable Long id,
            @RequestBody Libro libro
    ) {
        return service.update(id, libro);
    }

    @DeleteMapping("/{id}")
    public String delete(
            @PathVariable Long id
    ) {
        service.delete(id);
        return "Libro eliminado";
    }
}
package rs.ac.singidunum.muzickaskola.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import rs.ac.singidunum.muzickaskola.model.Profesor;
import rs.ac.singidunum.muzickaskola.service.ProfesorService;

@RestController
@RequestMapping("/api/profesori")
public class ProfesorController {

    private final ProfesorService profesorService;

    public ProfesorController(ProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    @GetMapping
    public List<Profesor> getAll() {
        return profesorService.findAll();
    }

    @GetMapping("/{id}")
    public Profesor getById(@PathVariable Long id) {
        return profesorService.findById(id);
    }

    @PostMapping
    public Profesor create(@Valid @RequestBody Profesor profesor) {
        return profesorService.save(profesor);
    }

    @PutMapping("/{id}")
    public Profesor update(@PathVariable Long id, @Valid @RequestBody Profesor profesor) {
        return profesorService.update(id, profesor);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        profesorService.delete(id);
    }
}
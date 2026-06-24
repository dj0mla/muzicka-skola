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
import rs.ac.singidunum.muzickaskola.model.Ucenik;
import rs.ac.singidunum.muzickaskola.service.UcenikService;

@RestController
@RequestMapping("/api/ucenici")
public class UcenikController {

    private final UcenikService ucenikService;

    public UcenikController(UcenikService ucenikService) {
        this.ucenikService = ucenikService;
    }

    @GetMapping
    public List<Ucenik> getAll() {
        return ucenikService.findAll();
    }

    @GetMapping("/{id}")
    public Ucenik getById(@PathVariable Long id) {
        return ucenikService.findById(id);
    }

    @PostMapping
    public Ucenik create(@Valid @RequestBody Ucenik ucenik) {
        return ucenikService.save(ucenik);
    }

    @PutMapping("/{id}")
    public Ucenik update(@PathVariable Long id, @Valid @RequestBody Ucenik ucenik) {
        return ucenikService.update(id, ucenik);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        ucenikService.delete(id);
    }

    @PutMapping("/{id}/deaktiviraj")
    public void deaktiviraj(@PathVariable Long id) {
        ucenikService.deaktiviraj(id);
    }
}
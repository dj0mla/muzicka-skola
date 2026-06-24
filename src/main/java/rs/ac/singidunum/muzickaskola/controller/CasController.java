package rs.ac.singidunum.muzickaskola.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import rs.ac.singidunum.muzickaskola.model.Cas;
import rs.ac.singidunum.muzickaskola.model.StatusCasa;
import rs.ac.singidunum.muzickaskola.service.CasService;

@RestController
@RequestMapping("/api/casovi")
public class CasController {

    private final CasService casService;

    public CasController(CasService casService) {
        this.casService = casService;
    }

    @GetMapping
    public List<Cas> getAll() {
        return casService.findAll();
    }

    @GetMapping("/{id}")
    public Cas getById(@PathVariable Long id) {
        return casService.findById(id);
    }

    @PostMapping
    public Cas create(@Valid @RequestBody Cas cas) {
        return casService.save(cas);
    }

    @PutMapping("/{id}")
    public Cas update(@PathVariable Long id, @Valid @RequestBody Cas cas) {
        return casService.update(id, cas);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        casService.delete(id);
    }

    @PutMapping("/{id}/otkazi")
    public Cas otkaziCas(@PathVariable Long id) {
        return casService.otkaziCas(id);
    }

    @PutMapping("/{id}/odrzi")
    public Cas oznaciKaoOdrzan(@PathVariable Long id) {
        return casService.oznaciKaoOdrzan(id);
    }

    @GetMapping("/ucenik/{ucenikId}")
    public List<Cas> getByUcenik(@PathVariable Long ucenikId) {
        return casService.findByUcenik(ucenikId);
    }

    @GetMapping("/profesor/{profesorId}")
    public List<Cas> getByProfesor(@PathVariable Long profesorId) {
        return casService.findByProfesor(profesorId);
    }

    @GetMapping("/status/{status}")
    public List<Cas> getByStatus(@PathVariable StatusCasa status) {
        return casService.findByStatus(status);
    }

    @GetMapping("/datum")
    public List<Cas> getByDatum(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate datum) {
        return casService.findByDatum(datum);
    }

    @GetMapping("/ucenik/{ucenikId}/ukupna-cena")
    public double getUkupnaCenaZaUcenika(@PathVariable Long ucenikId) {
        return casService.izracunajUkupnuCenuZaUcenika(ucenikId);
    }
}
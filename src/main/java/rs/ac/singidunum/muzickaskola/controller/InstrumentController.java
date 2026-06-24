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
import rs.ac.singidunum.muzickaskola.model.Instrument;
import rs.ac.singidunum.muzickaskola.service.InstrumentService;

@RestController
@RequestMapping("/api/instrumenti")
public class InstrumentController {

    private final InstrumentService instrumentService;

    public InstrumentController(InstrumentService instrumentService) {
        this.instrumentService = instrumentService;
    }

    @GetMapping
    public List<Instrument> getAll() {
        return instrumentService.findAll();
    }

    @GetMapping("/{id}")
    public Instrument getById(@PathVariable Long id) {
        return instrumentService.findById(id);
    }

    @PostMapping
    public Instrument create(@Valid @RequestBody Instrument instrument) {
        return instrumentService.save(instrument);
    }

    @PutMapping("/{id}")
    public Instrument update(@PathVariable Long id, @Valid @RequestBody Instrument instrument) {
        return instrumentService.update(id, instrument);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        instrumentService.delete(id);
    }
}
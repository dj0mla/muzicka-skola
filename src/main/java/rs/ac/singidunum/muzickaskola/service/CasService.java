package rs.ac.singidunum.muzickaskola.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import rs.ac.singidunum.muzickaskola.exception.ResourceNotFoundException;
import rs.ac.singidunum.muzickaskola.model.Cas;
import rs.ac.singidunum.muzickaskola.model.Instrument;
import rs.ac.singidunum.muzickaskola.model.Profesor;
import rs.ac.singidunum.muzickaskola.model.StatusCasa;
import rs.ac.singidunum.muzickaskola.model.Ucenik;
import rs.ac.singidunum.muzickaskola.repository.CasRepository;

@Service
public class CasService {

    private final CasRepository casRepository;
    private final UcenikService ucenikService;
    private final ProfesorService profesorService;
    private final InstrumentService instrumentService;

    public CasService(CasRepository casRepository, UcenikService ucenikService,
                      ProfesorService profesorService, InstrumentService instrumentService) {
        this.casRepository = casRepository;
        this.ucenikService = ucenikService;
        this.profesorService = profesorService;
        this.instrumentService = instrumentService;
    }

    public List<Cas> findAll() {
        return casRepository.findAll();
    }

    public Cas findById(Long id) {
        return casRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cas nije pronadjen"));
    }

    public Cas save(Cas cas) {
        Ucenik ucenik = ucenikService.findById(cas.getUcenik().getId());
        Profesor profesor = profesorService.findById(cas.getProfesor().getId());
        Instrument instrument = instrumentService.findById(cas.getInstrument().getId());

        if (!ucenik.isAktivan()) {
            throw new IllegalArgumentException("Nije moguce zakazati cas za neaktivnog ucenika");
        }

        boolean profesorZauzet = casRepository.existsByProfesorIdAndDatumAndVremeAndStatusNot(
                profesor.getId(),
                cas.getDatum(),
                cas.getVreme(),
                StatusCasa.OTKAZAN
        );

        if (profesorZauzet) {
            throw new IllegalArgumentException("Profesor vec ima zakazan cas u tom terminu");
        }

        cas.setUcenik(ucenik);
        cas.setProfesor(profesor);
        cas.setInstrument(instrument);
        cas.setStatus(StatusCasa.ZAKAZAN);

        return casRepository.save(cas);
    }

    public Cas update(Long id, Cas izmenjenCas) {
        Cas cas = findById(id);

        Ucenik ucenik = ucenikService.findById(izmenjenCas.getUcenik().getId());
        Profesor profesor = profesorService.findById(izmenjenCas.getProfesor().getId());
        Instrument instrument = instrumentService.findById(izmenjenCas.getInstrument().getId());

        if (!ucenik.isAktivan()) {
            throw new IllegalArgumentException("Nije moguce dodeliti cas neaktivnom uceniku");
        }

        cas.setDatum(izmenjenCas.getDatum());
        cas.setVreme(izmenjenCas.getVreme());
        cas.setTrajanjeMinuta(izmenjenCas.getTrajanjeMinuta());
        cas.setCena(izmenjenCas.getCena());
        cas.setStatus(izmenjenCas.getStatus());
        cas.setUcenik(ucenik);
        cas.setProfesor(profesor);
        cas.setInstrument(instrument);

        return casRepository.save(cas);
    }

    public void delete(Long id) {
        Cas cas = findById(id);
        casRepository.delete(cas);
    }

    public Cas otkaziCas(Long id) {
        Cas cas = findById(id);
        cas.setStatus(StatusCasa.OTKAZAN);
        return casRepository.save(cas);
    }

    public Cas oznaciKaoOdrzan(Long id) {
        Cas cas = findById(id);
        cas.setStatus(StatusCasa.ODRZAN);
        return casRepository.save(cas);
    }

    public List<Cas> findByUcenik(Long ucenikId) {
        return casRepository.findByUcenikId(ucenikId);
    }

    public List<Cas> findByProfesor(Long profesorId) {
        return casRepository.findByProfesorId(profesorId);
    }

    public List<Cas> findByStatus(StatusCasa status) {
        return casRepository.findByStatus(status);
    }

    public List<Cas> findByDatum(LocalDate datum) {
        return casRepository.findByDatum(datum);
    }

    public double izracunajUkupnuCenuZaUcenika(Long ucenikId) {
        List<Cas> casovi = casRepository.findByUcenikId(ucenikId);

        return casovi.stream()
                .filter(cas -> cas.getStatus() != StatusCasa.OTKAZAN)
                .mapToDouble(Cas::getCena)
                .sum();
    }
}
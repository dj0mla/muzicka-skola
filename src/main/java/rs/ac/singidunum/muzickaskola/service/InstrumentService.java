package rs.ac.singidunum.muzickaskola.service;

import java.util.List;

import org.springframework.stereotype.Service;

import rs.ac.singidunum.muzickaskola.exception.ResourceNotFoundException;
import rs.ac.singidunum.muzickaskola.model.Instrument;
import rs.ac.singidunum.muzickaskola.repository.InstrumentRepository;

@Service
public class InstrumentService {

    private final InstrumentRepository instrumentRepository;

    public InstrumentService(InstrumentRepository instrumentRepository) {
        this.instrumentRepository = instrumentRepository;
    }

    public List<Instrument> findAll() {
        return instrumentRepository.findAll();
    }

    public Instrument findById(Long id) {
        return instrumentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Instrument nije pronadjen"));
    }

    public Instrument save(Instrument instrument) {
        return instrumentRepository.save(instrument);
    }

    public Instrument update(Long id, Instrument izmenjenInstrument) {
        Instrument instrument = findById(id);

        instrument.setNaziv(izmenjenInstrument.getNaziv());
        instrument.setOpis(izmenjenInstrument.getOpis());

        return instrumentRepository.save(instrument);
    }

    public void delete(Long id) {
        Instrument instrument = findById(id);
        instrumentRepository.delete(instrument);
    }
}
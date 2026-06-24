package rs.ac.singidunum.muzickaskola.service;

import java.util.List;

import org.springframework.stereotype.Service;

import rs.ac.singidunum.muzickaskola.exception.ResourceNotFoundException;
import rs.ac.singidunum.muzickaskola.model.Ucenik;
import rs.ac.singidunum.muzickaskola.repository.UcenikRepository;

@Service
public class UcenikService {

    private final UcenikRepository ucenikRepository;

    public UcenikService(UcenikRepository ucenikRepository) {
        this.ucenikRepository = ucenikRepository;
    }

    public List<Ucenik> findAll() {
        return ucenikRepository.findAll();
    }

    public Ucenik findById(Long id) {
        return ucenikRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ucenik nije pronadjen"));
    }

    public Ucenik save(Ucenik ucenik) {
        return ucenikRepository.save(ucenik);
    }

    public Ucenik update(Long id, Ucenik izmenjenUcenik) {
        Ucenik ucenik = findById(id);

        ucenik.setIme(izmenjenUcenik.getIme());
        ucenik.setPrezime(izmenjenUcenik.getPrezime());
        ucenik.setEmail(izmenjenUcenik.getEmail());
        ucenik.setTelefon(izmenjenUcenik.getTelefon());
        ucenik.setAktivan(izmenjenUcenik.isAktivan());

        return ucenikRepository.save(ucenik);
    }

    public void delete(Long id) {
        Ucenik ucenik = findById(id);
        ucenikRepository.delete(ucenik);
    }

    public void deaktiviraj(Long id) {
        Ucenik ucenik = findById(id);
        ucenik.setAktivan(false);
        ucenikRepository.save(ucenik);
    }
}
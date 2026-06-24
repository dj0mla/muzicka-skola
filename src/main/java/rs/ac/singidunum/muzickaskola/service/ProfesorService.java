package rs.ac.singidunum.muzickaskola.service;

import java.util.List;

import org.springframework.stereotype.Service;

import rs.ac.singidunum.muzickaskola.exception.ResourceNotFoundException;
import rs.ac.singidunum.muzickaskola.model.Profesor;
import rs.ac.singidunum.muzickaskola.repository.ProfesorRepository;

@Service
public class ProfesorService {

    private final ProfesorRepository profesorRepository;

    public ProfesorService(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    public List<Profesor> findAll() {
        return profesorRepository.findAll();
    }

    public Profesor findById(Long id) {
        return profesorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Profesor nije pronadjen"));
    }

    public Profesor save(Profesor profesor) {
        return profesorRepository.save(profesor);
    }

    public Profesor update(Long id, Profesor izmenjenProfesor) {
        Profesor profesor = findById(id);

        profesor.setIme(izmenjenProfesor.getIme());
        profesor.setPrezime(izmenjenProfesor.getPrezime());
        profesor.setEmail(izmenjenProfesor.getEmail());
        profesor.setTelefon(izmenjenProfesor.getTelefon());

        return profesorRepository.save(profesor);
    }

    public void delete(Long id) {
        Profesor profesor = findById(id);
        profesorRepository.delete(profesor);
    }
}
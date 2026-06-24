package rs.ac.singidunum.muzickaskola.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import rs.ac.singidunum.muzickaskola.model.Profesor;

public interface ProfesorRepository extends JpaRepository<Profesor, Long> {

}
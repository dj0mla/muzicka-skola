package rs.ac.singidunum.muzickaskola.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import rs.ac.singidunum.muzickaskola.model.Ucenik;

public interface UcenikRepository extends JpaRepository<Ucenik, Long> {

}
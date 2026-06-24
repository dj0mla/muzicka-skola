package rs.ac.singidunum.muzickaskola.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import rs.ac.singidunum.muzickaskola.model.Instrument;

public interface InstrumentRepository extends JpaRepository<Instrument, Long> {

}
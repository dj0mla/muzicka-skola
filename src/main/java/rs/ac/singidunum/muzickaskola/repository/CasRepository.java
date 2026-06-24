package rs.ac.singidunum.muzickaskola.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import rs.ac.singidunum.muzickaskola.model.Cas;
import rs.ac.singidunum.muzickaskola.model.StatusCasa;

public interface CasRepository extends JpaRepository<Cas, Long> {

    List<Cas> findByUcenikId(Long ucenikId);

    List<Cas> findByProfesorId(Long profesorId);

    List<Cas> findByStatus(StatusCasa status);

    List<Cas> findByDatum(LocalDate datum);

    boolean existsByProfesorIdAndDatumAndVremeAndStatusNot(
            Long profesorId,
            LocalDate datum,
            LocalTime vreme,
            StatusCasa status
    );
}
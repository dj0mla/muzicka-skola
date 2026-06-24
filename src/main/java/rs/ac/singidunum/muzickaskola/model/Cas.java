package rs.ac.singidunum.muzickaskola.model;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "casovi")
public class Cas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Datum casa je obavezan")
    private LocalDate datum;

    @NotNull(message = "Vreme casa je obavezno")
    private LocalTime vreme;

    @Min(value = 1, message = "Trajanje mora biti vece od 0")
    private int trajanjeMinuta;

    @Min(value = 0, message = "Cena ne moze biti negativna")
    private double cena;

    @Enumerated(EnumType.STRING)
    private StatusCasa status = StatusCasa.ZAKAZAN;

    @ManyToOne
    @JoinColumn(name = "ucenik_id", nullable = false)
    private Ucenik ucenik;

    @ManyToOne
    @JoinColumn(name = "profesor_id", nullable = false)
    private Profesor profesor;

    @ManyToOne
    @JoinColumn(name = "instrument_id", nullable = false)
    private Instrument instrument;

    public Cas() {
    }

    public Cas(Long id, LocalDate datum, LocalTime vreme, int trajanjeMinuta, double cena,
               StatusCasa status, Ucenik ucenik, Profesor profesor, Instrument instrument) {
        this.id = id;
        this.datum = datum;
        this.vreme = vreme;
        this.trajanjeMinuta = trajanjeMinuta;
        this.cena = cena;
        this.status = status;
        this.ucenik = ucenik;
        this.profesor = profesor;
        this.instrument = instrument;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    public LocalTime getVreme() {
        return vreme;
    }

    public void setVreme(LocalTime vreme) {
        this.vreme = vreme;
    }

    public int getTrajanjeMinuta() {
        return trajanjeMinuta;
    }

    public void setTrajanjeMinuta(int trajanjeMinuta) {
        this.trajanjeMinuta = trajanjeMinuta;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public StatusCasa getStatus() {
        return status;
    }

    public void setStatus(StatusCasa status) {
        this.status = status;
    }

    public Ucenik getUcenik() {
        return ucenik;
    }

    public void setUcenik(Ucenik ucenik) {
        this.ucenik = ucenik;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    public Instrument getInstrument() {
        return instrument;
    }

    public void setInstrument(Instrument instrument) {
        this.instrument = instrument;
    }
}
package rs.ac.singidunum.muzickaskola.controller.web;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import rs.ac.singidunum.muzickaskola.model.Cas;
import rs.ac.singidunum.muzickaskola.model.Instrument;
import rs.ac.singidunum.muzickaskola.model.Profesor;
import rs.ac.singidunum.muzickaskola.model.StatusCasa;
import rs.ac.singidunum.muzickaskola.model.Ucenik;
import rs.ac.singidunum.muzickaskola.service.CasService;
import rs.ac.singidunum.muzickaskola.service.InstrumentService;
import rs.ac.singidunum.muzickaskola.service.ProfesorService;
import rs.ac.singidunum.muzickaskola.service.UcenikService;

@Controller
@RequestMapping("/casovi")
public class CasWebController {

    private final CasService casService;
    private final UcenikService ucenikService;
    private final ProfesorService profesorService;
    private final InstrumentService instrumentService;

    public CasWebController(CasService casService, UcenikService ucenikService,
                            ProfesorService profesorService, InstrumentService instrumentService) {
        this.casService = casService;
        this.ucenikService = ucenikService;
        this.profesorService = profesorService;
        this.instrumentService = instrumentService;
    }

    @GetMapping
    public String prikaziCasove(Model model) {
        pripremiModel(model, casService.findAll(), noviCas());
        return "casovi";
    }

    @PostMapping("/sacuvaj")
    public String sacuvajCas(@ModelAttribute Cas cas, Model model) {
        try {
            casService.save(cas);
            return "redirect:/casovi";
        } catch (IllegalArgumentException e) {
            pripremiModel(model, casService.findAll(), cas);
            model.addAttribute("greska", e.getMessage());
            return "casovi";
        }
    }

    @GetMapping("/izmeni/{id}")
    public String formaZaIzmenu(@PathVariable Long id, Model model) {
        Cas cas = casService.findById(id);
        pripremiModel(model, casService.findAll(), cas);
        return "casovi";
    }

    @PostMapping("/izmeni/{id}")
    public String izmeniCas(@PathVariable Long id, @ModelAttribute Cas cas, Model model) {
        try {
            casService.update(id, cas);
            return "redirect:/casovi";
        } catch (IllegalArgumentException e) {
            pripremiModel(model, casService.findAll(), cas);
            model.addAttribute("greska", e.getMessage());
            return "casovi";
        }
    }

    @GetMapping("/obrisi/{id}")
    public String obrisiCas(@PathVariable Long id) {
        casService.delete(id);
        return "redirect:/casovi";
    }

    @GetMapping("/otkazi/{id}")
    public String otkaziCas(@PathVariable Long id) {
        casService.otkaziCas(id);
        return "redirect:/casovi";
    }

    @GetMapping("/odrzi/{id}")
    public String oznaciKaoOdrzan(@PathVariable Long id) {
        casService.oznaciKaoOdrzan(id);
        return "redirect:/casovi";
    }

    @GetMapping("/filter/status")
    public String filterPoStatusu(@RequestParam StatusCasa status, Model model) {
        pripremiModel(model, casService.findByStatus(status), noviCas());
        model.addAttribute("izabraniStatus", status);
        return "casovi";
    }

    @GetMapping("/filter/datum")
    public String filterPoDatumu(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate datum,
                                 Model model) {
        pripremiModel(model, casService.findByDatum(datum), noviCas());
        model.addAttribute("izabraniDatum", datum);
        return "casovi";
    }

    @GetMapping("/filter/ucenik")
    public String filterPoUceniku(@RequestParam Long ucenikId, Model model) {
        pripremiModel(model, casService.findByUcenik(ucenikId), noviCas());
        model.addAttribute("izabraniUcenikId", ucenikId);
        model.addAttribute("ukupnaCena", casService.izracunajUkupnuCenuZaUcenika(ucenikId));
        return "casovi";
    }

    @GetMapping("/filter/profesor")
    public String filterPoProfesoru(@RequestParam Long profesorId, Model model) {
        pripremiModel(model, casService.findByProfesor(profesorId), noviCas());
        model.addAttribute("izabraniProfesorId", profesorId);
        return "casovi";
    }

    private void pripremiModel(Model model, List<Cas> casovi, Cas cas) {
        model.addAttribute("casovi", casovi);
        model.addAttribute("cas", cas);
        model.addAttribute("ucenici", ucenikService.findAll());
        model.addAttribute("profesori", profesorService.findAll());
        model.addAttribute("instrumenti", instrumentService.findAll());
        model.addAttribute("statusi", StatusCasa.values());
    }

    private Cas noviCas() {
        Cas cas = new Cas();
        cas.setUcenik(new Ucenik());
        cas.setProfesor(new Profesor());
        cas.setInstrument(new Instrument());
        cas.setTrajanjeMinuta(45);
        cas.setCena(1500);
        cas.setStatus(StatusCasa.ZAKAZAN);
        return cas;
    }
}
package rs.ac.singidunum.muzickaskola.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import rs.ac.singidunum.muzickaskola.model.Instrument;
import rs.ac.singidunum.muzickaskola.service.InstrumentService;

@Controller
@RequestMapping("/instrumenti")
public class InstrumentWebController {

    private final InstrumentService instrumentService;

    public InstrumentWebController(InstrumentService instrumentService) {
        this.instrumentService = instrumentService;
    }

    @GetMapping
    public String prikaziInstrumente(Model model) {
        model.addAttribute("instrumenti", instrumentService.findAll());
        model.addAttribute("instrument", new Instrument());
        return "instrumenti";
    }

    @PostMapping("/sacuvaj")
    public String sacuvajInstrument(@ModelAttribute Instrument instrument) {
        instrumentService.save(instrument);
        return "redirect:/instrumenti";
    }

    @GetMapping("/izmeni/{id}")
    public String formaZaIzmenu(@PathVariable Long id, Model model) {
        model.addAttribute("instrumenti", instrumentService.findAll());
        model.addAttribute("instrument", instrumentService.findById(id));
        return "instrumenti";
    }

    @PostMapping("/izmeni/{id}")
    public String izmeniInstrument(@PathVariable Long id, @ModelAttribute Instrument instrument) {
        instrumentService.update(id, instrument);
        return "redirect:/instrumenti";
    }

    @GetMapping("/obrisi/{id}")
    public String obrisiInstrument(@PathVariable Long id) {
        instrumentService.delete(id);
        return "redirect:/instrumenti";
    }
}
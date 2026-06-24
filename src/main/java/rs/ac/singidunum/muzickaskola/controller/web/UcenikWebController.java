package rs.ac.singidunum.muzickaskola.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import rs.ac.singidunum.muzickaskola.model.Ucenik;
import rs.ac.singidunum.muzickaskola.service.UcenikService;

@Controller
@RequestMapping("/ucenici")
public class UcenikWebController {

    private final UcenikService ucenikService;

    public UcenikWebController(UcenikService ucenikService) {
        this.ucenikService = ucenikService;
    }

    @GetMapping
    public String prikaziUcenike(Model model) {
        model.addAttribute("ucenici", ucenikService.findAll());
        model.addAttribute("ucenik", new Ucenik());
        return "ucenici";
    }

    @PostMapping("/sacuvaj")
    public String sacuvajUcenika(@ModelAttribute Ucenik ucenik) {
        ucenikService.save(ucenik);
        return "redirect:/ucenici";
    }

    @GetMapping("/izmeni/{id}")
    public String formaZaIzmenu(@PathVariable Long id, Model model) {
        model.addAttribute("ucenici", ucenikService.findAll());
        model.addAttribute("ucenik", ucenikService.findById(id));
        return "ucenici";
    }

    @PostMapping("/izmeni/{id}")
    public String izmeniUcenika(@PathVariable Long id, @ModelAttribute Ucenik ucenik) {
        ucenikService.update(id, ucenik);
        return "redirect:/ucenici";
    }

    @GetMapping("/obrisi/{id}")
    public String obrisiUcenika(@PathVariable Long id) {
        ucenikService.delete(id);
        return "redirect:/ucenici";
    }

    @GetMapping("/deaktiviraj/{id}")
    public String deaktivirajUcenika(@PathVariable Long id) {
        ucenikService.deaktiviraj(id);
        return "redirect:/ucenici";
    }
}
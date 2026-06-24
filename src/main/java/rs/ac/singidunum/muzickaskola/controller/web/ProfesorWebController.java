package rs.ac.singidunum.muzickaskola.controller.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import rs.ac.singidunum.muzickaskola.model.Profesor;
import rs.ac.singidunum.muzickaskola.service.ProfesorService;

@Controller
@RequestMapping("/profesori")
public class ProfesorWebController {

    private final ProfesorService profesorService;

    public ProfesorWebController(ProfesorService profesorService) {
        this.profesorService = profesorService;
    }

    @GetMapping
    public String prikaziProfesore(Model model) {
        model.addAttribute("profesori", profesorService.findAll());
        model.addAttribute("profesor", new Profesor());
        return "profesori";
    }

    @PostMapping("/sacuvaj")
    public String sacuvajProfesora(@ModelAttribute Profesor profesor) {
        profesorService.save(profesor);
        return "redirect:/profesori";
    }

    @GetMapping("/izmeni/{id}")
    public String formaZaIzmenu(@PathVariable Long id, Model model) {
        model.addAttribute("profesori", profesorService.findAll());
        model.addAttribute("profesor", profesorService.findById(id));
        return "profesori";
    }

    @PostMapping("/izmeni/{id}")
    public String izmeniProfesora(@PathVariable Long id, @ModelAttribute Profesor profesor) {
        profesorService.update(id, profesor);
        return "redirect:/profesori";
    }

    @GetMapping("/obrisi/{id}")
    public String obrisiProfesora(@PathVariable Long id) {
        profesorService.delete(id);
        return "redirect:/profesori";
    }
}
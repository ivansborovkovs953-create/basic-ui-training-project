package lv.bootcamp.shelter.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lv.bootcamp.shelter.form.AnimalForm;
import lv.bootcamp.shelter.model.AnimalType;
import lv.bootcamp.shelter.service.AnimalService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@Controller
@RequiredArgsConstructor
public class AnimalPageController {
    private final AnimalService animalService;

    @GetMapping("/")
    public String openHomePage() {
        return "index";
    }

    @GetMapping("/animals")
    public String getAnimals(Model model) {
        model.addAttribute("animals", animalService.findAll());
        return "animals";
    }

    @GetMapping("/animals/new")
    public String newAnimal(Model model) {
        model.addAttribute("form", new AnimalForm(null, AnimalType.DOG, null, 0, null, null));
        model.addAttribute("types", AnimalType.values());
        return "animals-new";
    }

    @PostMapping("/animals")
    public String saveAnimal(@Valid @ModelAttribute("form") AnimalForm form, BindingResult bindingResult, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("types", AnimalType.values());
            return "animals-new";
        }
        animalService.createFromForm(form);
        return "redirect:/animals";
    }
}

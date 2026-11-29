package com.example.spring;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/people")
    public String getPeople(Model model) {
        model.addAttribute("people", personService.getPeople());
        return "people";
    }

    @GetMapping("/people/{index}")
    public String getPerson(@PathVariable int index, Model model) {
        model.addAttribute("person", personService.getPerson(index));
        return "person";
    }

    @GetMapping("/people/new")
    public String showAddForm(Model model) {
        model.addAttribute("person", new Person());
        return "person-form";
    }

    @PostMapping("/people")
    public String savePerson(@ModelAttribute Person person) {
        personService.addPerson(person);
        return "redirect:/people";
    }
}

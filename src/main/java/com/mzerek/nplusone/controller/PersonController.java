package com.mzerek.nplusone.controller;

import com.mzerek.nplusone.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping(value = "/api/v1")
public class PersonController {

    private final PersonService personService;

    @GetMapping("/persons")
    public void persons() {
        personService.getPersons();
    }

    @GetMapping("/persons/{id}")
    public void person(@PathVariable("id") Long id) {
        personService.getPersonById(id);
    }

    @GetMapping("/persons-proj")
    public void personsProjection() {
        personService.getPersonsProjection();
    }
}

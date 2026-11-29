package com.example.spring;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/person")
public class PersonREST {
    private final PersonService personService;

    public PersonREST(PersonService personService){
        this.personService = personService;
    }

    @GetMapping
    public ResponseEntity<List<Person>> getPeople(){
        return ResponseEntity.ok(personService.getPeople());
    }

    @GetMapping("/{index}")
    public ResponseEntity<Person> getPerson(@PathVariable int index){
        try{
            Person person = personService.getPerson(index);
            return ResponseEntity.ok(person);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{index}")
    public ResponseEntity<Person> updatePerson(@PathVariable int index, @RequestBody Person person) {
        try {
            personService.setPerson(index, person);
            return ResponseEntity.ok(person);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{index}")
    public ResponseEntity<Void> deletePerson(@PathVariable int index){
        try{
            personService.removePerson(index);
            return ResponseEntity.noContent().build();
        } catch (Exception e){
            return ResponseEntity.notFound().build();
        }
    }
}

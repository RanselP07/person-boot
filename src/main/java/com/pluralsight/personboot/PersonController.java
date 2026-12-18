package com.pluralsight.personboot;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
public class PersonController {

    PersonService service;

    @Autowired
    public PersonController(PersonService service){
        this.service = service;
    }

    @GetMapping("/api/person")
    public ResponseEntity<List<Person>> getAllPerson(@RequestParam(name = "minAge", required = false) Integer minAge) {
       if (minAge != null) {
           if (minAge <= 0){
               throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid Age");
           }

           List<Person> people = this.service.getPeopleByMinimumAge(minAge);
           return ResponseEntity.status(HttpStatus.OK).body(people);
       }

        return ResponseEntity.status(HttpStatus.OK).body(this.service.getAllPeople());
    }

    @GetMapping("/api/person/{id}")
    public ResponseEntity<Person> getPersonById(@PathVariable Long id){
        //TODO: fix status code for not found
        Person personById;
        try {
            personById =  this.service.getPersonById(id);
        }catch(EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(personById);
    }

    @PostMapping("/api/person")
    public ResponseEntity<Person> createPerson(@RequestBody Person person){

        if (person.getId() != null){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        boolean nameExist = this.service.existByName(person.getName());
        if (nameExist) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "That name already exists.");
        }

        Person createPerson = this.service.createPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(createPerson);
    }

    @DeleteMapping("/api/person/{id}")
    public ResponseEntity<Void> deletePersonById(@PathVariable Long id){
        try {
            this.service.deletePersonById(id);
        } catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/api/person/{id}")
    public ResponseEntity<Person> updatePersonById(@RequestBody Person newPerson, @PathVariable Long id) {

        // If they did not provide ID in the new person object, and it
        // doesn't match the ID on the variable... explode
        if (newPerson.getId() != null && !newPerson.getId().equals(id)){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        //If update person object from body is not complete
        //also bail, return BAD_REQUEST (400)
        if(newPerson.getName() == null || newPerson.getAge() == 0){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Person savedPerson = null;
        try{
            savedPerson = this.service.updatePerson(newPerson, id);
        } catch (EntityNotFoundException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(savedPerson);
    }
}
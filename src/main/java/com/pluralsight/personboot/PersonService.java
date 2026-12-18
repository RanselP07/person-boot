package com.pluralsight.personboot;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class PersonService {

    PersonRepository repository;

    @Autowired
    public PersonService(PersonRepository repository) {
        this.repository = repository;
    }

    public List<Person> getAllPeople(){
        return this.repository.findAll();
    }

    public Person getPersonById(Long id){
        return this.repository.findById(id).orElse(null);
    }

    public Person createPerson(Person person){
        return this.repository.save(person);
    }

    public void deletePersonById(Long id){
        //Checks if id exists, if not, bail out returning NOT_FOUND (404)
        Person person = this.repository.findById(id).orElse(null);

        if(person == null) {
            throw new EntityNotFoundException();
        }

        this.repository.deleteById(id);
    }

    public Person updatePerson(Person newPerson, Long id){

        //Checks if id exists, if not, bail out returning NOT_FOUND (404)
        Person oldPerson = this.repository.findById(id).orElse(null);

        if(oldPerson == null) {
            System.out.print("Exception:");
            throw new EntityNotFoundException();
        }

        oldPerson.setAge(newPerson.getAge());
        oldPerson.setName(newPerson.getName());

        return this.repository.save(oldPerson);
    }

    public List<Person> getPeopleByMinimumAge(int age){
        return this.repository.findByAgeGreaterThanEqual(age);
    }

    public boolean existByName(String name){
        return this.repository.existsByName(name);
    }

}

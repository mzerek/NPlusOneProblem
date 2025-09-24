package com.mzerek.nplusone.service;


import com.mzerek.nplusone.model.Address;
import com.mzerek.nplusone.model.Person;
import com.mzerek.nplusone.model.PersonProjection;
import com.mzerek.nplusone.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PersonService {

    private final PersonRepository personRepository;

    public void getPersons() {
        // no N+1 but wiht memory issue
        //firstResult/maxResults specified with collection fetch; applying in memory
        Pageable pageable = PageRequest.of(0, 10);
        Page<Person> personsPage = personRepository.findAllBy(pageable);
        personsPage.getContent().forEach(person -> {
            if(person != null) {
                List<Address> addresses = person.getAddresses();
                if(!addresses.isEmpty()) {
                    System.out.println(addresses.getFirst().getCity());
                }
            }
            else {
                System.out.println("Person is null");
            }
        });

        // no N+1 but without pagination
/*        List<Person> persons = personRepository.findAll();
        persons.forEach(person -> {
            if(person != null) {
                List<Address> addresses = person.getAddresses();
                if(!addresses.isEmpty()) {
                    System.out.println(addresses.getFirst().getCity());
                }
            }
            else {
                System.out.println("Person is null");
            }
        });*/
    }

    public void getPersonById(Long id) {
        Person person = personRepository.findById(id).get();
        System.out.println(person.getAddresses());
    }

    public void getPersonsProjection() {
        // no N+1 but wiht memory issue
        //firstResult/maxResults specified with collection fetch; applying in memory

/*        Pageable pageable = PageRequest.of(0, 10);
        Page<PersonProjection> personsPage = personRepository.findAllBy(pageable);
        personsPage.getContent().forEach(person -> {
            if(person != null) {
                List<PersonProjection.AddressProjection> addresses = person.getAddresses();
                if(!addresses.isEmpty()) {
                    System.out.println(addresses.getFirst().getCity());
                }
            }
            else {
                System.out.println("Person is null");
            }
        });*/

        // no N+1 but without pagination
        List<PersonProjection> persons = personRepository.findAllBy();
        persons.forEach(person -> {
            if(person != null) {
                List<PersonProjection.AddressProjection> addresses = person.getAddresses();
                if(!addresses.isEmpty()) {
                    System.out.println(addresses.getFirst().getCity());
                }
            }
            else {
                System.out.println("Person is null");
            }
        });
    }
}

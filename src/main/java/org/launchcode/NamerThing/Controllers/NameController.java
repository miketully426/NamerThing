package org.launchcode.NamerThing.Controllers;

import org.launchcode.NamerThing.models.Person;
import org.launchcode.NamerThing.models.PersonDTO;
import org.launchcode.NamerThing.models.Team;
import org.launchcode.NamerThing.repositories.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class NameController {

    @Autowired
    private PersonRepository personRepository;

    @GetMapping
    public String home(){
        return "<b>Hello World</b>";
    }

    @GetMapping("form")
    public String renderForm(){
        return "<form method='post'>" +
                "<label>Enter name:" +
                "<input type='text' name='name'>" +
                "<label>Enter Age:" +
                "<input type='text' name='age'>" +
                "<input type='submit'>" +
                "</form>";
    }

    @PostMapping("form")
    public String handleForm(Person person){
        System.out.println(person);
        personRepository.save(person);
        System.out.println(person);
        return "Hello, " + person.getName() + " you are: " + person.getAge();
    }

    @GetMapping("all")
    public List<Person> getAll(){
        return personRepository.findAll();
    }

    @GetMapping("{id}")
    public Optional<Person> findById(@PathVariable int id){
        return personRepository.findById(id);
    }

    @GetMapping("person")
    public Person testPerson(){
        Person mike = new Person("Mike", 23);
        Team team = new Team("Winners");
        mike.setTeam(team);
        personRepository.save(mike);
        return mike;
    }

    @PostMapping("person")
    public Person testPostingData(PersonDTO personDTO) {
        Person newPerson = new Person(personDTO.getName(), personDTO.getAge());
        System.out.println(personDTO.getAge());
        Team team = new Team(personDTO.getTeamName());
        newPerson.setTeam(team);

        personRepository.save(newPerson);
        return newPerson;
    }

}

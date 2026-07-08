package org.launchcode.NamerThing.Controllers;

import org.launchcode.NamerThing.models.*;
import org.launchcode.NamerThing.repositories.PersonRepository;
import org.launchcode.NamerThing.repositories.SkillRepository;
import org.launchcode.NamerThing.repositories.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class NameController {

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private TeamRepository teamRepository;

    @Autowired
    private SkillRepository skillRepository;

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

    @PostMapping("team")
    public Team createNewTeam(String teamName){
        Team newTeam = new Team(teamName);
        teamRepository.save(newTeam);
        return newTeam;
    }

    @GetMapping("teams")
    public List<Team> getAllTeams(){
        return teamRepository.findAll();
    }

    @PostMapping("person")
    public Person testPostingData(PersonDTO personDTO) {
        Person newPerson = new Person(personDTO.getName(), personDTO.getAge());
        Optional<Team> team = teamRepository.findById(personDTO.getTeamId());
        System.out.println(personDTO.getTeamId());
        newPerson.setTeam(team.orElse(null));

        personRepository.save(newPerson);
        return newPerson;
    }

    @PostMapping("addSkill")
    public Person addSkill(SkillDTO skillDTO){
       Skill skill = skillRepository.findById(skillDTO.getSkillId()).orElseThrow();
        Person person = personRepository.findById(skillDTO.getPersonId()).orElseThrow();
        person.setSkills(skill);
        personRepository.save(person);
        return person;
    }

}

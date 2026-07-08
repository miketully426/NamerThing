package org.launchcode.NamerThing.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Person {

    @Id
    @GeneratedValue
    private int id;

    private String name;
    private int age;

    @ManyToOne(cascade = CascadeType.ALL)
    private Team team;

    @ManyToMany
    private List<Skill> skills = new ArrayList<>();

    Person(){}

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public Team getTeam() {
        return team;
    }

    public void setTeam(Team team) {
        this.team = team;
    }

    public void setSkills(Skill skill) {
        this.skills.add(skill);
    }

    public String toString(){
        return this.id + " " + this.name;
    }
}

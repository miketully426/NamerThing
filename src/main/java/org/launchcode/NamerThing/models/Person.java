package org.launchcode.NamerThing.models;

import jakarta.persistence.*;

@Entity
public class Person {

    @Id
    @GeneratedValue
    private int id;

    private String name;
    private int age;

    @ManyToOne(cascade = CascadeType.ALL)
    private Team team;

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

    public String toString(){
        return this.id + " " + this.name;
    }
}

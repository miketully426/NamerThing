package org.launchcode.NamerThing.models;

public class PersonDTO {
    private String name;
    private int age;
    private int teamId;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getTeamId() {
        return teamId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }
}

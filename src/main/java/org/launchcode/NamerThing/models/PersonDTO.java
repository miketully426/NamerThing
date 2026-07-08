package org.launchcode.NamerThing.models;

public class PersonDTO {
    private String name;
    private int age;
    private String teamName;

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }
}

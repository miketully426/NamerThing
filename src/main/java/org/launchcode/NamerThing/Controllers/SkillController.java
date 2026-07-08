package org.launchcode.NamerThing.Controllers;

import org.launchcode.NamerThing.models.Skill;
import org.launchcode.NamerThing.repositories.SkillRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("skill")
public class SkillController {

    @Autowired
    private SkillRepository skillRepository;

    @PostMapping
    public Skill addSkill(String name){
        Skill skill = new Skill(name);
        skillRepository.save(skill);
        return skill;
    }

    @GetMapping
    public List<Skill> getSkills(){
        return skillRepository.findAll();
    }
}

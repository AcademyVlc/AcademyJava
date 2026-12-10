package com.vlc.academy.esercizio7.src.applications;

public class Capability {
    private final Skill skill;
    int level;


    public Capability(Skill skill,int level) {
        this.skill = skill;
        this.level=level;
    }

    public int getLevel() {
        return level;
    }

    public Skill getSkill() {
        return skill;
    }


}

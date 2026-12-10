package com.vlc.academy.esercizio7.src.applications;

import java.util.*;

public class Skill {
	private final String name;
	private final List<Position> positionsThatRequireThisSkill=new ArrayList<>();

    public Skill(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

	public void addPosition(Position position) {
		positionsThatRequireThisSkill.add(position);
	}

    public List<Position> getPositions() {return positionsThatRequireThisSkill;}
}
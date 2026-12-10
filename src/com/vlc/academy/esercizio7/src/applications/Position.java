package com.vlc.academy.esercizio7.src.applications;

import java.util.*;

public class Position {
	private final String name;
	private final List<Skill> positionSkills;
	private final List<Applicant> applicants=new ArrayList<>();
	private boolean winner;
	private Applicant winningApplicant;

    public Position(String name,List<Skill> skills) {
        this.name = name;
		this.positionSkills=skills;
		this.winner=false;
    }

    public String getName() {
        return name;
    }

    public List<Skill> getPositionSkills() {
        return positionSkills;
    }

	public void addApplicant(Applicant applicant) {
		applicants.add(applicant);
	}
    public List<String> getApplicants() {

		return applicants
				.stream()
				.sorted(Comparator.comparing(Applicant::getName))
				.map(Applicant::getName)
				.toList();
	}
	
	public String getWinner() {
		return winningApplicant.getName();
	}

    public boolean hasAWinner() {
        return winner;
    }

    public void setWinningApplicant(Applicant winningApplicant) {
        this.winningApplicant = winningApplicant;
		this.winner=true;
    }
}
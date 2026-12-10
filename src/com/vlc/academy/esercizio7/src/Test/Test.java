package com.vlc.academy.esercizio7.src.Test;

import com.vlc.academy.esercizio7.src.Exceptions.ApplicationException;
import com.vlc.academy.esercizio7.src.service.HandleApplications;
import com.vlc.academy.esercizio7.src.applications.Position;
import com.vlc.academy.esercizio7.src.applications.Skill;

import java.util.*;

public class Test {
	public static void main(String[] args) throws ApplicationException {
		HandleApplications ha = new HandleApplications();

		System.out.println("---------------------R1---------------------");


		ha.addSkills("java", "c++", "javascript", "sql", "html", "uml", "bpmn", "sw design");
		System.out.println("Inserted a set of skills");
		try {
			System.out.println("Trying to add sql again:");
			ha.addSkills("c#", "sql"); //sql duplicated
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}

		ha.addPosition("programmer", "java", "sql");
		ha.addPosition("programmer1", "java", "c++");
		ha.addPosition("gui designer junior", "javascript", "html");
		ha.addPosition("gui designer senior", "javascript", "java", "html");
		ha.addPosition("sw team leader", "sw design", "uml", "bpmn", "sql");
		System.out.println("Inserted some open positions");
		try {
			System.out.println("Entering a duplicated programmer position:");
			ha.addPosition("programmer", "c++", "sql"); //programmer duplicated
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}
		try {
			System.out.println("Entering a position that requires a skill not included:");
			ha.addPosition("programmer2", "c", "sql"); //c undefined
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}
		Skill javaSkill = ha.getSkill("java");
		List<Position> positionsWithJava = javaSkill.getPositions();
		System.out.println("Looking for some open position that requires Java:");
		System.out.println(positionsWithJava.getFirst().getName()); //gui designer senior
		Position programmerPos = ha.getPosition("programmer");

		System.out.println("---------------------R2---------------------");


		ha.addApplicant("john", "java:9,sql:7");
		ha.addApplicant("david", "sql:8,java:7");
		ha.addApplicant("mary", "javascript:6,html:9,java:7");
		ha.addApplicant("jane", "javascript:7,html:4");
		ha.addApplicant("james", "uml:7,bpmn:7,sw design:9");
		System.out.println("Inserted some new applicants");
		try {
			System.out.println("Entering a duplicated applicant...");
			ha.addApplicant("james", "sql:8,java:7");//james duplicated
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}
		try {
			System.out.println("Entering an applicant with invalid level...");
			ha.addApplicant("bob", "sql:11,java:7");//11 invalid level
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}
		try {
			System.out.println("Entering an applicant with an undefined skill...");
			ha.addApplicant("ted", "sql:9,xml:7");//xml undefined
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Printing Mary skillset:");
		String maryCpb = ha.getCapabilities("mary");
		System.out.println(maryCpb);  //html:9,java:7,javascript:6

		System.out.println("---------------------R3---------------------");


		ha.enterApplication("john", "programmer");
		ha.enterApplication("david", "programmer");
		ha.enterApplication("mary", "gui designer junior");
		ha.enterApplication("jane", "gui designer junior");
		System.out.println("Some people applied for open positions...");
		try {
			System.out.println("James is applying for a position that requires sql but is not competent in it...");
			ha.enterApplication("james", "sw team leader"); //james is not competent in sql
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}
		try {
			System.out.println("Mary is trying to apply for a second position...");
			ha.enterApplication("mary", "gui designer senior"); //mary has already applied for a position
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}

		System.out.println("Who has applied for programmer position?");
		System.out.println(programmerPos.getApplicants()); //[david, john]

		System.out.println("---------------------R4---------------------");

		System.out.println("John got the job as programmer, printing his score:");
		int capSum = ha.setWinner("john", "programmer"); //16
		System.out.println(capSum);
		System.out.println("Who got the Job as programmer?");
		System.out.println(programmerPos.getWinner()); //john
		try {
			System.out.println("David is trying to get John's job:");
			ha.setWinner("david", "programmer"); //winner already set
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}
		try {
			System.out.println("Jane is trying to apply but does not reach the minimum level:");
			ha.setWinner("jane", "gui designer junior"); //11 instead of 12+
		} catch (ApplicationException e) {
			System.out.println(e.getMessage());
		}


		System.out.println("---------------------R5---------------------");
		System.out.println("Printing a map of every skill and the number of people having that skill");
		SortedMap<String, Long> skill_nApplicants = ha.skill_nApplicants();
		System.out.println(skill_nApplicants);
		//{bpmn=1, html=2, java=3, javascript=2, sql=3, sw design=1, uml=1}
		String maxPosition = ha.maxPosition();
		System.out.println("What is the position with the highest number of candidates?");
		System.out.println(maxPosition); //gui designer junior
	}
}

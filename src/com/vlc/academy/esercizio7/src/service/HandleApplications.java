package com.vlc.academy.esercizio7.src.service;

import com.vlc.academy.esercizio7.src.Exceptions.ApplicationException;
import com.vlc.academy.esercizio7.src.applications.Applicant;
import com.vlc.academy.esercizio7.src.applications.Capability;
import com.vlc.academy.esercizio7.src.applications.Position;
import com.vlc.academy.esercizio7.src.applications.Skill;

import java.util.*;
import java.util.stream.Collectors;

public class HandleApplications {
	private final Set<Skill> skills=new HashSet<>();
	private final Set<Position> positions=new HashSet<>();
	private final List<Applicant> applicants=new ArrayList<>();

	public void addSkills(String... names) throws ApplicationException {

		for (String name : names) {
			if(getSkill(name) == null) {
				skills.add(new Skill(name));
			}
			else throw new ApplicationException("Skill " + name + " already exists");
		}
		
	}

	public void addPosition(String name, String... skillNames) throws ApplicationException {
		if(getPosition(name)!=null) throw new ApplicationException("Position " + name + " already exists");

		List<Skill> skillList=skillListCreator(skillNames);


		//I create a position and save a copy of the skill list into it
		Position pos=new Position(name,skillList);

		//Inside each skill I save that there is a position that requires that specific skill
		Arrays.stream(skillNames)
				.map(this::getSkill)
				.forEach(skill -> skill.addPosition(pos));


		positions.add(pos);
		
	}

	//Transforms the String Array into a list of skills
    private List<Skill> skillListCreator(String[] skillNames) throws ApplicationException {
		List<Skill> skillList=new ArrayList<>();

		for(String skillName : skillNames) {

			Skill tmp=getSkill(skillName);
			if(tmp==null) throw new ApplicationException("Skill " + skillName + " does not exist");
			skillList.add(tmp);
		}

		return skillList;

    }

    public Skill getSkill(String name) {
		return skills
				.stream()
				.filter(skill -> skill.getName().equals(name))
				.findFirst().orElse(null);
	}

	public Position getPosition(String name) {
		return positions
				.stream()
				.filter(position->position.getName().equals(name))
				.findFirst().orElse(null);
	}
	
	public void addApplicant(String name, String capabilities) throws ApplicationException {

		if(getApplicant(name)!=null) throw new ApplicationException("Applicant " + name + " already exists");

		List<Capability> capabilitiesList=new ArrayList<>();
		String[] skillsWithGrade=capabilities.split(",");

		for(String s : skillsWithGrade){

			String [] tmp=s.split(":");

					String skillName=tmp[0];
					int level =Integer.parseInt(tmp[1]);

					if(getSkill(skillName)==null) throw new ApplicationException("Skill " + skillName + " does not exist");
					if(level<1 || level>10) throw new ApplicationException("Skill " + skillName + " level must be between 1 and 10");

					capabilitiesList.add(new Capability(getSkill(skillName),level));

		}


		applicants.add(new Applicant(name,capabilitiesList));

	}

	public String getCapabilities(String applicantName) throws ApplicationException {
		if(getApplicant(applicantName)==null) throw new ApplicationException("Applicant " + applicantName + " does not exist");


		List<Capability> caps= getApplicant(applicantName).getCapabilities()
				.stream()
				.sorted(Comparator.comparing(capability -> capability.getSkill().getName()))
				.toList();


		return capabilitiesStringFormatter(caps);
	}

	//transforms the list of capabilities in the String format required
    private String capabilitiesStringFormatter(List<Capability> caps) {
        StringBuilder tmp= new StringBuilder();

		for(Capability capability : caps) {
			tmp.append(capability.getSkill().getName()).append(":");
			tmp.append(capability.getLevel());
			if(caps.getLast()!=capability)tmp.append(",");
		}

		return tmp.toString();

    }

    public Applicant getApplicant(String applicantName)  {
		return applicants
				.stream()
				.filter(applicant -> applicant.getName().equals(applicantName))
				.findFirst().orElse(null);
	}
	
	public void enterApplication(String applicantName, String positionName) throws ApplicationException {
		Applicant applicant=getApplicant(applicantName);
		Position position=getPosition(positionName);

		if(applicant==null) throw new ApplicationException("Applicant " + applicantName + " does not exist");
		if(position==null) throw new ApplicationException("Position " + positionName + " does not exist");
		if(applicant.hasApplied()) throw new ApplicationException("Applicant " + applicantName + " already has applied for some position");

		List<Skill> skillRequired=position.getPositionSkills();

		if(isApplicantCapable(skillRequired, applicant)){
			applicant.apply(position);
			position.addApplicant(applicant);
		}

		
	}

	private static boolean isApplicantCapable(List<Skill> skillRequired, Applicant applicant) throws ApplicationException {
		for(Skill skill : skillRequired) {
			Capability cap=
					applicant.getCapabilities()
					.stream()
					.filter(capability -> capability.getSkill().equals(skill))
					.findFirst().orElse(null);
			if (cap==null) throw new ApplicationException(applicant.getName() + " does not have a capability for this position");
		}

		return true;
	}

	public int setWinner(String applicantName, String positionName) throws ApplicationException {
		Applicant applicant=getApplicant(applicantName);
		Position position=getPosition(positionName);

		if(applicant.getPosition()!=position) throw new ApplicationException("Applicant " + applicantName + " did not apply for this position");
		if(position.hasAWinner()) throw new ApplicationException("Position " + positionName + " already has a winner");

		int threshold= 6 * position.getPositionSkills().size();
		int sumOfLevels = getSumOfLevels(position, applicant);
		if(sumOfLevels<threshold) throw new ApplicationException("Skill Issue: the applicant is not skilled enough for this position");

		position.setWinningApplicant(applicant);
		return sumOfLevels;
	}

	private static int getSumOfLevels(Position position, Applicant applicant) {
		int sum=0;
		for(Skill skill : position.getPositionSkills()) {

			Capability cap= applicant.getCapabilities()
					.stream()
					.filter(capability -> capability.getSkill().equals(skill))
					.findFirst().orElse(null);

			if(cap!=null) sum +=cap.getLevel();
		}
		return sum;
	}

	//returns the name of the position with the highest number of candidates
	public String maxPosition() {

		List<Position> sortedList=
				positions
				.stream()
				.sorted(Comparator.comparing(position -> position.getApplicants().size()))
						.toList();

		return sortedList.getFirst().getName();
	}

	//Map with <SkillName,NumberOfApplicantsPerSkill>
	public SortedMap<String, Long> skill_nApplicants() {
		return applicants
				.stream()
				.map(Applicant::getCapabilities)
				.flatMap(Collection::stream)
				.map(Capability::getSkill)
				.sorted(Comparator.comparing(Skill::getName))
				.collect(Collectors.groupingBy(
						Skill::getName,
						TreeMap::new,
						Collectors.counting()));
	}


}
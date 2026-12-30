package il.ac.tau.cs.software1.starfleet.model;

public abstract class myAbstractCrewMember implements CrewMember{
    
    private final int age;
    private final int yearsInService;
    private final String name;

    public myAbstractCrewMember(int age, int yearsInService, String name){
		this.age = age;
		this.yearsInService = yearsInService;
		this.name = name;
	}

    public int getAge() {
        return age;
    }

    public int getYearsInService() {
        return yearsInService;
    }

    public String getName() {
        return name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof myAbstractCrewMember)) return false;

        myAbstractCrewMember other = (myAbstractCrewMember) obj;

        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}

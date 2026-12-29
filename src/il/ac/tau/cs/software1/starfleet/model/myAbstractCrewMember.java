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
    public boolean equals(Object other) {
        if (other == null || other.getClass() != this.getClass()) {
            return false;
        }
        return name.equals(((myAbstractCrewMember) other).getName());
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }
}

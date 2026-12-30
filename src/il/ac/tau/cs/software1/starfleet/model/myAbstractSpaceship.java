package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship{
    
    private final String name;
    private final int commissionYear;
    private final float maximalSpeed;
    private final int firePower = 10;
    private final Set<? extends CrewMember> crewMembers;
    private final int baseCost;
    private final int engineCost;

    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, int baseCost, int engineCost) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
        this.baseCost = baseCost;
        this.engineCost = engineCost;
    }

    public String getName() {
        return name;
    }

    public int getCommissionYear() {
        return commissionYear;
    }

    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    public int getFirePower() {
        return firePower;
    }

    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    }

    public int getAnnualMaintenanceCost() {
        return baseCost + (int) (engineCost * getMaximalSpeed());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || !(obj instanceof myAbstractSpaceship)) return false;

        myAbstractSpaceship other = (myAbstractSpaceship) obj;

        return name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() +
            "\n\tName=" + getName() +
            "\n\tCommissionYear=" + getCommissionYear() +
            "\n\tMaximalSpeed=" + getMaximalSpeed() +
            "\n\tFirePower=" + getFirePower() +
            "\n\tCrewMembers=" + getCrewMembers().size() + 
            "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }
}
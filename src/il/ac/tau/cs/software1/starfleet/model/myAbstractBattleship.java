package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    
    private final List<Weapon> weapons;
    private final int costPerCrewMember;

    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, int baseCost, int engineCost, int costPerCrewMember, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers, baseCost, engineCost);
        this.weapons = weapons;
        this.costPerCrewMember = costPerCrewMember;
    }

    @Override
    public int getFirePower() {
        int totalFirePower = super.getFirePower(); // Start with the base firepower from myAbstractSpaceship
        for (Weapon weapon : weapons) {
            totalFirePower += weapon.getFirePower();
        }
        return totalFirePower;
    }

    // The weapons that are installed on the ship
	public List<Weapon> getWeapon() {
		return weapons;
	}

    @Override
    public int getAnnualMaintenanceCost() {
        return super.getAnnualMaintenanceCost() + getWeaponCost() + costPerCrewMember * getCrewMembers().size();
    }

    // Helper method to calculate the total annual maintenance cost of all weapons on the ship
    protected int getWeaponCost() {
        int totalWeaponCost = 0;
        for (Weapon weapon : weapons) {
            totalWeaponCost += weapon.getAnnualMaintenanceCost();
        }
        return totalWeaponCost;
    }

    @Override
    public String toString() {
        return super.toString() +
            "\n\tWeaponArray=" + getWeapon().toString();
    }
}
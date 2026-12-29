package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    
    private final List<Weapon> weapons;

    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    @Override
    public int getFirePower() {
        int totalFirePower = getFirePower(); // Start with the base firepower from myAbstractSpaceship
        for (Weapon weapon : weapons) {
            totalFirePower += weapon.getFirePower();
        }
        return totalFirePower;
    }

    // The weapons that are installed on the ship
	public List<Weapon> getWeapon() {
		return weapons;
	}
}
package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A stealth cruiser: a fighter that also has a cloaking device.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class StealthCruiser extends Fighter {

	private static int cloakingDeviceCount = 0;
	private static final int CLOAKING_DEVICE_COST = 50;
	private static final String STANDARD_WEAPON_NAME = "Laser Cannons";
	private static final int STANDARD_WEAPON_FIRE_POWER = 10;
	private static final int STANDARD_WEAPON_ANNUAL_MAINTENANCE_COST = 100;

	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		cloakingDeviceCount++;
	}

	// Creates a stealth cruiser with the standard weapons (see the assignment document)
	public StealthCruiser(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers) {
		this(name, commissionYear, maximalSpeed, crewMembers,
			List.of(new Weapon(STANDARD_WEAPON_NAME, STANDARD_WEAPON_FIRE_POWER, STANDARD_WEAPON_ANNUAL_MAINTENANCE_COST)));
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return CLOAKING_DEVICE_COST * cloakingDeviceCount + super.getAnnualMaintenanceCost();
	}
}

package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip extends myAbstractSpaceship {

	private static final int BASE_COST = 3000;
	private static final int ENGINE_COST = 0;
	private static final int CARGO_COST_PER_MEGATON = 5;
	private static final int PASSENGER_COST = 3;
	private final int cargoCapacity;
	private final int passengerCapacity;

	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
		super(name, commissionYear, maximalSpeed, crewMembers, BASE_COST, ENGINE_COST);
		this.cargoCapacity = cargoCapacity;
		this.passengerCapacity = passengerCapacity;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return super.getAnnualMaintenanceCost()
			+ cargoCapacity * CARGO_COST_PER_MEGATON
			+ passengerCapacity * PASSENGER_COST;
	}

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		return cargoCapacity;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		return passengerCapacity;
	}

	@Override
	public String toString() {
		return super.toString() +
			"\n\tCargoCapacity=" + getCargoCapacity() +
			"\n\tPassengerCapacity=" + getPassengerCapacity();
	}
}

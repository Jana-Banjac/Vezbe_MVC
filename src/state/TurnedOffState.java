package state;

public class TurnedOffState implements CarBehaviour { // ako je auto ugasen, ne mozemo da mu menjamo stanje dok ga ne upalimo

	private Car car; // pravimo objekat da mozemo da mu menjamo stanje
	
	public TurnedOffState(Car car) {
		this.car = car;
	}

	@Override
	public void turnOn() {
		car.setCurrentState(car.getTurnedOnState()); // postavi trenutno stanje na ukljuceno
		System.out.println("Car is turned on...");
	}

	@Override
	public void turnOff() {  // nema promene stanja ako je auto vec ugasen i hocemo da ga ugasimo
		System.out.println("Car is already turned off...");
	}

	@Override
	public void goIdle() { // auto stoji, nema promene stanja
		System.out.println("You can't do this. Car is turned off.");
	}

	@Override
	public void move() { // auto stoji, nema promene stanja
		System.out.println("You can't do this. Car is turned off.");
	}

}

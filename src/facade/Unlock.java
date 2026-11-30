package facade;

public class Unlock {

	private Car car;
	private int remoteCode;
	
	
	public Unlock(Car car, int remoteCode) {
		this.car = car;
		this.remoteCode = remoteCode;
	}
	
	public String unlockTheCar() {
		if(car.getRemoteCode() == remoteCode)
			return "Car is now unlocked.";
		return null; // ako se ne poklapa kod, nikakav konktakt niti poruka nisu dozvoljeni
	}
	
}

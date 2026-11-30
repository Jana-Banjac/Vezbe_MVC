package facade;

public class Contact {

	private Car car;
	private String carKey;
	
	
	public Contact(Car car, String carKey) {
		this.car = car;
		this.carKey = carKey;
	}
	
	public String giveContact() {
		if(car.getCarKey() == carKey)
			return "Engine started.";
		return null;
	}
		
}

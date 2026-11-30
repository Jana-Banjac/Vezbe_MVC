package state;

public class TestState {

	public static void main(String[] args) {
		Car car = new Car();
		
		car.turnOff(); // ocekivan ispis: ugasen je
		car.turnOn();  // ocekivan ispis: upaljen je
		car.move(); // ocekivan ispis: u pokretu je
		car.turnOff(); // ocekivan ispis: krece se i ne moze da se ugasi
		car.goIdle(); // ocekivan ispis: u leru je
		car.turnOff(); // ocekivan ispis: ugasen je
	}

}

package facade;

public class TestFacade {

	public static void main(String[] args) {
		Car car = new Car();
		Car car2 = new Car();
		Car car3 = new Car();
		
		CarFacade carFacade = new CarFacade(car, 1234, "key");
		CarFacade carFacade2 = new CarFacade(car2, 1235, "key");
		CarFacade carFacade3 = new CarFacade(car3, 1234, "key3");
		
		System.out.println(carFacade.startTheCar());
		System.out.println(carFacade2.startTheCar());
		System.out.println(carFacade3.startTheCar());
		
	}

}

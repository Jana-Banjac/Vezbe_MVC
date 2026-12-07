package builder1;

public class CapricciosaBuilder implements PizzaBuilder {
	private Pizza pizza = new Pizza();
	
	public void putDough() {
		pizza.setDough("integralno");
	}
	public void putSauce() {
		pizza.setSauce("paradajz sos");
	}
	public void putCheese() {
		pizza.setCheese("c");
	}
	public void putMeat() {
		pizza.setMeat("skampi");
	}
	
	public Pizza getPizza() {
		return this.pizza;
	}

}

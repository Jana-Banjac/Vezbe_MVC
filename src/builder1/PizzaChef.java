package builder1;

public class PizzaChef implements PizzaBuilder {
	
	private PizzaBuilder pizzaBuilder;
	
	public PizzaChef(PizzaBuilder pizzaBuilder) {
		this.pizzaBuilder = pizzaBuilder;
	}
	
	public Pizza getPizza() {
		return this.pizzaBuilder.getPizza();
	}
	
	public void makePizza() {
		this.pizzaBuilder.putDough();
		this.pizzaBuilder.putSauce();
		this.pizzaBuilder.putCheese();
		this.pizzaBuilder.putMeat();
	}

	@Override
	public void putDough() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void putSauce() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void putCheese() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void putMeat() {
		// TODO Auto-generated method stub
		
	}

}

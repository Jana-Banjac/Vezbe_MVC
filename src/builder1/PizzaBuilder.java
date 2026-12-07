package builder1;

public interface PizzaBuilder {
	
	abstract void putDough();
	abstract void putSauce();
	abstract void putCheese();
	abstract void putMeat();
	abstract Pizza getPizza();
}

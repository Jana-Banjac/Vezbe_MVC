package state;

//import java.awt.Taskbar.State;

public class Car implements CarBehaviour {
	
	private TurnedOffState turnedOffState;
	private TurnedOnState turnedOnState;
	private IdleState idleState;
	private MovingState movingState;
	
	public CarBehaviour currentState; 
	
	// lazy loading
	public Car() {
		turnedOffState = new TurnedOffState(this); // this kao parametar jer radimo bas nad ovim automobilom
		turnedOnState = new TurnedOnState(this);
		idleState = new IdleState(this);
		movingState = new MovingState(this);
		
		currentState = turnedOffState; // pocetno stanje je da je auto ugasen
	}

	@Override
	public void turnOn() {
		currentState.turnOn(); // kako ce znati prethodno stanje? --> ta logika je izdvojena u posebne klase
	}

	@Override
	public void turnOff() {
		currentState.turnOff();
	}

	@Override
	public void goIdle() {
		currentState.goIdle();
	}

	// getters and setters
	public TurnedOffState getTurnedOffState() {
		return turnedOffState;
	}

	public void setTurnedOffState(TurnedOffState turnedOffState) {
		this.turnedOffState = turnedOffState;
	}

	public TurnedOnState getTurnedOnState() {
		return turnedOnState;
	}

	public void setTurnedOnState(TurnedOnState turnedOnState) {
		this.turnedOnState = turnedOnState;
	}

	public IdleState getIdleState() {
		return idleState;
	}

	public void setIdleState(IdleState idleState) {
		this.idleState = idleState;
	}

	public MovingState getMovingState() {
		return movingState;
	}

	public void setMovingState(MovingState movingState) {
		this.movingState = movingState;
	}

	public CarBehaviour getCurrentState() {
		return currentState;
	}

	public void setCurrentState(CarBehaviour currentState) {
		this.currentState = currentState;
	}

	@Override
	public void move() {
		currentState.move();
	}
	
	// ovo je komplikovano jer imamo puno metoda u else if
	/*private State state;
	
	public void turnOn() {
		if(state.instanceOf(turnedOn)) {
			System.out.println("Car is already turned on");
		} else(state.instanceOf(idle)) {
			System.out.println("Car is already turned on");
		} else(state.instanceOf(moving)) {
			System.out.println("Car is already turned on");
		} else(state.instanceOf(turnedOff)) {
			state = turnedOn;
		}
	}
	
	public void turnOff() {
		
	} */
}

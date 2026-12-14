package factoryMethod;

import simpleFactory.Bill;

public abstract class BillManager {
	
	Bill bill;
	
	public void calculateBill(String type) {
		bill = createBill(type);
		bill.pay();
	}

	protected abstract Bill createBill(String type);

}

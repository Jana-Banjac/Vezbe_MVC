package abstractFactory;

import simpleFactory.Bill;

public class BillManager {

	Bill bill;
	BillFactory billfactory;
	public BillManager(BillFactory billfactory) {
		this.billfactory = billfactory;
	}
	
	public void processBill(String type) {
		//bill = billfactory;
		
	}
}

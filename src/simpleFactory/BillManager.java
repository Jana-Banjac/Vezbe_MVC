package simpleFactory;

public class BillManager {
	
	Bill bill;
	BillFactory billFactory;
	
	public BillManager(BillFactory billFactory) {
		this.billFactory = billFactory;
	}

	public void processBill(String type) {
		/*if(type.equals("Electricity"))
			bill = new ElectricityBill();
		else if(type.equals("Gas"))
			bill = new GasBill();
		else
			bill = new UtilityBill();
		*/
		bill = billFactory.createBill(type);
		bill.pay();
	}

}

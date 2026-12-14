package factoryMethod;

import simpleFactory.Bill;
import simpleFactory.ElectricityBill;
import simpleFactory.GasBill;
import simpleFactory.UtilityBill;

public class ConcreteBillManager extends BillManager {

	@Override
	public Bill createBill(String type) {
		if(type.equals("Electricity"))
			return new ElectricityBill();
		else if(type.equals("Gas"))
			return new GasBill();
		else if(type.equals("Utility"))
			return new UtilityBill();
		else 
			return null;
	}

}

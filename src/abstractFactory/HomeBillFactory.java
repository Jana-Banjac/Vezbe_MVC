package abstractFactory;

import simpleFactory.Bill;

public class HomeBillFactory extends BillFactory {

	@Override
	public Bill createBill(String type) {
		if(type.endsWith("Kindergarten"))
			return new KindergartenBill();
		else if(type.equals("Housecleaning"))
			return new HousecleaningBill();
		else
			return null;
	}

}

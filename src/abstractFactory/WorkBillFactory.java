package abstractFactory;

import simpleFactory.Bill;

public class WorkBillFactory extends BillFactory {

	@Override
	public Bill createBill(String type) {
		if(type.endsWith("Tax"))
			return new TaxBill();
		else if(type.equals("VAT"))
			return new VatBill();
		else
			return null;
	}

}

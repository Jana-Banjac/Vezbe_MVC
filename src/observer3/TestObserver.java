package observer3;

import observer3.ExchangeOffice;
import observer3.NationalBank;

public class TestObserver {

	public static void main(String[] args) {
		NationalBank bank = new NationalBank();
		ExchangeOffice exOffice= new ExchangeOffice();
		
		bank.addListener(exOffice);

		bank.setEurPrice(117.45);
		bank.setUsdPrice(105);
	}

}

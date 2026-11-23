package observer1;

import observer1.ExchangeOffice;
import observer1.NationalBank;

public class TestObserver {

	public static void main(String[] args) {
		NationalBank bank = new NationalBank();
		ExchangeOffice exOffice= new ExchangeOffice();
		
		bank.addObserver(exOffice);
		
		bank.setEurPrice(117.5);
		bank.setUsdPrice(101);
	}

}

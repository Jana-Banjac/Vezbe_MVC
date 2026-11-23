package observer2;

import observer2.ExchangeOffice;
import observer2.NationalBank;

public class TestObserver {

	public static void main(String[] args) {
		NationalBank bank = new NationalBank();
		ExchangeOffice exOffice= new ExchangeOffice();
		
		bank.addObserver(exOffice); // jedan observer u listi
		
		bank.setEurPrice(117.55);
		bank.setUsdPrice(110);

	}

}

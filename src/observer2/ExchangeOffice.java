package observer2;

import java.util.Observable;
import java.util.Observer;

//prevazidjeno od verzije 9 >> ima i bolji nacin!!
public class ExchangeOffice implements Observer {
	
	private double eurPrice, usdPrice;
	
	

	// ima observable objekat >> bolje nego prvi nacin
	@Override
	public void update(Observable o, Object arg) {
		NationalBank bank = (NationalBank) o;
		this.eurPrice = bank.getEurPrice();
		this.usdPrice = bank.getUsdPrice();
		
		sendSMS();
	}
	
	public void sendSMS() {
		System.out.println("New price of EUR is: " + eurPrice);
		System.out.println("New price of USD is: " + usdPrice);
	}

}

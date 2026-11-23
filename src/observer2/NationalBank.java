package observer2;

import java.util.Observable;

// prevazidjeno od verzije 9 >> ima i bolji nacin!!
public class NationalBank extends Observable {
	private double eurPrice, usdPrice;

	
	// treba nam i get da bismo uklasi observera mogli da preuzmemo vrednosti u Observer klasi 
	public double getEurPrice() {
		return eurPrice;
	}

	public void setEurPrice(double eurPrice) {
		this.eurPrice = eurPrice;
		setChanged(); // iz Observable abs klase
		notifyObservers();
	}

	public double getUsdPrice() {
		return usdPrice;
	}

	public void setUsdPrice(double usdPrice) {
		this.usdPrice = usdPrice;
		setChanged(); 
		notifyObservers();
	}
	
	
}

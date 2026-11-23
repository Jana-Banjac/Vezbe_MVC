package observer3;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

public class NationalBank {

	private double eurPrice, usdPrice;
	
	// observable <=> support
	private PropertyChangeSupport support;
	
	public NationalBank() {
		support = new PropertyChangeSupport(this); // lazy loading
	}
	
	public void addListener(PropertyChangeListener listener) {
		support.addPropertyChangeListener(listener);
	}
	
	public void removeListener(PropertyChangeListener listener) {
		support.removePropertyChangeListener(listener);
	}

	public void setEurPrice(double eurPrice) {
		support.firePropertyChange("eur", this.eurPrice, eurPrice); // nova pa stara vrednost
		this.eurPrice = eurPrice;
	}

	public void setUsdPrice(double usdPrice) {
		support.firePropertyChange("usd", this.usdPrice, usdPrice);
		this.usdPrice = usdPrice;
	}
	
}

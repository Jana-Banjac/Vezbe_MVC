package strategy;

public class TestStrategy {

	public static void main(String[] args) {
		
		ShoppingCart studentShoppingCart = new ShoppingCart(new StudentDiscount()); // prosledjujemo objektu koja strategija je u pitanju
		ShoppingCart pensionersShoppingCart = new ShoppingCart(new PensionersDiscount());
		
		double amount = 100;
		
		System.out.println("Popust za studente je: " + studentShoppingCart.calculateTotal(amount));
		System.out.println("Popust za penzionere je: " + pensionersShoppingCart.calculateTotal(amount));

		// BufferedWriter -- upisivanje podataka u neki stream (tok podataka) -- cuva fajlove u .txt !!! 
		// 		cuvamo log, tj bas polje koje smo koristili za upis loga
		// BufferedReader -- isto kao writer, samo za import
		// 		metoda readLine!!! -- cita linije .txt fajla -- program te linije vide kao obican string
		// 			zadatak -- napraviti logiku koja ce citati komandu po komandu
		
		// ObjectOutputStream -- omogucava pisanje objekata u stream -- sluzi za crtez, tj cuva .bin fajlove
		// ObjectInputStream -- isto kao output, samo za import
	}

}

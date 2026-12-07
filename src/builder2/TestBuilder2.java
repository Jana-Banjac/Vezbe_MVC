package builder2;

public class TestBuilder2 {

	public static void main(String[] args) {
		Sandwich.Builder builder = new Sandwich.Builder("integralno"); // jedio obelezje koje se od nas zahteva
		
		// dodavanje ostalih sastojaka
		builder.spread("pavlaka").spread("urnebes").meat("sunka").salad("zelena").spread("majonez"); // moze se dodavati/menjati spreads/meat/salad bilo kojim redom sve dok ne kreiramo sam sendvic
		builder.salad("paradajz");
		Sandwich sandwich = builder.build(); // sad vise nema menjaja/dodavanja

		System.out.println(sandwich);
	}

}

package builder2;

import java.util.ArrayList;

public class Sandwich {

	private String bread;
	private ArrayList<String> spreads;
	private ArrayList<String> meat;
	private ArrayList<String> salads; 
	
	public Sandwich(Builder builder) {
		bread = builder.bread;
		spreads = builder.spreads;
		meat = builder.meat;
		salads = builder.salads;
	}
	
	
	@Override
	public String toString() {
		return "Sandwich [bread=" + bread + ", spreads=" + spreads + ", meat=" + meat + ", salads=" + salads + "]";
	}



	public static class Builder{ // inner class -- njena osnova je buildanje array listi; po pravilu je unutrasnja klsa uvek static
		// kreira liste za osnovnu klasu
		private String bread;
		private ArrayList<String> spreads;
		private ArrayList<String> meat;
		private ArrayList<String> salads;
		
		public Builder(String bread) {
			this.bread = bread;
			spreads = new ArrayList<String>();
			meat = new ArrayList<String>();
			salads = new ArrayList<String>();
		}

		public Builder spread(String spread) { // ne treba cela lista namaza nego jedan konkretan string koji se prosledjuje -- korisnik ne zna na pocetku koji sve premazi idu u njegov sendvic
			spreads.add(spread);
			return this; 
		}

		public Builder meat(String meat1) {
			meat.add(meat1);
			return this;
		}

		public Builder salad(String salad) {
			salads.add(salad);
			return this;
		}
		
		public Sandwich build() {
			return new Sandwich(this);
		}
		
	}
}

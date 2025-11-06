package h1;

public class H1_main {

	// static Variabeln damit ich sie in der main methode aufrufen kann
	static double guthaben = -100;
	static double monEingang = 200;
	static boolean negativ = false;
	static int rating = -2;
	static boolean warnhinweis = false;
	
	// static main weil eclipse das so will
	public static void main(String[] args) {
		rating();
		
	}
	
	private static void rating() {
		if(guthaben < 0) {
			negativ = true;
			boolean monEingangGroesserGuthaben = -(guthaben) <= monEingang;
			if(monEingangGroesserGuthaben) {
				rating += 1;
			}
			else {
				rating -= 1;
			}
			if (rating < 0 && monEingangGroesserGuthaben) {
				warnhinweis = true;
			}
		}
		if(guthaben > 0) {
			rating += 3;
		}
		if(guthaben == 0) {
			rating += 2;
		}
		
		// Ausgabe der Werte
		System.out.println("negativ " + negativ + " Rating " + rating + " warnhinweis " + warnhinweis);
		
	}

}

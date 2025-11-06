package h2;

public class H2_main {

	static int jahr = 2025;
	static boolean schalt;
	
	public static void main(String[] args) {
		
		schalt = check(jahr);
		System.out.println(jahr + " ist ein Schaltjahr?: " + schalt);
	}
	
	
	public static boolean check (int jahr) {
		if(jahr % 4 == 0) {
			return !(jahr % 100 == 0);
		}
		return false;
	}

}

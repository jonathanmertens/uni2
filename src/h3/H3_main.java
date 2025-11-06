package h3;

public class H3_main {

	static int max = 10;
	static int fix = 5;
	static int wartend = 1;
	static boolean istVoll = false;
	
	
	public static void main(String[] args) {
		
		while(wartend > 0 && !(istVoll = (max <= fix))) {
			wartend -= 1;
			fix +=1;
		}
		System.out.println("Wartend: " + wartend + " Fix: " + fix + " Max: " + max + " Voll?: " + istVoll);
	}
}








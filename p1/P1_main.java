package p1;

public class P1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
	
	public static Betrag summe(Betrag a, Betrag b) {
		Betrag result = new Betrag(0, 0); 
		result.setEuro(a.getEuro() + b.getEuro());
		result.setCent(a.getCent() + b.getCent()); 
		return result;
	}

}

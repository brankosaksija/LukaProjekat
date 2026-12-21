package luka;

public class Tanker extends TeretniBrod {

	public Tanker(String naziv, double duzina, int brojDana, double nosivost) {
		super(naziv, duzina, brojDana, nosivost);
	}

	@Override
	public double taksaPoDanu() {
		// 300 je dodatak jer prevozi opasan teret (nafta, gas)
		return getNosivost() * 0.02 + 300;
	}

	@Override
	public String getTip() {
		return "Tanker";
	}
}
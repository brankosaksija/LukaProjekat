package luka;

public class Kruzer extends PutnickiBrod {

	public Kruzer(String naziv, double duzina, int brojDana, int brojPutnika) {
		super(naziv, duzina, brojDana, brojPutnika);
	}

	@Override
	public double taksaPoDanu() {
		return getBrojPutnika() * 0.5 + getDuzina() * 2;
	}

	@Override
	public String getTip() {
		return "Kruzer";
	}
}
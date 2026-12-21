package luka;

public class KontejnerskiBrod extends TeretniBrod {

	public KontejnerskiBrod(String naziv, double duzina, int brojDana, double nosivost) {
		super(naziv, duzina, brojDana, nosivost);
	}

	@Override
	public double taksaPoDanu() {
		return getDuzina() * 3 + getNosivost() * 0.01;
	}

	@Override
	public String getTip() {
		return "Kontejnerski";
	}
}
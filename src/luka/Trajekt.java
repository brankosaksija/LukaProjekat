package luka;

public class Trajekt extends PutnickiBrod {

	public Trajekt(String naziv, double duzina, int brojDana, int brojPutnika) {
		super(naziv, duzina, brojDana, brojPutnika);
	}

	@Override
	public double taksaPoDanu() {
		// trajekt dolazi cesto pa placa malu fiksnu taksu
		return 150;
	}

	@Override
	public String getTip() {
		return "Trajekt";
	}
}
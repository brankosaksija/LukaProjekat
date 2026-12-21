package luka;

public abstract class PutnickiBrod extends Brod {

	private int brojPutnika;

	public PutnickiBrod(String naziv, double duzina, int brojDana, int brojPutnika) {
		super(naziv, duzina, brojDana);
		setBrojPutnika(brojPutnika);
	}

	public int getBrojPutnika() {
		return brojPutnika;
	}

	public void setBrojPutnika(int brojPutnika) {
		if (brojPutnika < 0) {
			throw new IllegalArgumentException("Broj putnika ne moze biti negativan!");
		}
		this.brojPutnika = brojPutnika;
	}
}
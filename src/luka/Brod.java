package luka;

public abstract class Brod implements Popravljiv {

	private String naziv;
	private double duzina;
	private int brojDana;
	private String status;

	public Brod(String naziv, double duzina, int brojDana) {
		setNaziv(naziv);
		setDuzina(duzina);
		setBrojDana(brojDana);
		this.status = "U luci";
	}

	public String getNaziv() {
		return naziv;
	}

	public void setNaziv(String naziv) {
		if (naziv == null || naziv.trim().isEmpty()) {
			throw new IllegalArgumentException("Naziv ne sme biti prazan!");
		}
		this.naziv = naziv.trim();
	}

	public double getDuzina() {
		return duzina;
	}

	public void setDuzina(double duzina) {
		if (duzina <= 0) {
			throw new IllegalArgumentException("Duzina mora biti veca od 0!");
		}
		this.duzina = duzina;
	}

	public int getBrojDana() {
		return brojDana;
	}

	public void setBrojDana(int brojDana) {
		if (brojDana < 1) {
			throw new IllegalArgumentException("Broj dana mora biti najmanje 1!");
		}
		this.brojDana = brojDana;
	}

	public String getStatus() {
		return status;
	}

	@Override
	public void posaljiNaPopravku() {
		if (status.equals("Na popravci")) {
			throw new IllegalArgumentException("Brod je vec na popravci!");
		}
		status = "Na popravci";
	}

	@Override
	public void zavrsiPopravku() {
		if (status.equals("U luci")) {
			throw new IllegalArgumentException("Brod nije na popravci!");
		}
		status = "U luci";
	}

	public double ukupnaTaksa() {
		return taksaPoDanu() * brojDana;
	}

	public abstract double taksaPoDanu();

	public abstract String getTip();
}
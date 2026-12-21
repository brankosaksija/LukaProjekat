package luka;

public abstract class TeretniBrod extends Brod {

	private double nosivost;

	public TeretniBrod(String naziv, double duzina, int brojDana, double nosivost) {
		super(naziv, duzina, brojDana);
		setNosivost(nosivost);
	}

	public double getNosivost() {
		return nosivost;
	}

	public void setNosivost(double nosivost) {
		if (nosivost <= 0) {
			throw new IllegalArgumentException("Nosivost mora biti veca od 0!");
		}
		this.nosivost = nosivost;
	}
}
package luka;

import java.util.ArrayList;

public class Luka {

	private String naziv;
	private int kapacitet;
	private ArrayList<Brod> brodovi;

	public Luka(String naziv, int kapacitet) {
		if (kapacitet <= 0) {
			throw new IllegalArgumentException("Kapacitet mora biti veci od 0!");
		}
		this.naziv = naziv;
		this.kapacitet = kapacitet;
		this.brodovi = new ArrayList<>();
	}

	public String getNaziv() {
		return naziv;
	}

	public int getKapacitet() {
		return kapacitet;
	}

	public ArrayList<Brod> getBrodovi() {
		return brodovi;
	}

	public int getBrojBrodova() {
		return brodovi.size();
	}

	public void pristani(Brod brod) {
		if (brodovi.size() >= kapacitet) {
			throw new IllegalArgumentException("Luka je puna!");
		}
		for (Brod b : brodovi) {
			if (b.getNaziv().equalsIgnoreCase(brod.getNaziv())) {
				throw new IllegalArgumentException("Brod sa tim nazivom je vec u luci!");
			}
		}
		brodovi.add(brod);
	}

	public void isplovi(Brod brod) {
		if (brod.getStatus().equals("Na popravci")) {
			throw new IllegalArgumentException("Brod je na popravci i ne moze da isplovi!");
		}
		brodovi.remove(brod);
	}

	public double ukupanPrihod() {
		double suma = 0;
		for (Brod b : brodovi) {
			suma = suma + b.ukupnaTaksa();
		}
		return suma;
	}
}
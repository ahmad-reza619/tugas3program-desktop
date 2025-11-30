package main;

public class Diskon extends MenuItem {
	
	private double diskon;
	
	public Diskon(String nama, double harga, String kategori, double diskon) {
		super(nama, harga, kategori);
		this.diskon = diskon;
	}
	
	public double getDiskon() {
		return this.diskon;
	}
	
	private double getHargaDiskon() {
		return this.getHarga() - (this.getHarga() * this.diskon / 100);
	}
	
	@Override
	public String tampilMenu() {
		return "["+ this.getKategori() +"] " + this.getNama() + " (Diskon!: " + this.getHargaDiskon() + " Original Harga: " + this.getHarga() + ")";
	}
	@Override
	public String toString() {
		return "DISKON;" + this.getKategori() + ";" + this.getNama() + ";" + this.getHarga() + ";" + this.diskon;
	}
}

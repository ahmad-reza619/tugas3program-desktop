package main;

public class Makanan extends MenuItem {
	
	public Makanan(String nama, double harga) {
		super(nama, harga, "Makanan");
	}
	
	@Override
	public String tampilMenu() {
		return "[Makanan] " + this.getNama() + " (" + this.getHarga() +")";
	}
	@Override
	public String toString() {
		return "MAKANAN;" + this.getNama() + ";" + this.getHarga();
	}
	
}

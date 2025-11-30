package main;

public class Minuman extends MenuItem {
	public Minuman(String nama, double harga) {
		super(nama, harga, "Minuman");
	}
	
	@Override
	public String tampilMenu() {
		return "[Minuman] " + this.getNama() + " (" + this.getHarga() +")";
	}
	@Override
	public String toString() {
		return "MINUMAN;" + this.getNama() + ";" + this.getHarga();
	}
}

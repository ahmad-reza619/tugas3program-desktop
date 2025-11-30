package main;

public abstract class MenuItem {
	private String nama;
	private double harga;
	private String kategori;
	
	public MenuItem(String nama, double harga, String kategori) {
		this.nama = nama;
		this.harga = harga;
		this.kategori = kategori;
	}
	
	public String getNama() {
		return this.nama;
	}
	
	public double getHarga() {
		return this.harga;
	}
	public String getKategori() {
		return this.kategori;
	}
	
	abstract public String tampilMenu();
	
	@Override
	abstract public String toString();
}

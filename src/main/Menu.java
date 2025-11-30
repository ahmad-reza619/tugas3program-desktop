package main;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
	private ArrayList<MenuItem> menu = new ArrayList<MenuItem>();
	
	public void addMenu(Scanner s) {
		System.out.print("Kategori(Makanan/Minuman/Diskon):");
		String tipe = s.nextLine();
		String nama;
		double harga;
		
		MenuItem item;
		
		switch (tipe) {
			case "Makanan":
				System.out.print("Nama:");
				nama = s.nextLine();
				System.out.print("Harga:");
				harga = Double.parseDouble(s.nextLine());
				item = new Makanan(nama, harga);
				break;
			case "Minuman":
				System.out.print("Nama:");
				nama = s.nextLine();
				System.out.print("Harga:");
				harga = Double.parseDouble(s.nextLine());
				item = new Minuman(nama, harga);
				break;
			case "Diskon":
				System.out.print("Nama:");
				nama = s.nextLine();
				System.out.print("Harga:");
				harga = Double.parseDouble(s.nextLine());
				System.out.print("Jenis(Makanan / Minuman):");
				String jenis = s.nextLine();
				System.out.print("Diskon:");
				double diskon = Double.parseDouble(s.nextLine());
				item = new Diskon(nama, harga, jenis, diskon);
				break;
			default:
				System.out.println("Pilihan Invalid!");
				return;
		}
		
		this.menu.add(item);
	}
	
	public void tampilMenu() {
		System.out.println("MENU");
		System.out.println("---------");
		for (int i = 0; i < this.menu.size(); i++) {
			MenuItem item = this.menu.get(i);
			
			System.out.println(+ i + 1 + "." +item.tampilMenu());
		}
	}
	
	public MenuItem getMenuByIndex(int index) {
		MenuItem item = null;
		try {
			item = this.menu.get(index);
		} catch (IndexOutOfBoundsException e) {
			System.out.println("Nomor menu salah!");
		}
		
		return item;
	}
	
	public void saveMenu() throws IOException {
		File f = new File("menu.txt");
		BufferedWriter fw = new BufferedWriter(new FileWriter(f));
			
		for (int i = 0; i < this.menu.size(); i++) {
			MenuItem item = this.menu.get(i);
			fw.write(item.toString() + "\n");
		}
		fw.close();
	}
	
	public void loadMenu() throws IOException {
		File f = new File("menu.txt");
		if (!f.exists()) return;
		
		BufferedReader r = new BufferedReader(new FileReader(f));
		
		String line;
		while ((line = r.readLine()) != null) {
			String[] splitted = line.split(";");
			
			String kategori = splitted[0];
			switch (kategori) {
				case "MAKANAN":
					String nama = splitted[1];
					double harga = Double.parseDouble(splitted[2]);
					Makanan m = new Makanan(nama, harga);
					this.menu.add(m);
					break;
				case "MINUMAN":
					String namaMinum = splitted[1];
					double hargaMinum = Double.parseDouble(splitted[2]);
					Minuman minum = new Minuman(namaMinum, hargaMinum);
					this.menu.add(minum);
					break;
				case "DISKON":
					String kategoriDiskon = splitted[1];
					String namaDiskon = splitted[2];
					double hargaOriDiskon = Double.parseDouble(splitted[3]);
					double diskon = Double.parseDouble(splitted[4]);
					Diskon d = new Diskon(namaDiskon, hargaOriDiskon, kategoriDiskon, diskon);
					this.menu.add(d);
					break;
			}
			
		}
		r.close();
	}
}

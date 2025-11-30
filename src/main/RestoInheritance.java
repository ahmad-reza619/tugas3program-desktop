package main;

import java.io.IOException;
import java.util.Scanner;

public class RestoInheritance {
	private Scanner s = new Scanner(System.in);
	
	public static void main(String[] args) {
		System.out.println("Selamat datang di Restoran!");
		Scanner s = new Scanner(System.in);
		Menu m = new Menu();
		
		try {
			m.loadMenu();
		} catch (IOException e) {
			System.out.println("Terjadi kesalahan saat load file menu" + e.getMessage());
		}
		
		while (true) {
			System.out.println("1. Tambah Menu");
			System.out.println("2. Tampilkan Menu");
			System.out.println("3. Buat Pesanan");
			System.out.println("4. Keluar");
			
			int pilihan = Integer.parseInt(s.nextLine());
			
			switch (pilihan) {
				case 1:
					m.addMenu(s);
				case 2:
					m.tampilMenu();
					break;
				case 3:
					buatPesanan(s, m);
					break;
				case 4:
					s.close();
					try {
						m.saveMenu();
					} catch (IOException e) {
						System.out.println("Gagal menyimpan menu");
					}
					
					System.exit(0);
					return;
			}
		}
		
		
	}
	
	private static void buatPesanan(Scanner s, Menu m) {
		Pesanan p = new Pesanan();
		while (true) {
			m.tampilMenu();
			System.out.print("Pilih nomor menu(Ketik -1 untuk berhenti):");
			String input = s.nextLine();
			int nomor = Integer.parseInt(input);
			
			if (nomor == -1) {
				break;
			}
			
			MenuItem item = m.getMenuByIndex(nomor - 1);
			
			if (item == null) {
				return;
			}
			
			p.addPesanan(item);
		}
		
		p.tampilStruk();
		try {
			p.saveStruk();
		} catch (IOException e) {
			System.out.println("Terjadi kesalahan saat menyimpan struk" + e.getMessage());
		}
		
	}
}

package main;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class Pesanan {
	private ArrayList<MenuItem> pesanan = new ArrayList<MenuItem>();
	
	public void addPesanan(MenuItem item) {
		this.pesanan.add(item);
	}
	
	public void tampilStruk() {
		double subtotal = 0;
		double totalDiskon = 0;
		
		System.out.println("STRUK PESANAN");
		System.out.println("==============");
		
		for (int i = 0; i < this.pesanan.size(); i++) {
			MenuItem item = this.pesanan.get(i);
			
			System.out.println(item.tampilMenu());
			
			subtotal += item.getHarga();
			if (item instanceof Diskon) {
				totalDiskon += item.getHarga() - (item.getHarga() * ((Diskon) item).getDiskon() / 100);
			}
		}
		
		
		System.out.println("Total Sebelum Diskon:" + subtotal);
		System.out.println("Total Diskon:" + totalDiskon);

		System.out.println("Total Setelah Diskon:" + (subtotal - totalDiskon) + "\n");
	}
	
	public void saveStruk() throws IOException {
		double subtotal = 0;
		double totalDiskon = 0;
		
		File f = new File("struk.txt");
		
		BufferedWriter w = new BufferedWriter(new FileWriter(f));
		
		w.write("STRUK PESANAN\n");
		w.write("==============\n");
		
		for (int i = 0; i < this.pesanan.size(); i++) {
			MenuItem item = this.pesanan.get(i);
			
			w.write(item.tampilMenu() + "\n");
			
			subtotal += item.getHarga();
			if (item instanceof Diskon) {
				totalDiskon += item.getHarga() - (item.getHarga() * ((Diskon) item).getDiskon() / 100);
			}
		}
		
		
		w.write("Total Sebelum Diskon:" + subtotal + "\n");
		w.write("Total Diskon:" + totalDiskon + "\n");
		w.write("Total Setelah Diskon:" + (subtotal - totalDiskon) + "\n");
		
		w.close();
	}
}

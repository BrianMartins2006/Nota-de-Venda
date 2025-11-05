package view;

import model.ItemSale;
import model.Product;
import model.Sales;

public class main {

	public static void main(String[] args) {
				Product tv = new Product("Smart TV 50'", 2500.00);
				Product fone = new Product("Fone de Ouvido", 150.50);
				Product mouse = new Product("Mouse Óptico", 45.90);
				
				ItemSale item1 = new ItemSale(1, tv);
				ItemSale item2 = new ItemSale(3, fone);
				ItemSale item3 = new ItemSale(2, mouse);
				
				
				Sales mySale = new Sales();
				mySale.addItem(item1);
				mySale.addItem(item2);
				mySale.addItem(item3);
				
				
				InvoiceView printer = new InvoiceView();
				
				System.out.println("--- Gerando Nota Fiscal ---");
				printer.print(mySale);

	}

}

package view;

import model.InvoicePrinter;
import model.ItemSale;
import model.Sales;

public class InvoiceView implements InvoicePrinter {

	@Override
	public void print(Sales sale) {
		System.out.println("=========================================");
		System.out.println("          NOTA FISCAL - DETALHES         ");
		System.out.println("=========================================");
		System.out.printf("| %-20s | %6s | %6s |\n", "Produto", "Qtd", "Total");
		System.out.println("-----------------------------------------");

		for (ItemSale item : sale.getItems()) {
			String productName = item.getProduct().getName();
			Integer amount = item.getAmount();
			Double itemTotal = item.calculateItemTotal();
			
			System.out.printf("| %-20s | %6d | %6.2f |\n", productName, amount, itemTotal);
		}
		
		System.out.println("-----------------------------------------");
		Double finalTotal = sale.calculateTotalValue();
		System.out.printf("| %-20s | %15.2f |\n", "TOTAL GERAL:", finalTotal);
		System.out.println("=========================================");
		
	}

}

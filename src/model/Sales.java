package model;

import java.util.ArrayList;
import java.util.List;

public class Sales {
	private List<ItemSale> items = new ArrayList<>(); 
	private Double total = 0.0;
	
	
	
	public Sales() {
	}

	public void addItem(ItemSale item) {
		this.items.add(item);
	}

	public Double calculateTotalValue() {
		this.total = 0.0; 
		for (ItemSale item : items) {
			this.total += item.calculateItemTotal(); 
		}
		return this.total;
	}

	public List<ItemSale> getItems() {
		return items;
	}
}
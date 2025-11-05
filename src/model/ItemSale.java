package model;

public class ItemSale {
	private Integer amount;
	private Product product;
	
	
	public ItemSale(Integer amount, Product product) {
		this.amount = amount;
		this.product = product;
	}

	public Integer getAmount() {
		return amount;
	}

	public void setAmount(Integer amount) {
		this.amount = amount;
	}
	
	public Product getProduct() {
		return product;
	}
	
	public Double calculateItemTotal() {
		return this.amount * this.product.getPrice();
	}
}
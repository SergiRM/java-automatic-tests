package models;

import java.util.ArrayList;
import java.util.List;

public class Bill {

	private List<Product> products;

	public Bill() {
		products = new ArrayList<>();
	}

	public void addProduct(Product product) {
		products.add(product);
	}

	public double calculateTotal() {
		return products.stream().mapToDouble(Product::getPrice).sum();
	}

	public List<Product> getProducts() {
		return products;
	}

}

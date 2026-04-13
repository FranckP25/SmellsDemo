package com.smellsdemo;


public class OnlineStoreProduct {
	private String[] productNames = new String[100];
	private double[] productPrices = new double[100];
	private int[] productStock = new int[100];
	private int productCount = 0;

	public String[] getProductNames() {
		return productNames;
	}

	public double[] getProductPrices() {
		return productPrices;
	}

	public int[] getProductStock() {
		return productStock;
	}

	public int getProductCount() {
		return productCount;
	}

	public void restockProduct(int index, int quantity) {
		productStock[index] += quantity;
	}

	public double calculateOrderTotal(int productIndex, int quantity) {
		double price = productPrices[productIndex];
		double subtotal = price * quantity;
		double tax = subtotal * 0.08;
		double shipping = quantity > 5 ? 0 : 9.99;
		double discount = subtotal > 100 ? subtotal * 0.10 : 0;
		double total = subtotal + tax + shipping - discount;
		return total;
	}

	public void updateProductPrice(int index, double newPrice) {
		productPrices[index] = newPrice;
	}

	public void addProduct(String name, double price, int stock) {
		productNames[productCount] = name;
		productPrices[productCount] = price;
		productStock[productCount] = stock;
		productCount++;
	}

	public void removeProduct(int index) {
		for (int i = index; i < productCount - 1; i++) {
			productNames[i] = productNames[i + 1];
			productPrices[i] = productPrices[i + 1];
			productStock[i] = productStock[i + 1];
		}
		productCount--;
	}
}
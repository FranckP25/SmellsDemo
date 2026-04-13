package com.smellsdemo;

public class OnlineStore {
    private Customer customer = new Customer();
	private OnlineStoreProduct onlineStoreProduct = new OnlineStoreProduct();
	private String storeName;
    private String storeAddress;
    private String storeEmail;
    private String storePhone;
    private double totalRevenue;
    private int totalOrders;
    public OnlineStore(String name, String address, String email, String phone) {
        this.storeName = name;
        this.storeAddress = address;
        this.storeEmail = email;
        this.storePhone = phone;
        this.totalRevenue = 0;
        this.totalOrders = 0;
    }

    public void addProduct(String name, double price, int stock) {
        onlineStoreProduct.addProduct(name, price, stock);
    }

    public void removeProduct(int index) {
        onlineStoreProduct.removeProduct(index);
    }

    public void addCustomer(String name, String email, double balance) {
        customer.addCustomer(name, email, balance);
    }

    public double calculateOrderTotal(int productIndex, int quantity) {
        return onlineStoreProduct.calculateOrderTotal(productIndex, quantity);
    }

    public void processPayment(int customerIndex, double amount) {
        customer.processPayment(customerIndex, amount, this);
    }

    public void generateSalesReport() {
        System.out.println("=== Sales Report for " + storeName + " ===");
        System.out.println("Address: " + storeAddress);
        System.out.println("Email: " + storeEmail);
        System.out.println("Phone: " + storePhone);
        System.out.println("Total Orders: " + totalOrders);
        System.out.println("Total Revenue: $" + totalRevenue);
        System.out.println("Average Order Value: $" + (totalOrders > 0 ? totalRevenue / totalOrders : 0));
        System.out.println("=== Products ===");
        for (int i = 0; i < onlineStoreProduct.getProductCount(); i++) {
            System.out.println(onlineStoreProduct.getProductNames()[i] + " - $" + onlineStoreProduct.getProductPrices()[i] + " (Stock: " + onlineStoreProduct.getProductStock()[i] + ")");
        }
        System.out.println("=== Customers ===");
        for (int i = 0; i < customer.getCustomerCount(); i++) {
            System.out.println(customer.getCustomerNames()[i] + " - " + customer.getCustomerEmails()[i] + " (Balance: $" + customer.getCustomerBalances()[i] + ")");
        }
    }

    public void updateProductPrice(int index, double newPrice) {
        onlineStoreProduct.updateProductPrice(index, newPrice);
    }

    public void restockProduct(int index, int quantity) {
        onlineStoreProduct.restockProduct(index, quantity);
    }

    public String getStoreName() { return storeName; }
    public double getTotalRevenue() { return totalRevenue; }
    public int getTotalOrders() { return totalOrders; }

	public void setTotalRevenue(double totalRevenue) {
		this.totalRevenue = totalRevenue;
	}

	public void setTotalOrders(int totalOrders) {
		this.totalOrders = totalOrders;
	}

	public void printStoreDetails(String processorId) {
		System.out.println("Store: " + getStoreName());
		System.out.println("Revenue: " + getTotalRevenue());
		System.out.println("Orders: " + getTotalOrders());
		double avgOrder = getTotalRevenue() / getTotalOrders();
		double revenueGoal = 10000.00;
		double remaining = revenueGoal - getTotalRevenue();
		System.out.println("Average order value: " + avgOrder);
		System.out.println("Revenue remaining to goal: " + remaining);
		System.out.println("Processor ID: " + processorId);
	}

	public void printStoreSummary(ReportGenerator reportGenerator) {
	    String name = getStoreName();
	    double revenue = getTotalRevenue();
	    int orders = getTotalOrders();
	    double avg = getTotalRevenue() / getTotalOrders();
	    double projected = getTotalRevenue() * 1.2;
	    double revenuePerOrder = getTotalRevenue() / getTotalOrders();
	    double storeGoal = getTotalRevenue() + 5000;
	    double storeProgress = getTotalRevenue() / 10000 * 100;
	    System.out.println("Report: " + reportGenerator.reportTitle);
	    System.out.println("By: " + reportGenerator.generatedBy);
	    System.out.println("Store: " + name);
	    System.out.println("Revenue: $" + revenue);
	    System.out.println("Orders: " + orders);
	    System.out.println("Avg: $" + avg);
	    System.out.println("Projected: $" + projected);
	    System.out.println("Per Order: $" + revenuePerOrder);
	    System.out.println("Goal: $" + storeGoal);
	    System.out.println("Progress: " + storeProgress + "%");
	}
}
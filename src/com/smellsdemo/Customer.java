package com.smellsdemo;


public class Customer {
	private String[] customerNames = new String[100];
	private String[] customerEmails = new String[100];
	private double[] customerBalances = new double[100];
	private int customerCount = 0;

	public String[] getCustomerNames() {
		return customerNames;
	}

	public String[] getCustomerEmails() {
		return customerEmails;
	}

	public double[] getCustomerBalances() {
		return customerBalances;
	}

	public int getCustomerCount() {
		return customerCount;
	}

	public void addCustomer(String name, String email, double balance) {
		customerNames[customerCount] = name;
		customerEmails[customerCount] = email;
		customerBalances[customerCount] = balance;
		customerCount++;
	}

	public void processPayment(int customerIndex, double amount, OnlineStore onlineStore) {
		if (customerBalances[customerIndex] >= amount) {
			customerBalances[customerIndex] -= amount;
			onlineStore.setTotalRevenue(onlineStore.getTotalRevenue() + amount);
			onlineStore.setTotalOrders(onlineStore.getTotalOrders() + 1);
			System.out.println("Payment of $" + amount + " processed for " + customerNames[customerIndex]);
		} else {
			System.out.println("Insufficient balance for " + customerNames[customerIndex]);
		}
	}
}
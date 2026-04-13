package com.smellsdemo;

public class OrderProcessor {
    private OnlineStore store;
    private String processorId;

    public OrderProcessor(OnlineStore store, String processorId) {
        this.store = store;
        this.processorId = processorId;
    }

    // LONG METHOD - does way too many things in one method
    public void processFullOrder(String customerName, String productName,
                                  double productPrice, int quantity,
                                  double customerBalance, String paymentMethod,
                                  String shippingAddress, String promoCode) {

        System.out.println("=== Starting Order Process ===");
        System.out.println("Customer: " + customerName);
        System.out.println("Product: " + productName);
        System.out.println("Quantity: " + quantity);

        double discount = discount(productPrice, quantity, promoCode);
		// Calculate subtotal
        double subtotal = productPrice * quantity;
        System.out.println("Subtotal: $" + subtotal);

        if (promoCode.equals("SAVE10")) {
        } else if (promoCode.equals("SAVE20")) {
        } else if (promoCode.equals("HALFOFF")) {
        } else {
            System.out.println("No valid promo code applied.");
        }
        System.out.println("Discount: $" + discount);

        // Calculate tax
        double tax = (subtotal - discount) * 0.08;
        System.out.println("Tax: $" + tax);

        double shipping = shipping(quantity, shippingAddress);
		System.out.println("Shipping: $" + shipping);

        // Calculate total
        double total = subtotal - discount + tax + shipping;
        System.out.println("Total: $" + total);

        // Validate payment
        if (paymentMethod.equals("CREDIT")) {
            System.out.println("Processing credit card payment...");
        } else if (paymentMethod.equals("DEBIT")) {
            System.out.println("Processing debit card payment...");
        } else if (paymentMethod.equals("PAYPAL")) {
            System.out.println("Processing PayPal payment...");
        } else {
            System.out.println("Unknown payment method.");
            return;
        }

        // Check balance
        if (customerBalance < total) {
            System.out.println("Insufficient funds. Order cancelled.");
            return;
        }

        customerBalance -= total;
        System.out.println("Payment successful! Remaining balance: $" + customerBalance);

        // Confirm order
        System.out.println("=== Order Confirmed ===");
        System.out.println("Shipping to: " + shippingAddress);
        System.out.println("Thank you, " + customerName + "!");
    }

	private double discount(double productPrice, int quantity, String promoCode) {
		double subtotal = productPrice * quantity;
		double discount = 0;
		if (promoCode.equals("SAVE10")) {
			discount = subtotal * 0.10;
		} else if (promoCode.equals("SAVE20")) {
			discount = subtotal * 0.20;
		} else if (promoCode.equals("HALFOFF")) {
			discount = subtotal * 0.50;
		} else {
		}
		return discount;
	}

	private double shipping(int quantity, String shippingAddress) {
		double shipping = 0;
		if (shippingAddress.startsWith("US")) {
			shipping = quantity > 5 ? 0 : 9.99;
		} else if (shippingAddress.startsWith("CA")) {
			shipping = quantity > 5 ? 5.00 : 14.99;
		} else {
			shipping = 29.99;
		}
		return shipping;
	}
}
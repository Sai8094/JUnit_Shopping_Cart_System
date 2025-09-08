package com.shopping;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {

	List<Item> items = new ArrayList<>();

	public void addItem(Item item) {
		items.add(item);
	}

	public void removeItem(Item item) {
		items.remove(item);
	}

	public List<Item> getItems() {
		return items;
	}

	public double calculateTotalPrice() {
		double totalPrice = 0.0;
		for (Item item : items) {
			totalPrice += item.getPrice();
		}
		return totalPrice;
	}

	public int getSize() {
		return items.size();
	}
}

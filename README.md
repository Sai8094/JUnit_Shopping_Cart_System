# 🛒 Shopping Cart System (Java + JUnit + TDD)

A simple shopping cart system built in **Java** following **Test-Driven Development (TDD)** principles.  
Users can add, remove, and view items in the cart, and calculate the total price.

---

## 📌 Problem Statement
Develop a shopping cart system that allows:
- Adding items to the cart.
- Removing items from the cart.
- Viewing items in the cart.
- Calculating the total price of all items.

---

## 🎯 Objective
- Implement `Item` and `ShoppingCart` classes in Java.
- Use **JUnit tests** to validate functionality.
- Follow **TDD**: Write failing tests → Implement code → Refactor.

---

## 📂 Requirements

### Item Class
- Each item has:
  - **ID** (must be positive).
  - **Name** (non-null, non-empty).
  - **Price** (must be non-negative).
- Methods:
  - Get item details (`getId()`, `getName()`, `getPrice()`).
  - Optional: setters for updating name/price.

### ShoppingCart Class
- Add items to the cart.
- Remove items from the cart.
- View all items in the cart.
- Calculate and display total price.

### Constraints
- Implement in **Java**.
- Use **JUnit** for testing.
- Apply **TDD methodology**.

---

## ✅ Test Cases

### Item Class Tests

#### Positive Cases
1. Create item with valid details  
   - Input: `id=1, name="Laptop", price=55000.0`  
   - Expected: Item created successfully.
2. Get item details  
   - Input: Item with known values  
   - Expected: Correct ID, name, and price returned.
3. Update item name/price (if setters exist)  
   - Change name from `"Laptop"` to `"Gaming Laptop"`  
   - Expected: Updated name returned.

#### Negative Cases
1. Create item with **negative price**  
   - Input: `price=-5000`  
   - Expected: Throw exception / reject input.
2. Create item with **null/empty name**  
   - Input: `name=null or ""`  
   - Expected: Throw exception.
3. Create item with **invalid ID** (`0` or negative)  
   - Expected: Error or rejection.

---

### ShoppingCart Class Tests

#### Positive Cases
1. Add multiple different items  
   - Input: Add item1, item2, item3  
   - Expected: All items appear in cart.
2. Add duplicate item (same object)  
   - Expected:  
     - Either quantity increases, OR  
     - Duplicate allowed (depending on design).
3. Remove existing item  
   - Input: Add item1, remove item1  
   - Expected: Cart becomes empty.
4. Calculate total price with multiple items  
   - Input: `item1=100, item2=200, item3=50`  
   - Expected: Total = **350.0**
5. View items in cart (non-empty)  
   - Expected: List returned with correct details.

#### Negative Cases
1. Remove item not in cart  
   - Input: Remove `itemX` not present  
   - Expected: No change / error message.
2. Calculate total when cart is empty  
   - Expected: Total = **0.0**
3. Add **null item**  
   - Input: `null`  
   - Expected: Throw exception.
4. View items when cart is empty  
   - Expected: Empty list returned.
5. Add item with invalid price (negative)  
   - Expected: Cart rejects item.
6. Concurrent modification (if multithreaded)  
   - Add in one thread, remove in another  
   - Expected: Cart remains consistent.

#### Edge Cases
1. Large number of items (e.g., **10,000 items**)  
   - Expected: Cart handles without performance issues.
2. Very high price values (`Double.MAX_VALUE`)  
   - Expected: No overflow errors.
3. Remove from empty cart  
   - Expected: No error, cart remains empty.

---

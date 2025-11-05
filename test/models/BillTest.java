package models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BillTest {

	@Test
	void testCalculateTotalBill() {
		Bill bill = new Bill();
		bill.addProduct(new Product("Producto1", 10));
		bill.addProduct(new Product("Producto2", 20));
		assertEquals(30, bill.calculateTotal());
	}

	@Test
	void testEmptyBillTotal() {
		Bill bill = new Bill();
		assertEquals(0, bill.calculateTotal());
	}
}
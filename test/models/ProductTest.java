package models;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductTest {

	@Test
	void testCreationValidProduct() {
		Product p = new Product("Teclado", 20);
		assertEquals("Teclado", p.getName());
		assertEquals(20, p.getPrice());
	}

	@Test
	void testNegativePriceProductWithException() {
		assertThrows(IllegalArgumentException.class, () -> new Product("Error", -10));
	}

}
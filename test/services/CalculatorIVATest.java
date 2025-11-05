package services;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorIVATest {

	@Test
	void testAplicarIVA() {
		double result = IVACalculator.aplicateIVA(100, 21);
		assertEquals(121, result);
	}

	@Test
	void testAplicateNegativeIVA() {
		assertThrows(IllegalArgumentException.class, () -> IVACalculator.aplicateIVA(10, -21));
	}
}

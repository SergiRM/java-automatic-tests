package services;

public class IVACalculator {

	public static double aplicateIVA(double mount, double percentageIVA) {
		if (mount < 0 || percentageIVA < 0)
			throw new IllegalArgumentException("Valores no válidos");
		return mount + (mount * percentageIVA / 100);
	}

}

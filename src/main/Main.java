package main;

import models.Product;
import models.Bill;
import services.IVACalculator;

public class Main {
	public static void main(String[] args) {

		// 1. Crear una nueva factura (vacía inicialmente)
		Bill bill = new Bill();

		// 2. Agregar productos (simulamos la entrada del usuario)
		bill.addProduct(new Product("Teclado", 25.99));
		bill.addProduct(new Product("Ratón", 15.50));
		bill.addProduct(new Product("Monitor", 120.00));

		// 3. Calcular el total sin IVA (sumando precios)
		double totalWithoutIVA = bill.calculateTotal();

		// 4. Aplicar el IVA usando la clase de servicio
		double totalWithIVA = IVACalculator.aplicateIVA(totalWithoutIVA, 21);

		// 5. Mostrar resultados por consola
		System.out.println("--------------------------------------------------");
		System.out.println("FACTURA SIMPLIFICADA");
		System.out.println("--------------------------------------------------");
		bill.getProducts()
				.forEach(p -> System.out.println("Producto: " + p.getName() + "  |  Precio: " + p.getPrice() + " €"));
		System.out.println("--------------------------------------------------");
		System.out.println("Total sin IVA: " + totalWithoutIVA + " €");
		System.out.println("Total con IVA (21%): " + totalWithIVA + " €");
		System.out.println("--------------------------------------------------");
	}
}
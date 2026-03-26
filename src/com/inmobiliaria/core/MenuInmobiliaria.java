package AZZURE;

import java.util.Scanner;

public class MenuInmobiliaria {
	public void menuA() {
		Scanner teclado = new Scanner (System.in);
		
		String num = null;
		
		do {
			System.out.println("Dime un numero: ");
			System.out.println("[1] Mostrar Provincias");
			System.out.println("[2] Mostrar Precios meidios de provincia en todo el año.");
			System.out.println("[3] Mostrar media de cada trimistre entre provincias.");
			System.out.println("[4] Provincia con precio mas alto");
			System.out.println("[5] Salir");
			System.out.print("Escoge: ");
			num = teclado.next();
			
			switch (num) {
			
			case "1":
				MetodosInmobiliaria.mostrarProvincias();
				break;
			case "2":
				MetodosInmobiliaria.mediasProvincias();
				break;
			case "3":
				MetodosInmobiliaria.mediaTrimistreProvincias();
				break;
			case "4":
				MetodosInmobiliaria.precioMasAltoProvincia();
				break;
			case "5":
				break;
			default:
				System.err.println("ERROR: Escoge numero del menu.");
				break;
			}
		} while (!num.equals("5"));
		System.out.println("SALIO DEL MENU.");

	}
}

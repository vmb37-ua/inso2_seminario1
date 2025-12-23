package es.usal.gii.inso2.main;

import java.util.Scanner;

import es.usal.gii.inso2.BarraDeProgreso1;
import es.usal.gii.inso2.BarraDeProgreso2;
import es.usal.gii.inso2.Cliente;

public class App {
	public static void main(String[] args) {
		Cliente c = new Cliente();
		
		int opcion = 0;
		do {
			System.out.println("1 - BP 1");
			System.out.println("2 - BP 2");
			System.out.println("3 - Salir");
			
			Scanner scan = new Scanner(System.in);
			opcion = scan.nextInt();
			if (opcion == 1) {
				c.setBarra(new BarraDeProgreso1());
				c.llamarServicio(10);
			}
			else if (opcion == 2) {
				c.setBarra(new BarraDeProgreso2());
				c.llamarServicio(10);
			}
		}while(opcion != 3);		
	}
}

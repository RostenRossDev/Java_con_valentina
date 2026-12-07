package claseValentina;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingrese una letra cualquiera. Para salir aprete 0");
		
		String tecla = sc.nextLine();
		
		while (!tecla.equals("0")) {   //  ==   !=   -> primitivos		
			System.out.println("Usted apreto: " + tecla); //imprime latecla
			
			
			System.out.println("Ingrese una letra cualquiera. Para salir aprete 0");	
			tecla = sc.nextLine(); //Volvemos a leer la nueva tacla
		}
		
		System.out.println("Cerrando programa.");
	}
}

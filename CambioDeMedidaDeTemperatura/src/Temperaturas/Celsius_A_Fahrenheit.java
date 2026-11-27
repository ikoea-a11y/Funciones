package Temperaturas;

import java.util.Scanner;

public class Celsius_A_Fahrenheit {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int opcion;
		
		do{
			System.out.println("========================");
			System.out.println("----------Menu----------");
			System.out.println("========================");
			System.out.println("1. De Celsius a Fahrenheit");
			System.out.println("2. De Fahrenheit a Celsius");
			System.out.println("0. Salir");
			System.out.println("Ingresar numero");
			
			opcion = sc.nextInt();
			
			
			
		} while(opcion != 0);

	}

}

package Calculadora;

import java.util.Scanner;

public class Operaciones {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int opcion;
		
		do {
			
			System.out.println("===================");
			System.out.println("----Calculadora----");
			System.out.println("===================");
			System.out.println("1. Suma");
			System.out.println("2. Resta");
			System.out.println("3. Multiplicacion");
			System.out.println("4. Division");
			System.out.println("0. Salir");
			System.out.println("Nota: Presiona el numero de la operacion");
			
			opcion = sc.nextInt();
			
			switch (opcion) {
		case 1:
			opcionSuma(sc);
			break;
		case 2:
			opcionResta(sc);
			break;
		case 3:
			opcionMultiplicacion(sc);
			break;
		case 4:
			opcionDivision(sc);
			break;
		case 0:
			opcionSalir();
			break;
		default:
			System.out.println("Opcion no valida");
			
			}
			
		} while (opcion != 0);
		
		
		
	}
	
	private static void opcionSuma(Scanner sc) {

		System.out.println("Introduce un numero");
		int num1 = sc.nextInt();
		
		System.out.println("Introduce otro numero");
		int num2 = sc.nextInt();
		
		System.out.println("Resultado: " + (num1 + num2));
		
	}
	
	private static void opcionResta(Scanner sc) {
		
		System.out.println("Introduce un numero");
		int num1 = sc.nextInt();
		
		System.out.println("Introduce otro numero");
		int num2 = sc.nextInt();
		
		System.out.println("Resultado: " + (num1 - num2));
		
	}
	
	private static void opcionMultiplicacion(Scanner sc) {
		
		System.out.println("Introduce un numero");
		int num1 = sc.nextInt();
		
		System.out.println("Introduce otro numero");
		int num2 = sc.nextInt();
		
		System.out.println("Resultado: " + (num1 * num2));
		
	}
	
	private static void opcionDivision(Scanner sc) {
		
		System.out.println("Introduce un numero");
		int num1 = sc.nextInt();
		
		System.out.println("Introduce otro numero");
		int num2 = sc.nextInt();
		
		if(num2 == 0) {
			System.out.println("No es podible divir un numero para 0");
		}else {
			System.out.println("Resultado: " + (num1 / num2));
		}	
	}
	
	private static void opcionSalir() {
		
		System.out.println("Gracias por usar nuestra calculadora");
		System.out.println("Que tenga un buen dia");
	}
		
	
	
	
	
	

}

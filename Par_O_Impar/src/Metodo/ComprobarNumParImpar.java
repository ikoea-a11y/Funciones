package Metodo;

import java.util.Scanner;

public class ComprobarNumParImpar {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("verificador de numeros pares o impares");
		System.out.println("Ingresa un numero");
		int num = sc.nextInt();
		
		numPar(num);
		
		numImpar(num);
		
		sc.close();
		
	}
	
	private static void numPar(int num) {
		if (num % 2 == 0) {
			System.out.println("Es par");
		} 
	}
	
	private static void numImpar(int num) {
		if (num % 2 != 0) {
			System.out.println("Es impar");
		} 
	}

}

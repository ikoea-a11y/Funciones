package CalcularArea;

import java.util.Scanner;

public class AreaDeCirculo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Ingresa el Radio de tu circulo");
		double radio = sc.nextDouble();
		
		AreaCirculo(radio);
		
		sc.close();
	}
	
	private static void AreaCirculo(double radio) {
		
		double area = Math.PI * radio * radio; 
		
		System.out.println("Area: "+ area);
		
	}

}

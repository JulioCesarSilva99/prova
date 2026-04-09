package prova;

import java.util.Scanner;

public class ex01 {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Digite os comprimentos de um trângulo: ");
		double comprimento1 = input.nextDouble();
		double comprimento2 = input.nextDouble();
		double comprimento3 = input.nextDouble();
		
		if(comprimento1 == comprimento2 && comprimento1 == comprimento3 && comprimento3 == comprimento2) {
			System.out.println("O triângulo é equilatero.");
		}else if (comprimento1 != comprimento2 && comprimento1 == comprimento3 && comprimento3 != comprimento2 || comprimento1 != comprimento2 && comprimento1 != comprimento3 && comprimento3 == comprimento2 || comprimento1 == comprimento2 && comprimento1 != comprimento3 && comprimento3 != comprimento2) {
			System.out.println("O triângulo é isósceles.");
		}else if (comprimento1 != comprimento2 && comprimento1 != comprimento3 && comprimento3 != comprimento2) {
			System.out.println("O trângulo é escaleno.");
		}
	}

}

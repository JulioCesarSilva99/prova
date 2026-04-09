package prova;

import java.util.Scanner;

public class ex03 {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		int vetor[] = {3, 4, 45, 50, 20, 7};
		
		for (int i = 0; i < vetor.length; i++) {
			System.out.print(vetor[i] + " ");
			
			System.out.println();
		}
		
		System.out.println("Escolha dois indices(de 0 a 5): ");
		int indice1 = input.nextInt();
		int indice2 = input.nextInt();
		
		for(int i = indice1; i <= indice2; i++) {
			System.out.print(vetor[i] +" ");
			
			
		}
		System.out.println("");
		
		
		
		
		
	}

}

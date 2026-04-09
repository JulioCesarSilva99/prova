package prova;

import java.util.Scanner;

public class ex02 {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Insira seu nome:");
		String nome = input.next();
		
		System.out.println("Insira o total de vendas no mês(em R$): ");
		double vendas = input.nextDouble();
		
		System.out.println("Nome: " + nome);
		System.out.println("Total de vendas: R$" + vendas );
		
		double comissao = 1.7 * vendas;
		
		System.out.println("Salário: R$" + comissao);
		
		System.out.println("Deseja digitar os dados de mais um vendedor? (s/n)");
		char continuar = input.next().charAt(0);
		
		while(continuar == 's') {
			
			System.out.println("Insira seu nome:");
			nome = input.next();
			
			System.out.println("Insira o total de vendas no mês(em R$): ");
			 vendas = input.nextDouble();
			 
			 System.out.println("Nome: " + nome);
				System.out.println("Total de vendas: R$" + vendas );
				
				 comissao = 1.7 * vendas;
				
				System.out.println("Salário: R$" + comissao);
			
			System.out.println("Deseja digitar os dados de mais um vendedor? (s/n)");
			 continuar = input.next().charAt(0);
			
			
		}
	}

}

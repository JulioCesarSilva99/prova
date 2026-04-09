package prova;

import java.text.DecimalFormat;
import java.util.Scanner;

public class ex04 {
	
	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		DecimalFormat df = new DecimalFormat("00.00");
		
		double somaDomingo = 0;
		double somaSegunda = 0;
		double somaTerca = 0;
		double somaQuarta = 0;
		double somaQuinta = 0;
		double somaSexta = 0;
		double somaSabado = 0;
		
		
		double matriz[][] = {
				    {21.7, 21.5, 21.3, 21.2, 21.4, 21.9, 22.5, 23.0, 23.6, 24.1, 24.5, 24.8, 25.0, 24.9, 24.7, 24.5, 24.2, 24.0, 23.7, 23.4, 23.0, 22.7, 22.4, 22.1},
					{21.8, 21.6, 21.5, 21.7, 22.1, 22.8, 23.5, 24.3, 25.0, 26.0, 27.0, 28.0, 29.0, 29.5, 29.2, 28.8, 28.0, 27.0, 26.0, 25.2, 24.5, 24.0, 23.5, 22.8},
					{20.7, 20.5, 20.3, 20.2, 20.5, 21.0, 21.8, 22.5, 23.2, 24.0, 24.8, 25.5, 26.0, 26.5, 27.0, 27.5, 28.0, 28.2, 28.0, 27.8, 27.5, 27.0, 26.5, 26.0},
					{20.2, 20.0, 19.8, 19.7, 20.0, 20.5, 21.2, 22.0, 22.8, 23.5, 24.2, 25.0, 25.8, 26.5, 27.0, 27.5, 27.8, 28.0, 27.8, 27.5, 27.0, 26.5, 26.0, 25.5},
					{19.8, 19.6, 19.5, 19.4, 19.7, 20.2, 20.8, 21.5, 22.2, 23.0, 23.8, 24.5, 25.2, 26.0, 26.5, 27.0, 27.3, 27.5, 27.2, 26.8, 26.3, 25.8, 25.2, 24.5},
					{19.5, 19.3, 19.2, 19.4, 20.0, 21.0, 22.5, 24.0, 25.5, 27.0, 28.2, 29.0, 29.5, 29.8, 29.5, 29.0, 28.5, 28.0, 27.5, 27.0, 26.5, 26.0, 25.5, 25.0},
					{19.2, 19.0, 18.8, 18.7, 19.0, 19.5, 20.2, 21.0, 21.8, 22.5, 23.2, 24.0, 24.8, 25.5, 26.0, 26.5, 27.0, 27.2, 27.0, 26.7, 26.3, 25.8, 25.2, 24.5}
		};
		for (int i = 0; i < matriz.length; i++) {
			for (int j = 0; j < matriz.length; j++) {
				
				 somaDomingo = somaDomingo + matriz[0][j];
				 somaSegunda = somaSegunda + matriz[1][j];
				 somaTerca = somaTerca + matriz[2][j];
				 somaQuarta = somaQuarta + matriz[3][j];
				 somaQuinta = somaQuinta + matriz[4][j];
				 somaSexta = somaSexta + matriz[5][j];
				 somaSabado = somaSabado + matriz[6][j];
			}
		}
		
		double mediaDomingo = somaDomingo / 2;
		double mediaSegunda = somaSegunda / 24;
		double mediaTerca = somaTerca / 24;
		double mediaQuarta = somaQuarta / 24;
		double mediaQuinta = somaQuinta / 24;
		double mediaSexta = somaSexta/ 24;
		double mediaSabado = somaSabado / 24;
		
		System.out.println("Digite um dia da semana:");
		String dia = input.next();
		
		if(dia.equalsIgnoreCase("domingo")) {
			
			System.out.println("A media de temperatura no domingo " + df.format(mediaDomingo)+ "°C");
			
		} if (dia.equalsIgnoreCase("segunda")) {
			
			System.out.println("A media de temperatura na segunda " + df.format(mediaSegunda)+ "°C");
			
		} if (dia.equalsIgnoreCase("terça")) {
			
			System.out.println("A media de temperatura na terça " + df.format(mediaTerca)+ "°C");
			
		} if (dia.equalsIgnoreCase("quarta")) {
			
			System.out.println("A media de temperatura na quarta " + df.format(mediaQuarta)+ "°C");
			
		}if (dia.equalsIgnoreCase("quinta")) {
			
			System.out.println("A media de temperatura na quinta " + df.format(mediaQuinta)+ "°C");
			
		}if (dia.equalsIgnoreCase("sexta")) {
			
			System.out.println("A media de temperatura na sexta " + df.format(mediaSexta)+ "°C");
			
		}if (dia.equalsIgnoreCase("sabado")) {
			
			System.out.println("A media de temperatura no sabado " + df.format(mediaSabado) + "°C");
		}	
	}

}

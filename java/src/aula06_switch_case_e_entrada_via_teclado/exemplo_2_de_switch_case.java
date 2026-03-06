package aula06_switch_case_e_entrada_via_teclado;

import java.util.Scanner;

public class exemplo_2_de_switch_case {

	public static void main(String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		
		System.out.println("digite o fianl da sua placa");
		byte placa = input.nextByte();
		
		//exemplo com if else
		System.out.println("\n ---- if else ------\n");
		if (placa == 1 || placa == 2) {
			System.out.println("o rodízio é segunda feira");	
		}
		else if (placa == 3 || placa == 3) {
			System.out.println("o rodízio é terça feira");
		}
		else if (placa == 5 || placa == 6) {
			System.out.println("o rodízio é quarta feira");
		}
		else if (placa == 7 || placa == 8) {
			System.out.println("o rodízio é quinta feira");
		}
		else if (placa == 9 || placa == 0) {
			System.out.println("o rodízio é sexta feira");
		}
		else {
			System.out.println("final de placa invalido");
		}
		
		//exemplo com switch
		
		System.out.println("\n --- switch case ---\n");
		
		switch(placa){
			case 1 :
			case 2 :
				System.out.println("o rodízio é segunda feira");
				break;
			case 3:
			case 4:
				System.out.println("o rodízio é terça feira");
				break;
			case 5:
			case 6:
				System.out.println("o rodízio é quarta feira");
				break;
			case 7:
			case 8:
				System.out.println("o rodízio é quinta feira");
				break;
			case 9:
			case 0:
				System.out.println("o rodízio é sexta feira");
				break;
			default:
				System.out.println("final de placa invalido");
			
		
		}
		
		
		input.close();
	}
	
}

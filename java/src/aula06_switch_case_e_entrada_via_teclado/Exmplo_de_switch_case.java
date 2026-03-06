package aula06_switch_case_e_entrada_via_teclado;

import java.util.Scanner;

/** Estrutura switch-case
 * 
 * Estrutura mais elegante (se comparado com o if else)
 * Testa igualdade - Interios, Strings, Boolean e char 
 * -Não se aplica para float/double
 * -break
 * -default <opcional>
 * 
 * Sintaxe:
 * switch(var_teste){
 * 		case1:
 * 			bloco de código 1;    (caso não tenha o break o computador juntara os cases)
 * 			break;
 * 		case2:
 * 			bloco de código 2;
 * 			break;
 * 		case3:
 * 			bloco de código 3;
 * 			break;
 * 		...
 * 		default:
 * 			bloco de código do deafault
 * }
 * 
 * if(var_teste == 1 || var_teste == 2 || var_teste == 3){
 * 		...
 * }
 * 
 * if(var_teste.equals("FIAP") || var_teste.equals("fiap") ||var_teste...)  (teste de String) (!var_teste.equals("FIAP") vê se é falso)
 * (equals valida String)
 * (== não funciona para String)
 * 
 * switch(var_teste0{
 * 		case "FIAP":
 * 		case "fiap":
 * 			...
 * 		default:
 * 		...
 * }
 */

public class Exmplo_de_switch_case {

	public static void main(String[] args) {
		System.out.println("\n >>primeiro exemplo de switch case \n");
		
		//criar um objeto da classe Scanner
		Scanner input = new Scanner(System.in);    //para fazer mais facil é so escrever : Scan +ctrl + espaço e escolher a Scanner java.util 
		
		System.out.println("digite o dia da semana (1-7)");		
		
		int dia = input.nextInt();
		
		switch(dia) {
			case 1:
				System.out.println("é domingo");
				break;			
			case 2:
				System.out.println("é segunda");
				break;
			case 3:
				System.out.println("é terça");
				break;			
			case 4:
				System.out.println("é querta");
				break;			
			case 5:
				System.out.println("é quinta");
				break;
			case 6:
				System.out.println("é sexta");
				break;		
			case 7:
				System.out.println("é sabado");
				break;	
			default:
				System.out.println("não tem na semana...");
		}
		
		System.out.println("\n --fora do switch-case--");
		
	}
	

	
	
	
	
	
	
	
	
	
	
	
	
	
}

package aula08_while;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		boolean flag = true;
		Scanner input = new Scanner(System.in);
		Contador c1 = new Contador();
		
		while(flag) {
			System.out.println("1 para zerar");
			System.out.println("2 para somar");
			System.out.println("3 para subtrair");
			System.out.println("4 para valor atual");
			System.out.println("5 para sair");
			
			System.out.println("escolha um: ");
			int entrada = input.nextInt();
			switch(entrada) {
			case 1:
				c1.zerar();
				break;
			case 2:
				c1.adcao();
				break;
			case 3 :
				c1.sub();
				break;
			case 4:
				c1.stats();
				break;
			case 5:
				flag = false;
				break;
			default:
				System.out.println("n é uma opçao");
			}
			
			
			
		}
		
		
		
	}

}

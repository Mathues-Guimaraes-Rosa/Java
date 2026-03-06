package aula18_tratamentoDeExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exemplo5 {
	
	public float calcula(int a,int b) {
		return a/b;
	}
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Exemplo5 e = new Exemplo5();
		
		boolean flag = true;
		
		do {
			try {
				System.out.println("primeiro");
				int a = input.nextInt();
				System.out.println("segundo");
				int b = input.nextInt();
				System.out.println(e.calcula(a, b));
			} 
			catch (ArithmeticException e2) {
				System.err.println("Divisão por 0 \n" + e2.getMessage());
			}
			catch (InputMismatchException e2) {
				System.err.println("Somente numeros \n" + e2.getMessage());
				input.next();
			}
			catch (NullPointerException e2) {
				System.err.println("Objeto nulo");
			}
			finally {
				System.out.println("Isso é tudo pppppessoal!");
				System.out.println("Continue? true or false");
				flag = input.nextBoolean();
			}
		}
		while(flag);
		
		
		
	}
}

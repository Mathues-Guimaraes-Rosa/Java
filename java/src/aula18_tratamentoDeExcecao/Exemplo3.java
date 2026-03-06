package aula18_tratamentoDeExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exemplo3 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		try {
			System.out.println("Numero: ");
			int n = input.nextInt();
			
			System.out.println(n);
		}
		catch (InputMismatchException e) {
			System.out.println("Valor invalido digite apenas numeros");
		}
		
	}
}

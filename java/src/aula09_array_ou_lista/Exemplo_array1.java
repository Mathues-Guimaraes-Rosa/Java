package aula09_array_ou_lista;

import java.util.Scanner;

public class Exemplo_array1 {

	
	public int Tamanho() {
		System.out.println("--- tamanho array ---");
		System.out.println("===================");
		Scanner input = new Scanner(System.in);
		System.out.println("qual o tamanho da lista:");
		int tamanho = input.nextInt();
		return tamanho;
	}
	public int[] criarArray(int tamanho){
		System.out.println("--- criar array ---");
		System.out.println("===================");
		Scanner input = new Scanner(System.in);
		int [] numero = new int[tamanho];
		for(int i= 0; i < tamanho; i++) {
			System.out.println("array[" + i +"]");
			numero[i] = input.nextInt();
		}
		return numero;			
	}
	
	public void stats(int[] numero) {
		System.out.println("--- print ---");
		System.out.println("=============");
		for(int i=0; i < numero.length; i++) {
			System.out.println("numero[" + i + "]: " + numero[i]);
		}
	}
}

package aula10_array_de_objeto;

import java.util.Scanner;

public class Controle {

	private Contato[] contatos;
	private Scanner input;
	
	public Controle(int tamanho) {
		System.out.println("criando lista com " + tamanho + " elementos");
		System.out.println("=========================================");
		contatos = new Contato[tamanho];
	}
	public Contato criarContato() {
		System.out.println("criando um contato");
		System.out.println("===================");
		
		input = new Scanner(System.in);
		
		System.out.println("digite o nome: ");
		String nome = input.next();
		System.out.println("digite o telefone: ");
		String telefone = input.next();
		
		Contato contato = new Contato(nome, telefone);
		
		return contato;
	}
	public void addContato() {
		System.out.println("add contato");
		System.out.println("===========");
		for (int i=0; i<contatos.length; i++) {
			contatos[i] = criarContato();
		}
	}
	public void statsContato() {
		System.out.println("listando os contatos");
		System.out.println("====================");
		
		for(int i=0; i<contatos.length; i++) {
			System.out.println(contatos[i].toString());
		}
	}
}

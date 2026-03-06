package aula17_CRUD;

import java.util.ArrayList;
import java.util.List;

public class Agenda {

	private List<Contato> contatos;
	
	public Agenda() {
		 contatos = new ArrayList<Contato>();
		 System.out.println("Lista de contatos criada");
	}
	
	public void inserir(Contato contato) {
		contatos.add(contato);
		System.out.println("Contato "+ contato.getNome() +" adicionado!");
	}
	
	public void listar() {
		for (Contato c : contatos) {
			System.out.println(c.toString());
			System.out.println("\n==================================");
			//ou
			System.out.println("Nome: " + c.getNome() +"\nTelefone: " + c.getTelefone() + "\nEmail: " + c.getEmail() + "\n");
			System.out.println("==================================");
		}
	}
	
	public void remover(int id){
		if(id >= 0 && id < contatos.size()) {
			contatos.remove(id);
			System.out.println("contato removido com sucesso!");
		}
		else {
			System.out.println("Não foi possivel remover o contato.");
		}
	}
	
	public void atualizar(int id, Contato contato) {
		if(id >= 0 && id < contatos.size() || contato != null) {
			contatos.set(id, contato);
			System.out.printf("Contato %s foi atualizado com sucesso!\n",contato.getNome());
		}
		else {
			System.out.println("Contato não encontrado.");
		}
		
		
	}
}
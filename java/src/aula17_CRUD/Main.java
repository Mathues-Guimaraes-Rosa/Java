package aula17_CRUD;

public class Main {
	
	public static void main(String[] args) {
		Agenda a1 = new Agenda();
		
		Contato maria = new Contato("Maria","maria123@gmail.com","11 97432-0964");
		Contato roger = new Contato("Roger");
		Contato gabriel = new Contato("Gabriel","gabrielNinja@gamil.com","11 98532-7645");
		Contato pedro = new Contato("Pedro");
		Contato marcos = new Contato("Marcos","marcosSilva@gmail.com","11 98452-8476");
		
		roger.setEmail("rogerFIAP@gmail.com");
		roger.setTelefone("11 95476-5687");
		
		a1.inserir(gabriel);
		a1.inserir(roger);
		a1.inserir(maria);
		a1.inserir(pedro);
		
		System.out.println("\n>>> Primeira listagem ...\n");
		a1.listar();
		
		a1.remover(2);
		
		a1.atualizar(2, marcos);
		
		System.out.println("\n>>> Segunda Listagem ...\n");
		a1.listar();
	}

}

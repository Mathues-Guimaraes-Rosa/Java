package aula16_ArrayList;

import java.util.ArrayList;

public class Main {
	
	public static void main(String[] args) {
	
		//criar um ArrayList
		
		ArrayList<PIlha> lista = new ArrayList<PIlha>();	
		
		System.out.println("\n=============================================================== \n");
		//metodo size() == len()
		System.out.println("Tamanho antigo: " + lista.size());
		
		System.out.println("\n=============================================================== \n");
		
		// add (generico) == append
		lista.add(new PIlha("duracell","nova" ,1.1));
		lista.add(new PIlha("generica","nova" ,1.0));
		lista.add(new PIlha("generica", "velha", 0.2));
		//add (com posição especifica)
		lista.add(1 , new PIlha("duracell", "velha",0.1));
		
		System.out.println("Tamanho novo: " + lista.size());
		
		//fazer isso ira dar em onde a lista esta alocada na memoria
		System.out.println("\n=============================================================== \n");
		System.out.println(lista);
		
		System.out.println("\n=============================================================== \n");
		
		//acesso a um elemento da lista
		System.out.println(lista.get(0).toString());
		
		//remover da lista
		lista.remove(3);
		
		System.out.println("\n=============================================================== \n");
		for (PIlha p : lista) {
			System.out.println(p.toString());
			
			
		}
		//Obter a posiçao especifica de um elemento (nesse exemplo não é possivel usar o indexOff)
		System.out.println(lista.indexOf(null));
	}	
}

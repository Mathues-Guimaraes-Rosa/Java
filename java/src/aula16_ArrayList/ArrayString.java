package aula16_ArrayList;

import java.util.ArrayList;

public class ArrayString {
	
	public static void main(String[] args) {
		
		ArrayList<String> carros = new ArrayList<String>();
		
		//adicionando elementos (add())
		
		carros.add("BMW");
		carros.add("Ferrari");
		carros.add("Audi");
		carros.add("Celta");
		carros.add("Corsa");
		carros.add("Uno");
		
		
		System.out.println(carros);
		
		//acessar um elemento especifico
		System.err.println("Carro: " + carros.get(1));
		
		//alterando o conteudo de uma posiçao especifica
		carros.set(1, "Corcel");
		System.out.println(carros);
		
		//carros.set(10, "Jeep");
		
		//pegando tamanho da lista
		System.out.println(carros.size());
		
		//removendo um elemento da lista
		carros.remove(0);
		System.out.println(carros);
		
		System.out.println(carros.size());
		
		//apagar toda a lista
		//carros.clear();
		//System.out.println(carros);
		
		//percorrer a lista com for tradicional
		
		for( int i =0; i < carros.size(); i++) {
			System.out.println(carros.get(i));
		}
		System.out.println("=========================\n");
		
		//percorrendo com foreach
		for (String s : carros) {
			System.out.println(s);
		}
		
		System.out.println(carros.indexOf("HB20"));
		
		if(carros.indexOf("HB20") == -1) {
			System.out.println("carro não encontrado");
		}
		
		ArrayList<Integer> numeros = new ArrayList<Integer>();
		
		numeros.add(1);
		numeros.add(2);
		numeros.add(3);
		numeros.add(4);
		numeros.add(5);
		numeros.add(6);
		
		
	}

}

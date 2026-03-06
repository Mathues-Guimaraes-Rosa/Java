package aula02_criando_classe_objeto_e_atributo;

/**
 * Comceitos abordados na aula de hoje
 * - Classe - modelo (especificação) para criar objetos    (classe é composta por atributos[características] e métodos[comportamentos, ações ... funções]  
 * - Objeto - instancia de uma classe
 * - Encapsulamento - modificadores de acesso (public, private), utilizados para proteger os dados
 * -Método Construtor - método espicial para inicializar objetos
 *
 *
 */
public class Pessoa {
//atributos
	String nome; //cadeia de caracteres
	byte idade;
	
	
	
	//método de teste (main)
	
	public static void main(String[] args) {
		System.out.println(" -- Minha classe pessoa --"); 
		
		//crinado um objeto da classe pessoa
		//<Classe> <objeto> = new <Classe>
		Pessoa marcos = new Pessoa(); //criando um objeto
		marcos.nome = "Marcos";
		marcos.idade = 21;
		
		System.out.println("idade: " + marcos.idade);  System.out.println("Nome: " + marcos.nome);
		
		System.out.println("---------------");
		
		Pessoa alisson = new Pessoa();
		//atribuir valores para os atributos
		
		alisson.nome = "Alisson";
		alisson.idade = 18;
		System.out.println("nome:" + alisson.nome);
		System.out.println("idade:" + alisson.idade);
		
		System.out.println("---------------");
		
		Pessoa sergio = new Pessoa();
		sergio.nome = "Sergio";
		sergio.idade = 18;
		System.out.println("nome:" + sergio.nome);
		System.out.println("idade:" + sergio.idade);
	}
	
	
	
	
	
}

package aula09_array_ou_lista;

public class Main {

	public static void main(String[] args) {
		Exemplo_array1 c1 = new Exemplo_array1();
		int tamanho = c1.Tamanho();
		int [] numero = c1.criarArray(tamanho);
		c1.stats(numero);
		
	}
}

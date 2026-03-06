package aula14_revisao;

public class Main {

	public static void main(String[] args) {
		
		Carro c1 = new Carro("abcd-123", false);
		c1.Abastecer();
		
		c1.Andar(c1.getGasolina());
	}
	
	
}

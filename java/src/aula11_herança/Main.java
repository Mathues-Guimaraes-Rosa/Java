package aula11_herança;



public class Main {

	public static void main(String[] args) {
		System.out.println(" teste do carro");
		
		Carro c1 = new Carro("fiat", "234", 2022, 300, 4);
		
		//metodo herdado
		c1.acelerar();
		
		//metodo proprio
		c1.limparParaBrisa();
		
		
		System.out.println("\n teste avião");
		Aviao a1 = new Aviao("boing", "767", 2020, 1500, 3);
		
		//herdado
		a1.acelerar();
		
		//proprio
		a1.docolar();
		
		System.out.println("motores: " + a1.getnMotor());
	}
	
	
}

package aula05_if_else;

public class Main {
	
	public static void main(String[] args) {
	carro c1 = new carro();
	
	System.out.println(">>> estou tentando accelerar o carro");
	c1.acelerar(30);
	
	System.out.println("\n>>> ligando carro");
	c1.ligar();
	
	System.out.println(">>> acelerando");
	c1.acelerar(45);
	
	System.out.println(">>> verificando status do carro");
	c1.exibirDetalhes();
	
	System.out.println("tentando desligar o carro");
	c1.desligar();
	}
}
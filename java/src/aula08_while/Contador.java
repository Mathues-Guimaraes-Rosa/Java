package aula08_while;

public class Contador {
	private int numero;
	private boolean iniciar;
	
	public Contador() {
		this.numero = 0;
		this.iniciar = true;
	}
	public int getNumero() {
		return numero;
	}
	public void setNumero(int numero) {
		this.numero = numero;
	}

	public void inicio() {
		if(iniciar == true) {
			System.out.println("ele já esta iniciado");
		}
		else {
			System.out.println("iniciando contador");
			iniciar = true;
		}
	}
	public void adcao() {
		if(iniciar == true) {
			numero ++;	
		}
		else {
			System.out.println("o contador está desligado");
		}
	}
	public void sub() {
		if (iniciar == true) {
			numero--;
		}
		else {
			System.out.println("o contador está desligado");
		}
	}
	public void zerar() {
		if(iniciar == true) {
			numero = 0;
		}
		else {
			System.out.println("o contador está desligado");
		}
	}
	public void stats() {
		System.out.println("o contador esta em: " + numero);
	}
}

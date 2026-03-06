package aula15_ex2;

public class Pilha {
	
	private String marca;
	private double carga; //de 0.0 a 1.0
	
	public Pilha(String marca, double carga) {
		this.marca = marca;
		this.carga = carga;
	}
	
	public boolean temEnergia() {
		return carga >= 0.1 && carga < 1.1;
		
//				OU
		
//		if(this.carga >= 0.1) {
//			return true;
//		}
//		else {
//			return false
//		}
		
	}
	
	public String getMarca() {
		return this.marca;
	}

}

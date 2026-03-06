package aula16_ArrayList;

public class PIlha {
	private String marca;
	private String estado;
	private double carga;
	
	public PIlha(String marca,String estado ,double carga) {
		this.marca = marca;
		this.estado = estado;
		this.carga = carga;
	}
	
	public boolean temEnergia() {
		return carga > 0.1 && carga < 1.1;
	}
	
	public  String getMarca() {
		return this.marca;
	}

	@Override
	public String toString() {
		return "Pilha [marca=" + marca + ", estado=" + estado + ", carga=" + carga + "]";
	}
}
package aula14_revisao;

public class Veiculo {
	private String id;
	private boolean tanque = false;
	
	public Veiculo(String id, boolean tanque) {
		this.id = id;
		this.tanque = tanque;
	}

	public void Andar(boolean gasolina) {
		if(gasolina == true) {
			System.out.println("Andando");
		}
		else {
			System.out.println("Esta sem gasolina");
		}
	}
	
	public void Abastecer() {
		tanque = true;
		System.out.println("Abastecido");
	}

	public boolean getGasolina() {
		return tanque;
	}

	public void setGasolina(boolean tanque) {
		this.tanque = tanque;
	}
	
	
}

package sprint_2;

import java.util.Random;

public class Atendimento {
	private int id;
	int numero;
	private String beneficiario;
	
	public Atendimento(String beneficiario) {
		this.beneficiario = beneficiario;
	}
	
	public String getBeneficiario() {
		return beneficiario;
	}

	public void setBeneficiario(String beneficiario) {
		this.beneficiario = beneficiario;
	}
	
	public void setId() {
		Random gerador = new Random();
		int id;
		id = gerador.nextInt(100000000);
		this.id = id;
	}

	

	@Override
	public String toString() {
		return "Atendimento [id=" + id +", beneficiario=" + beneficiario + "]";
	}
	

}

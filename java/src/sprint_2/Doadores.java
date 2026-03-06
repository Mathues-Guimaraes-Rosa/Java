package sprint_2;

public class Doadores {
	private boolean anonimato;
	private float valorDoacoa;
	private String nome;
	private int rg_cpf;

	
	public Doadores(boolean anonimato, float valorDocacoa, String nome, int rg_cpf) {
		this.anonimato = anonimato;
		this.valorDoacoa = valorDocacoa;
		this.nome = nome;
		this.rg_cpf = rg_cpf;
	}
	
	
	public boolean isAnonimato() {
		return anonimato;
	}

	public void setAnonimato(boolean anonimato) {
		this.anonimato = anonimato;
	}

	public float getValorDoacoa() {
		return valorDoacoa;
	}

	public void setValorDoacoa(float valorDoacoa) {
		this.valorDoacoa = valorDoacoa;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getRg_cpf() {
		return rg_cpf;
	}

	public void setRg_cpf(int rg_cpf) {
		this.rg_cpf = rg_cpf;
	}

	public boolean casoAnonimato() {
		boolean flag;
		if(anonimato == true) {
			System.out.println("Está bem,sua doação de " + valorDoacoa + " será aninoma.");
			flag = true;
			nome = "";
		}
		else {
			System.out.println("Sua doação de "+ valorDoacoa + " sera publica");
			flag = false;
		}
		return flag;
	}
	
	public boolean verfivarValor(){
		boolean flag;
		if(valorDoacoa >= 1) {
			flag = true;
			System.out.println("Doação feita! Muito Obrigado");
		}
		else{
			flag = false;
			System.out.println("Perdão, não foi possivel fazer a doação.");
		}
		return flag;
	}
}

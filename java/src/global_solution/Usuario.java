package global_solution;


	
public class Usuario {
	private String nome;
	private String areaInteresse;
	private String experiencia;
	private String email;
	private String senha;
	private String senhaConfirmada;
	
	public Usuario(String nome, String areaInteresse,String experiencia ,String email, String senha, String senhaConfirmada) {
		this.nome = nome;
		this.areaInteresse = areaInteresse;
		this.experiencia = experiencia;
		this.email = email;
		
		if(!senha.equals(senhaConfirmada)) {
			System.out.println("Erro: as senhas devem ser iguais.");
		}
		else {
			this.senha = senha;
			this.senhaConfirmada = senhaConfirmada;
		}
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getAreaInteresse() {
		return areaInteresse;
	}

	public void setAreaInteresse(String areaInteresse) {
		this.areaInteresse = areaInteresse;
	}

	public String getExperiencia() {
		return experiencia;
	}

	public void setExperiencia(String experiencia) {
		this.experiencia = experiencia;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}
	
	

}

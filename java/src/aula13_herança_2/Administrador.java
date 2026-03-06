package aula13_herança_2;

public class Administrador extends Usuario{

	//atributo específico
	private String nivelAcesso;
	
	public Administrador(String nome, String email, String senha, boolean ativo, String nivelAcesso) {
		super(nome, email, senha, ativo);
		this.nivelAcesso = nivelAcesso;
	}
	
	//método específico
	public void deletarConta(String emailUsuario) {
		//Lógica de segurança/regra de ne'gocio aqui...
		//........
		System.out.println("\nADMIN (" + this.nivelAcesso + "): "
				+ "Conta do usuário " + emailUsuario + " "
						+ "deletada com sucesso!");
	}

}

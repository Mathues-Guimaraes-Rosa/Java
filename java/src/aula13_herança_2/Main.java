package aula13_herança_2;

public class Main {
	public static void main(String[] args) {
		
		System.out.println("--- Criando Usuários no Sistema ---");
		
		//1. Instância do Cliente
		Cliente joao = new Cliente("João Silva", "joao@mail.com", "123", true, 0);
		
		
		//2. Instância do Administrador
		Administrador ana = new Administrador("Ana Torres", "ana@mail.com", "321", true, "Master");
		
		//3. Instância de Funcionário
		Funcionario pedro = new Funcionario("Pedro Lima", "pedro@mail.com", "135", true, "F007", "Desenvolvimento");
		
		System.out.println("\n --- Ações Específicas ---");
		
		//joao (Cliente) faz ação específica de Cliente
		joao.fazerPedido();
		joao.visualizarPerfil();
		
		//pedro (Funcionario) faz ação especifica de Funcionario
		pedro.registrarPonto();
		pedro.visualizarPerfil();
		
		//ana (Administrador)
		ana.deletarConta("conta_teste@mail.com");
		
		System.out.println("\nSucesso: O conceito de HERANÇA evita a repetição de código!");
	}
}

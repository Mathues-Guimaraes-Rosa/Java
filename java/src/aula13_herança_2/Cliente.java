package aula13_herança_2;

//Subclasse de Usuario
public class Cliente extends Usuario{

	
	//atributo específico do Cliente
	private int totalPedidos;
	
	
	public Cliente(String nome, String email, String senha, boolean ativo, int totalPedidos) {
		super(nome, email, senha, ativo);
		this.totalPedidos = totalPedidos;
	}
	
	
	//método específico
	public void fazerPedido() {
		this.totalPedidos++; //totalPedidos = totalPedidos + 1;
		System.out.println(super.getNome() + "realizou um novo pedido! \nTotal: " + this.totalPedidos);
	}
	
	//Sobrescrita
	@Override
	public void visualizarPerfil() {
		System.out.println("\nCLIENTE: Visualizando perfil de " + super.getNome() 
		+ ". Total de pedidos: " + this.totalPedidos);
	}
	
}

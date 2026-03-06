package aula11_herança;

//SubClasse: Carro (herda de veiculo)
public class Carro extends Veiculo {
	
	private int numeroPortas;
	
	//contrutos da subclasse DEVE chamar o construtor da supercalsse - SUPER
	public Carro(String marca, String modelo, int anoFabricacao, int velocidadeMaxima, int numeroPortas) {
		super(marca, modelo, anoFabricacao, velocidadeMaxima);
		this.numeroPortas = numeroPortas;
	}
	
	
	public void limparParaBrisa() {
		System.out.println("limpando pára brisa");
	}
	
	
}

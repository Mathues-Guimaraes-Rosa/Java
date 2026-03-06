package aula11_herança;

public class Aviao extends Veiculo {
	
	private int nMotor;

	public Aviao(String marca, String modelo, int anoFabricacao, int velocidadeMaxima, int nMotors) {
		super(marca, modelo, anoFabricacao, velocidadeMaxima);
		this.nMotor = nMotors;
	}
	
	public int getnMotor() {
		return nMotor;
	}

	public void setnMotor(int nMotor) {
		this.nMotor = nMotor;
	}

	public void docolar() {
		System.out.println("decolando");
	}
	
	//Exemplo de reescrida (override) de um metodo da super 
	@Override
	public void acelerar() {
		System.out.println("acelerando os motores do avião");
	}
}

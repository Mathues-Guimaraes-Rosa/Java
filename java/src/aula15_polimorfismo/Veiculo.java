package aula15_polimorfismo;

public class Veiculo {
	private String id;
	private Motorizacao motor; //composição
	private FonteDeEnergia energia; //composição
	
	public Veiculo(String id, Motorizacao motor, FonteDeEnergia energia) {
		this.id = id;
		this.motor = motor;
		this.energia = energia;
	}
	
	public void operar() {
		System.out.println("\n --- Operando: " + id + " ---");
		motor.propulsionar();
		energia.prover();
	}

	
}

package aula15_polimorfismo;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		
		ArrayList<Veiculo> frota = new ArrayList<Veiculo>();
		frota.add(new Carro("ABC-1234", new MotorCombustao(), new TanqueDeCombustivel()));
		frota.add(new Caminhao("abc-4321", new MotorCombustao(), new TanqueDeCombustivel()));
		frota.add(new Bike());
		
		//polimorfismo
		
		for (Veiculo v: frota) {
			v.operar();
		}
				
	}
}

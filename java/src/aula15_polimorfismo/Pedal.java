package aula15_polimorfismo;

public class Pedal implements Motorizacao{

	@Override
	public void propulsionar() {
		System.out.println("Girando pedais com força HUMANA!");
	}

}

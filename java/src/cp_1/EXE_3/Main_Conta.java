package cp_1.EXE_3;

//Matheus Guimarães Rosa RM567912
//Enzo Mendonça RM567215

public class Main_Conta {
	
	public static void main(String[] args) {
		
		Conta c1 = new Conta();
		Conta c2 = new Conta();
		c1.depositar(100);
		c1.getSaldo();
		System.out.println("\n");
		c1.sacar(90);
		c1.getSaldo();
		System.out.println("\n");
		c2.sacar(100);
		c2.getSaldo();
	}
}

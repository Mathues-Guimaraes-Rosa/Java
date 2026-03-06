package cp_1.EXE_2;

//Matheus Guimarães Rosa RM567912
//Enzo Mendonça RM567215

public class Lampada {
	private boolean ligado;
	
	public Lampada () {
		this.ligado = false;
	}
	public boolean isLigado() {
		return ligado;
	}
	public void setLigado(boolean ligado) {
		this.ligado = ligado;
	}



	public void stas() {
			System.out.println("estado da lampada: " + ligado);
		}
	public void ligar() {
		if(ligado == true) {
			System.out.println("a lampada já esta ligada");
		}
		else {
			System.out.println("ligando a lampada");
			ligado = true;
		}
	}
	public void desligar() {
		if(ligado == false) {
			System.out.println("a lampada já esta desligar");
		}
		else {
			System.out.println("desligando a lampada");
			ligado = false;
		}
	}
		
}

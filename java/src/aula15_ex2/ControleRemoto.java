package aula15_ex2;

public class ControleRemoto implements Comando{

	private String nomeDispositivo;
	private Pilha pilha;
	
	public ControleRemoto(String nomeDispositivo) {
		this.nomeDispositivo = nomeDispositivo;
	}
	
	public void setPilha(Pilha novaPilha) {
		this.pilha = novaPilha;				   //operador ternário (teste ? verdadeiro : falso)
		System.out.println("[ " + nomeDispositivo + " ]: Pilha " + (novaPilha != null ? novaPilha.getMarca(): "removida") + " inserida.");
	}
	
	@Override
	public void executar() {
		if(pilha != null && pilha.temEnergia() == true) {
			System.out.println(nomeDispositivo + " : comando enviado!");
		}
		else {
			System.out.println(nomeDispositivo + " : bateria fraca");
		}
	}
}
package aula15_ex2;

public class BotaoNaoConfigurado implements Comando{

	@Override
	public void executar() {
		System.out.println("[SISTEMA]: Este botão não faz nada! É um enfeite no painel...");
		
	}

}

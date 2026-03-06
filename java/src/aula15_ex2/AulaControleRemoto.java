package aula15_ex2;

import java.util.ArrayList;
import java.util.List;

public class AulaControleRemoto {
	
	public static void main(String[] args) {
		
		ControleRemoto meuControle = new ControleRemoto("Ar Condicionado");
		
		System.out.println("--- Tentativa 1 ---");
		meuControle.executar();
		
		System.out.println("--- Tentativa 2 ---");
		meuControle.setPilha(new Pilha("Generica velha", 0.05));
		
		meuControle.executar();
		
		System.out.println("--- Tentativa 3 ---");
		meuControle.setPilha(new Pilha("Generica nova", 1.0));
		
		
		System.out.println("\n========================================\n");
		List<Comando> painelCentral = new ArrayList<Comando>();
		
		Pilha duracell = new Pilha("Duracell", 1.0);
		painelCentral.add(new ControleRemoto("Televisão"));
		painelCentral.add(new ControleRemoto("Ar Condicionado"));
		painelCentral.add(new ControleRemoto("Portão Eletrico"));
		painelCentral.add(new BotaoNaoConfigurado());
		
		System.out.println("--- Testando Painel de Controle ---");
		
		for (Comando c : painelCentral) {
			c.executar();
		}
		
		
	}

}

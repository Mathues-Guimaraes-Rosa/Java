package aula18_tratamentoDeExcecao;

public class Exemplo4 {
	public static void main(String[] args) {
		
		int [] vetor = new int[4];
		try {
			vetor[1] = 10;
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Não foi " + e.getMessage());
		}finally {
			System.out.println("Fim da execução");
		}
		
	}
}

package aula18_tratamentoDeExcecao;

public class Exemplo1 {
	
	public static void main(String[] args) {
		
		try {
			int a = 10;
			int b = 0;
		
			float resultado = a/b;
		
			System.out.println(resultado);
		}
		catch (ArithmeticException e) {
			
			System.out.println("Não é possivel dividir por 0 " + e.getMessage());
		}
		
		System.out.println("Essa desgraça ainda continua");
		
	}
}

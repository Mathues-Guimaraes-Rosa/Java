package aula07_calculadora;

public class Main {
	public static void main(String[] args) {
		Calculadora calc = new Calculadora();
		int op = calc.menu();
		float n1 = calc.entradaDados();
		float n2 = calc.entradaDados();
		float result = calc.controlador(op, n1, n2);
		calc.imprimir(result);
	}
}

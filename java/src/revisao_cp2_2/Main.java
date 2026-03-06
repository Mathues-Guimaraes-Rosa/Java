package revisao_cp2_2;

import java.util.Scanner;

public class Main {
	
	
	public static void main(String[] args) {
		boolean flag = true;
		ListaAluno lista = new ListaAluno();
		Scanner input = new Scanner(System.in);
		while(flag) {
			System.out.println("1 - Cadastrar aluno");
			System.out.println("2 - Listar alunos");
			System.out.println("3 - Mostrar média das notas");
			System.out.println("4 - Buscar aluno");
			System.out.println("5 - Remover aluno");
			System.out.println("6 - Sair");
			System.out.print("Escolha: ");
			int escolha = input.nextInt();
		
			switch (escolha) {
			case 1: 
				lista.CadAluno();
				break;
			case 2: 
				lista.mostrar();
				break;
			case 3 :
				System.out.println("Media geral: " + lista.medias());
				break;
			case 4:
				lista.procurar();
				break;
			case 5 :
				lista.remover();
				break;
			case 6 :
				flag = false;
				break;
			default:
				System.out.println(escolha + " não é uma opção válida.");
				break;
			}
		}
	}
}

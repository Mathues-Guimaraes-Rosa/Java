package revisao_cp2_2;

import java.util.Scanner;

public class ListaAluno {
	
	private Aluno[] alunos;
	private int i = 0;
	Scanner input = new Scanner(System.in);
	
	public ListaAluno() {
		alunos = new Aluno[100];
	}
	
	
	public void CadAluno() {
		System.out.print("Nome: ");
		String nome = input.nextLine();
		System.out.print("Idade: ");
		int idade = input.nextInt();
		System.out.print("Nota: ");
		float nota = input.nextFloat();
		Aluno a1 = new Aluno(nome, idade, nota);
		alunos[i] = a1;
		i ++;
	}
	
	
	
	public void mostrar() {
		for(int i = 0; i < alunos.length; i++) {
			if(alunos[i] != null) {
				System.out.println(alunos[i].toString());
			}
			
		}
	}
	
	public float medias() {
		float notas = 0;
		int qtd = 0;
		for(int i = 0; i < alunos.length; i++) {
			if(alunos[i] != null) {
				notas += alunos[i].getNota();
				qtd ++;
				}
		
			}
		if(qtd == 0) {
			System.out.println("não tem aluno");
			return 0;
		}
		
		return notas / qtd;
	}
	
	public boolean procurar() {
	    System.out.print("Digite o nome do aluno: ");
	    String nome = input.nextLine();

	    for (int i = 0; i < alunos.length; i++) {
	        if (alunos[i] != null && alunos[i].getNome().equalsIgnoreCase(nome)) {
	            System.out.println("Aluno " + nome + " encontrado na posição " + i);
	            return true;
	        }
	    }

	    System.out.println("Aluno não encontrado.");
	    return false;
	}
	
	public boolean remover() {
	    System.out.print("Digite o nome do aluno: ");
	    String nome = input.nextLine();

	    for (int i = 0; i < alunos.length; i++) {
	        if (alunos[i] != null && alunos[i].getNome().equalsIgnoreCase(nome)) {
	            alunos[i] = null;
	            System.out.println("aluno escluido");
	            return true;
	        }
	    }

	    System.out.println("Aluno não encontrado.");
	    return false;
	}

}

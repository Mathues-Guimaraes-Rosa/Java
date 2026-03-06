package aula12_revisao;

public class ListaAluno {

	private Aluno[] alunos; 
	private int i = 0;
	
	public ListaAluno(int tamanho) {
		alunos = new Aluno[tamanho];
		
	}
	
	public String inserir(Aluno aluno) {
		if (aluno != null) {
			alunos[i] = aluno;
			i++;
			return "aluno inserido na lista";
		}
		else {
			System.out.println("falhou");
			return "aluno não inserido";
		}
		
	}
	public void listar() {
		for(int i = 0; i < alunos.length; i++) {
			System.out.println(alunos[i].toString());
		}
	}

	
}

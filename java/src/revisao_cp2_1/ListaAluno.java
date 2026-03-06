package revisao_cp2_1;

public class ListaAluno {
	private Aluno[] alunos;
	private int i = 0;
	
	public ListaAluno(int tamanho) {
		alunos = new Aluno[tamanho];
	}
	
	public String inserir(Aluno aluno) {
		if (aluno != null) {
			System.out.println("deu tudo certo");
			alunos[i] = aluno;
			i++;
			return "Foi um sucesso amigo";
		}
		else {
			System.out.println("falhou");
			return "cara... algo deu errado";
		}
	}
	
	public void mostrar() {
		for(int i = 0; i < alunos.length; i++) {
			System.out.println(alunos[i].toString());
		}
	}
}

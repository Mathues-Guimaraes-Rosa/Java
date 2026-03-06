package aula12_revisao;

public class Main {
	public static void main(String[] args) {
		ListaAluno alunos = new ListaAluno(2);
		
		Aluno a1 = new Aluno("matheus", "1 TDSPS", 10, 29);
		Aluno a2 = new Aluno("marcos","1 TDSPS", 9, 10);
		alunos.inserir(a1);
		alunos.inserir(a2);
		alunos.listar();
}
	
}

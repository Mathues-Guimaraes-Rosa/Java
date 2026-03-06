package revisao_cp2_1;

public class Main {
	
	public static void main(String[] args) {
		ListaAluno lista = new ListaAluno(2);
		
		Aluno a1 = new Aluno("matheus", "1 tdsps", 10, 10);
		Aluno a2 = new Aluno("amnada", "sla man...", 1243, 10);
		
		lista.inserir(a1);
		lista.inserir(a2);
		lista.mostrar();
	}

}

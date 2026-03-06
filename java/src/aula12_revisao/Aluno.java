package aula12_revisao;

public class Aluno {
	
	private String nome;
	private float media;
	private int matricula;
	private String turma;
	
	public Aluno(String nome, String turma, float media, int matricula ) {
		this.nome = nome;
		this.turma = turma;
		this.media = media;
		this.matricula = matricula;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public float getMedia() {
		return media;
	}
	public void setMedia(int media) {
		this.media = media;
	}
	public int getMatricula() {
		return matricula;
	}
	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}
	public String getTurma() {
		return turma;
	}
	public void setTurma(String turma) {
		this.turma = turma;
	}
	
	@Override
	public String toString() {
		return "Aluno [nome=" + nome + ", media=" + media + ", matriculo=" + matricula + ", turma=" + turma
				+ "]";
	}
	
	
	
}

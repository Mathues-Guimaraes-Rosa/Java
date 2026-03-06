package revisao_cp2_1;

public class Aluno {
	private String nome;
	private String turma;
	private int matricula;
	private float media;
	
	public Aluno(String nome, String turma, int matricula, float media) {
		this.nome = nome;
		this.turma = turma;
		this.matricula = matricula;
		this.media = media;
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTurma() {
		return turma;
	}
	public void setTurma(String turma) {
		this.turma = turma;
	}
	public int getMatricula() {
		return matricula;
	}
	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}
	public float getMedia() {
		return media;
	}
	public void setMedia(float media) {
		this.media = media;
	}
	
	@Override
	public String toString() {
		return "Aluno [nome=" + nome + ", turma=" + turma + ", matricula=" + matricula + ", media=" + media + "]";
	}
	
	
	

}

package aula04_construtures;

public class Aluno {

	
	private int matricula; // representação UML -matricula:int
	private String nome;
	private String curso;
	private boolean status;
	private float mediaGeral;
	
	//construtor (sempre public, não possui retorno e o nome dele é o msm da classe)
	public Aluno() {
		System.out.println("Objeto ALUNO criado!");
		}
	public Aluno(int matricula, String nome, String curso, boolean status) {
		this.matricula = matricula;
		this.nome = nome;
		this.curso = curso;
		this.status = status;
	}
	
	//getters and setters

	public int getMatricula() {
		return this.matricula;
	}
	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}
	public String getNome() {
		return this.nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getCurso() {
		return this.curso;
	}
	public void setCurso(String curso) {
		this.curso = curso;
	}
	public boolean getStatus() {
		return this.status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public float getMediaGeral() {
		return this.mediaGeral;
	}
	public void setMediaGeral(float mediaGeral) {
		this.mediaGeral = mediaGeral;
	}
	
	
	//método operacional (simples)
	public void caucularMedia(float n1, float n2, float n3) {
		this.mediaGeral = (n1 + n2 + n3) / 3;
	}
}

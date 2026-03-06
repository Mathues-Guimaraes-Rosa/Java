package aula04_construtures;

public class TesteAluno {
	
	public static void main(String[] args) {
		Aluno a1 = new Aluno();
		
		a1.setMatricula(567912);
		a1.setNome("Matheus Guimarães Rosa");
		a1.setCurso("ADS");
		a1.setStatus(true);
		a1.caucularMedia(10, 10, 10);
		
		System.out.println("Matricula: " + a1.getMatricula());
		System.out.println("Nome: " + a1.getNome());
		System.out.println("Curso: "+ a1.getCurso());
		System.out.println("Status: " + a1.getStatus());
		System.out.println("Media Geral: " + a1.getMediaGeral());
		
		System.out.println("\n------------------------------------\n");
		
		// criar um objeto da classe aluno com o construtor parametrizado
		
		Aluno a2 = new Aluno(567309, "Marcos", "ADS", false);
				
		
		System.out.println("Matricula: " + a2.getMatricula());
		System.out.println("Nome: " + a2.getNome());
		System.out.println("Curso: "+ a2.getCurso());
		System.out.println("Status: " + a2.getStatus());
		System.out.println("Media Geral: " + a2.getMediaGeral());
		
		a2.caucularMedia(9, 6, 7);
		a2.setStatus(true);
		
		System.out.println("\n------------------------------------\n");
		
		System.out.println("Status: " + a2.getStatus());
		System.out.println("Media Geral: " + a2.getMediaGeral());
		}
		
	}
	

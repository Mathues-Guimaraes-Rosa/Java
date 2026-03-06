package global_solution;

import java.util.Scanner;

public class EmpregosVerdes {
	
	public int tipoEmprego() {
		Scanner input = new Scanner(System.in);
		System.out.println("\n1 - Energias Renováveis.");
		System.out.println("2 - Agricultura Sustentável e Agroecologia.");
		System.out.println("3 - Gestão Ambiental e Consultoria Ecológica.");
		System.out.println("'4 - Cidades Inteligentes e Infraestrutura Verde.");
		System.out.println("5 - Economia Circular e Gestão de Resíduos.");
		System.out.println("6 - Tecnologia Verde e Sustentabilidade Digital.");
		System.out.println("7 - Educação, Pesquisa e Impacto Social.");
		System.out.print("\nDigite a opção desejada: ");
		int escolha = input.nextInt();
		return escolha;
	}
	
	
	
	public void mostrarEmpregos(int escolha) {
		switch (escolha) {

	    case 1:
	        System.out.println("""
	                
	                Empregos:

	                - Técnico ou engenheiro em energia solar/fotovoltaica
	                - Técnico em energia eólica
	                - Especialista em eficiência energética
	                - Instalador de painéis solares
	                - Analista de sustentabilidade energética
	                - Gestor de projetos em bioenergia (etanol, biogás, biodiesel)
	                """);
	        break;

	    case 2:
	        System.out.println("""
	                
	                Empregos:

	                - Engenheiro agrônomo sustentável
	                - Técnico em agroecologia
	                - Consultor em agricultura regenerativa
	                - Especialista em compostagem e manejo de resíduos orgânicos
	                - Pesquisador em bioinsumos e controle biológico
	                """);
	        break;

	    case 3:
	        System.out.println("""
	                
	                Empregos:

	                - Analista de sustentabilidade
	                - Gestor ambiental
	                - Consultor em licenciamento ambiental
	                - Perito em impacto ambiental
	                - Especialista em ESG (Environmental, Social and Governance)
	                - Auditor ambiental
	                """);
	        break;

	    case 4:
	        System.out.println("""
	                
	                Empregos:

	                - Arquiteto sustentável / urbanista verde
	                - Engenheiro civil especializado em construções sustentáveis
	                - Especialista em mobilidade urbana elétrica
	                - Designer de paisagens ecológicas
	                - Planejador de cidades resilientes
	                """);
	        break;

	    case 5:
	        System.out.println("""
	                
	                Empregos:

	                - Gestor de resíduos sólidos
	                - Engenheiro de reciclagem e reaproveitamento
	                - Analista de economia circular
	                - Coordenador de logística reversa
	                - Empreendedor social de reaproveitamento de materiais
	                """);
	        break;

	    case 6:
	        System.out.println("""
	                
	                Empregos:

	                - Desenvolvedor de soluções de eficiência energética (IoT verde)
	                - Especialista em data centers sustentáveis
	                - Analista de pegada de carbono digital
	                - Gestor de TI com foco em sustentabilidade
	                - Engenheiro de blockchain para rastreabilidade ecológica
	                """);
	        break;

	    case 7:
	        System.out.println("""
	                
	                Empregos:

	                - Educador ambiental
	                - Pesquisador em sustentabilidade
	                - Instrutor em práticas ecológicas
	                - Coordenador de projetos socioambientais
	                - Gestor de impacto social
	                """);
	        break;

	    default:
	        System.out.println("Opção inválida.");
	        break;
	}
	}
}

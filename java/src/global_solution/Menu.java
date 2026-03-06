package global_solution;

import java.util.Random;
import java.util.Scanner;

public class Menu {
	private boolean logado = false;
	private String usuarioLogado;
	private Scanner input = new Scanner(System.in);
	private Random gerador = new Random();
	ControleUsuarios c1 = new ControleUsuarios();
	TextosGrandes texto = new TextosGrandes(this, c1);
	
	public void mostrarMenu(){
		System.out.println("   ------ Bem vindo ao Green Team ------");
		
		boolean flag = true;
		while (flag) {
			System.out.println("\nEscolha uma das opções abaixo:\n");
			System.out.println("1 - criar Green ID.");
			System.out.println("2 - Entrar / Login.");
			System.out.println("3 - Explorar Empregos Verdes.");
			System.out.println("4 - Trilhar Aprendizado Verde (IA Gaia).");
			System.out.println("5 - Carteira ImpactCoin.");
			System.out.println("6 - Projetos e Comunidades (GreenHubs).");
			System.out.println("7 - Relatórios de Impacto.");
			System.out.println("8 - Sair.");
			
			System.out.print("\nDigite a opção desejada: ");
			int escolha = input.nextInt();
			
			switch(escolha){
			case 1:
				String nome;
				String areaInteresse;
				String experiencia;
				String email;
				String senha;
				String senhaConfirmada;
				int id;
				input.nextLine();
				
				System.out.print("Digite seu nome: ");
				nome = input.nextLine();
				System.out.print("Digite sua área de interesse: ");
				areaInteresse = input.nextLine();
				System.out.print("Digite seu nível de experiência: ");
				experiencia = input.nextLine();
				System.out.print("Digite seu Email: ");
				email = input.nextLine();
				System.out.print("Digite sua senha: ");
				senha = input.nextLine();
				System.out.print("Corfirme sua senha: ");
				senhaConfirmada = input.next();
				Usuario u1 = new Usuario(nome, areaInteresse, experiencia ,email, senha, senhaConfirmada);
				id = gerador.nextInt(1000000000);
				c1.adicionarUsuario(u1, id);
				
				break;
			case 2:
				input.nextLine();
				System.out.print("Digite seu Email: ");
				String emailDigitado = input.nextLine().trim();
				System.out.print("Digite sua senha: ");
				String senhaDigitada = input.nextLine();
				logado = c1.comparar(emailDigitado, senhaDigitada);
				if(logado == true) {
					System.out.println("Login realizado com sucesso.");
					usuarioLogado = emailDigitado;
				}
				break;
			case 3:
				EmpregosVerdes em = new EmpregosVerdes();
				em.mostrarEmpregos(em.tipoEmprego());
				break;
			case 4:
				if(logado == true) {
					System.out.println("""
	                Com base no seu perfil, recomendamos:
                        → Curso: Fundamentos da Economia Verde
                        → Trilha: Transição Energética e Cidades Sustentáveis
	                """);
				}
				else {
					System.out.println("\nPor favor, realize seu login.\n");
				}
				break;
			case 5:
				if(logado == true) {
					System.out.println("\nSeu saldo: 120 ImpactCoins:");
					System.out.println("1 - Trocar por dinheiro ou cursos.");
					System.out.println("2 - Doar a um projeto verde.");
					System.out.println("3 - Ver histórico de transações.");
					System.out.print("Digite a opção desejada: ");
					int escholaImpactCoins = input.nextInt();
					if(escholaImpactCoins == 1) {
						System.out.println("Você pode trocar suas ImpactCoins por 1,20 R$ ou por 1 curso(s).");
						System.out.println("1 - Para 1,20 R$");
						System.out.println("2 - Para 1 curso(s)");
						System.out.println("Digite a opção desejada: "); 
						int escolhaTroca = input.nextInt();
						if (escolhaTroca == 1) {
							System.out.println("Valor transferido para a sua conta.");
						}
						else if (escolhaTroca == 2) {
							System.out.println("O curso estará disponível em breve.");
						}
						else {
							System.out.println("Erro: opção invalida.");
						}
					}
					else if (escholaImpactCoins == 2) {
						System.out.println("Obrigado por colaborar conosco para manter o planeta saudável.");
					}
					else if (escholaImpactCoins == 3) {
						texto.mostrarTexto(0);
					}
				}
				else {
					System.out.println("\nPor favor, realize seu login.\n");
				}
				break;
			case 6:
				System.out.println("Opções proxima a você:");
				System.out.println("1 - Comunidade de Energia Solar - São Paulo");
				System.out.println("2 - Projeto Refloresta");
				System.out.println("3 - ReciclaTech - Economia Circular\n");
				break;
			
			case 7:
				texto.mostrarTexto(1);
				break;
			case 8:
				System.out.println("Encerrando programa.");
				flag = false;
				break;
		
			default:
				System.out.println("Escolha uma opção válida");
				break;
			}
		}
	}

	public String getUsuarioLogado() {
		return usuarioLogado;
	}
		
}


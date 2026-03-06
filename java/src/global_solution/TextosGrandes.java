package global_solution;

public class TextosGrandes{
	private Menu menu;
	private ControleUsuarios c1;
	
	public TextosGrandes(Menu menu, ControleUsuarios c1) {
		this.menu = menu;
		this.c1 = c1;
	}
	
	public void mostrarTexto(int escolha) {
		
		if(escolha == 1 ) {
		System.out.println("""
				Usuário: """ + c1.pegarNome(menu.getUsuarioLogado()) +"""
						\nGreen ID:""" + c1.pegarID(menu.getUsuarioLogado()) +"""
								\nNível de Engajamento:  Agente Verde Ativo
								Período Avaliado: 10/10/2025 – 01/11/2025
								Saldo Atual: 120 ImpactCoins
								
									Resumo Geral:
								| Indicador                    | Resultado                    | Descrição                                                    |
								| ---------------------------- | ---------------------------- | ------------------------------------------------------------ |
								| 🌎 Impacto Total             | **140 ImpactCoins gerados**  | Representa o total de ações sustentáveis realizadas.         |
								| ♻️ Ações Realizadas           | **13 atividades concluídas** | Cursos, projetos e voluntariado.                             |
								| 📚 Trilhas de Aprendizado    | **3 trilhas concluídas**     | Economia Verde, Sustentabilidade Digital e Blockchain Ético. |
								| 👥 Projetos Comunitários     | **2 GreenHubs ativos**       | Refloresta 2050 e ReUse+.                                    |
								| 💧 CO₂ Compensado (estimado) | **≈ 85 kg**                  | Equivalente a plantar 5 árvores nativas.                     |
								| 💡 Horas de Engajamento      | **≈ 42 h**                   | Tempo dedicado a atividades de impacto.                      |

									Detalhamento de Ações:
								| Tipo de Ação                      | Quantidade | ImpactCoins                   |
								| --------------------------------- | ---------- | ----------------------------- |
								| Cursos e Trilhas Educacionais     | 4          | +40                           |
								| Voluntariado e Comunidade         | 3          | +30                           |
								| Projetos de Sustentabilidade      | 3          | +35                           |
								| Participação em Eventos / Fórum   | 1          | +5                            |
								| Contribuições Digitais / Mentoria | 2          | +10                           |
								| Doações Ecológicas                | 1          | −20                           |
								| **Total**                         | **14**     | **120 ImpactCoins (líquido)** |

									ODS Contribuídos:

								As ações deste usuário contribuíram diretamente com os seguintes Objetivos de Desenvolvimento Sustentável (ONU):

								| ODS   | Objetivo                                 | Contribuição                                         |
								| ----- | ---------------------------------------- | ---------------------------------------------------- |
								| 🟦 4  | Educação de Qualidade                    | Participação em trilhas verdes e mentoria ambiental. |
								| 🟩 8  | Trabalho Decente e Crescimento Econômico | Apoio a empregos verdes e startups sustentáveis.     |
								| 🟧 10 | Redução das Desigualdades                | Inclusão de jovens em projetos comunitários.         |
								| 🟥 13 | Ação contra a Mudança Global do Clima    | Redução de CO₂ via reflorestamento e reciclagem.     |


									Progresso de Carreira Verde:

								Trilha Atual: “Transição Energética e Cidades Sustentáveis”

								Próxima Recomendação da IA Gaia: “Economia Circular e Design Regenerativo”

								Certificações Blockchain Ativas:
								
								Sustentabilidade Digital (emitida em 15/10/2025)

								Blockchain Ético (emitida em 26/10/2025)

									Avaliação da IA Gaia:

								“O usuário demonstra alta coerência entre propósito e ação.
								Recomendado para liderança de projetos GreenHub e mentorias em educação ambiental.”

								Índice de Impacto Global (IIG):

								Pontuação Atual: 78/100
								Posição no Ranking Regional: Top 12% (GreenHub Brasil)

									Recompensa:

								Você recebeu o selo:
								“Agente Regenerativo 2025” — concedido a usuários que ultrapassam 100 ImpactCoins em ações verificadas.

									Mensagem Final:

								“Cada ação verde é um código que reprograma o futuro do planeta.
								Continue evoluindo sua jornada com propósito — o mundo precisa do seu impacto.”

								— Equipe Green / IA Gaia
				 """);
		}
		
		else {
			System.out.println("""
					| Nº | Data       | Atividade                                   | Descrição                                                      | ImpactCoins |
					| -- | ---------- | ------------------------------------------- | -------------------------------------------------------------- | ----------- |
					| 1  | 10/10/2025 | Cadastro no Green                           | Criação do perfil sustentável (Green ID)                       | +5          |
					| 2  | 11/10/2025 | Curso: Fundamentos da Economia Verde        | Conclusão do módulo introdutório (IA Gaia)                     | +10         |
					| 3  | 12/10/2025 | Ação Comunitária: Limpeza Urbana            | Participou de mutirão local organizado pelo GreenHub São Paulo | +15         |
					| 4  | 14/10/2025 | Projeto: “Refloresta 2050”                  | Plantio de 10 mudas nativas em área degradada                  | +10         |
					| 5  | 15/10/2025 | Curso: Sustentabilidade Digital             | Certificação registrada em blockchain                          | +10         |
					| 6  | 17/10/2025 | Voluntariado Online                         | Mentoria para jovens sobre profissões verdes                   | +10         |
					| 7  | 19/10/2025 | Evento: Fórum Verde Local                   | Participou de palestra sobre transição energética              | +5          |
					| 8  | 21/10/2025 | Trilha de Aprendizado Verde — IA Gaia       | Conclusão de 3 trilhas personalizadas                          | +15         |
					| 9  | 22/10/2025 | Projeto de Reciclagem “ReUse+”              | Entrega de 15 kg de resíduos recicláveis                       | +10         |
					| 10 | 25/10/2025 | Feedback e Engajamento na Comunidade        | Contribuição em discussões de GreenHub                         | +5          |
					| 11 | 26/10/2025 | Curso: Introdução ao Blockchain Sustentável | Certificação emitida via Green ID                              | +10         |
					| 12 | 28/10/2025 | Doação Ecológica                            | Doou 20 ImpactCoins a projeto de energia solar comunitária     | −20         |
					| 13 | 30/10/2025 | Projeto “Cidades Verdes”                    | Desenvolvimento de proposta de mobilidade elétrica             | +15         |
					| 14 | 01/11/2025 | Recompensa de Impacto Mensal                | Bônus por engajamento positivo e ações contínuas               | +10         |
					 """);
		}
	}
}

package sprint_2;

public class Main {
	
	public static void main(String[] args) {
		PessoaAtendida a1 = new PessoaAtendida();
		Atendimento at1 = new Atendimento(a1.getNome());
		CadDentista d1 = new CadDentista("matheus", "Rua das Desolações, 123",123, 123);
		Doadores doa1 = new Doadores(false, 10, "matheus", 123);
		Solicitacoes so1 = new Solicitacoes();
		Agenda agend1 = new Agenda();
		Campanha c1 = new Campanha("Doadores do coração", "Uma campanha para arrecadar dinhero para os tratamentos da ONG Turma do Bem", 1000);
		Transacao t1 = new Transacao(doa1.getNome(), doa1.getValorDoacoa(), "16/07/2025", "PIX");
		Relatorio r1 = new Relatorio("Atendimento", "26/04/2025");
		
		 		
		   
		a1.Cadastrar();
		
		a1.metCriterios();
		
		a1.realizouAtendimento(agend1.marcarAtendimento());
		
		d1.quantiAtendimento(agend1.marcarAtendimento());
		
		d1.querAtendimeto();
		
		d1.quantDesconto(d1.getnAtendimento());
		
		doa1.verfivarValor();
		
		doa1.casoAnonimato();
		
		so1.novaSolicotacao();
		
		so1.metAtendimento();
		
		so1.metCriterios();
		
		agend1.marcarAtendimento();
		
		agend1.cancelarHorario();
		
		c1.addDoacao(1000);
		
		c1.verifivarMeta();
		
		t1.gerarRecibo(t1.validarTransacao());
		
		r1.gerarRelatorioAtendimento(d1.getnAtendimento(), d1.getNome());
		
		r1.gerarRelatorioDoacoes(false);
		
		
		
		
	}

}

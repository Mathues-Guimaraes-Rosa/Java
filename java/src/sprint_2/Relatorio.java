package sprint_2;

public class Relatorio {
	private String tipo;
	private String dataGeracao;
	
	public Relatorio(String tipo, String dataGeracao) {
		String regex = "\\d{2}/\\d{2}/\\d{4}";
		if(dataGeracao.matches(regex)) {
			this.dataGeracao = dataGeracao;
		}
		else {
			System.out.println("Erro em Relatorio(): a data deve ser no formato dd/mm/aaaa");
		}
		this.tipo = tipo;
		
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public String getDataGeracao() {
		return dataGeracao;
	}

	public void setDataGeracao(String dataGeracao) {
		this.dataGeracao = dataGeracao;
	}
	
	
	public void gerarRelatorioAtendimento(int quantidade ,String dentista) {
		int desconto;
		if(quantidade <= 10 && quantidade > 0) {
			desconto = 10;
		}
		else if (quantidade <= 20 && quantidade > 0) {
			desconto = 15;
		}
		else if (quantidade <= 30 && quantidade > 0) {
			desconto =20;
		}
		else if (quantidade <= 40 && quantidade > 0) {
			desconto = 25;
		}
		else {
			System.out.println("Algo deu errado, por favor tente novamente.");
			desconto = 0;
		}
		System.out.println("A quantidade de atendimentos é de: " + quantidade + "\nA quantidade de desconto atual é de: " + desconto + "\nO desntista respónsavel é: " + dentista);
	}
	
	public void gerarRelatorioDoacoes(boolean alcancada) {
		if (alcancada == true) {
			System.out.println("As metas de doações foram cumpridas com sucesso!");
		}
		else {
			System.out.println("Ainda faltam algumas metas a serem cumpridas.");
		}
	}

}

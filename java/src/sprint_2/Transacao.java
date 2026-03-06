package sprint_2;

import java.util.Random;

public class Transacao {
	private int id;
	private String doador;
	private float valor;
	private String data;
	private String fpgto;

	public Transacao(String doador, float valor, String data, String fpgto) {
		String regex = "\\d{2}/\\d{2}/\\d{4}";
		if(data.matches(regex)) {
			this.data = data;
		}
		else {
			System.out.println("Erro em Transacao(): a data deve ser dd/mm/aaaa");
		}
		this.doador = doador;
		this.valor = valor;
		this.fpgto = fpgto;
	}

	public String getDoador() {
		return doador;
	}

	public void setDoador(String doador) {
		this.doador = doador;
	}

	public float getValor() {
		return valor;
	}

	public void setValor(float valor) {
		this.valor = valor;
	}

	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

	public String getFpgto() {
		return fpgto;
	}

	public void setFpgto(String fpgto) {
		this.fpgto = fpgto;
	}

	public void gerarRecibo(boolean validar) {
		Random gerador = new Random();
		id = gerador.nextInt(100000000);
		if(validar == true) {
			System.out.println("Imprimindo recibo.");
			System.out.println("\n=====================");
			System.out.println("\nDoador: " + doador + "\nValor: " + valor + "\nData: " + data + "\nForma de pagamento: " + fpgto + "\nID da Transação: " + id);
			System.out.println("\n=====================");
		}
	}
	
	public boolean validarTransacao() {
		boolean flag;
		
		if (valor > 0) {
			flag = true;
		}
		else {
			flag = false;
			System.out.println("Não foi possivel realizar a transação.");
		}
		return flag;
	}
}

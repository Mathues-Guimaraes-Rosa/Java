package cp_1.EXE_3;

//Matheus Guimarães Rosa RM567912
//Enzo Mendonça RM567215

public class Conta {
	
	private String nomeCliente;
	private int nConta;
	private double saldo;
	
	public Conta() {
		this.nomeCliente = "";
		this.nConta = 0;
		this.saldo = 0.0;
	}

	public String getNomeCliente() {
		return nomeCliente;
	}

	public void setNomeCliente(String nomeCliente) {
		this.nomeCliente = nomeCliente;
	}

	public int getnConta() {
		return nConta;
	}

	public void setnConta(int nConta) {
		this.nConta = nConta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	public void depositar(double valor) {
		if(valor > 0) {
			saldo += valor;
			System.out.println("deposito realizado, seu saldo atual é: " + saldo);
		}
		else {
			System.out.println("impossivel despositar numeros negativos");
		}
	}
	public boolean sacar(double valor) {
		boolean stats;
		if (valor < saldo ) {
			saldo -= valor;	
			stats = true;
			System.out.println("valor sacado com sucesso, seu saldo restante é:  " + saldo);
			return stats;
			
		}
		else {
			System.out.println("não é possivel sacar o dinheiro");
			stats = false;
			return stats;
		}
		
	}
}

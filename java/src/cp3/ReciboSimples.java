package cp3;

//Matheus Guimarães Rosa rm567912
//Pedro Falchi rm566967
public class ReciboSimples extends DocumentoFiscal{
	private double valorTotal;
	
	public ReciboSimples(int numeroDocumento, double valorTotal) {
		super(numeroDocumento);
		this.valorTotal = valorTotal;
	}

	@Override
	public void imprimir() {
		System.out.println("Recibo de Pagamento (Valor: R$" + valorTotal + " impresso)");
	}
	
	

}

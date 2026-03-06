package cp3;

//Matheus Guimarães Rosa rm567912
//Pedro Falchi rm566967
public class NotaFical extends DocumentoFiscal{
	private String chaveDeAcesso; 
	
	public NotaFical(String chaveDeAcesso, int numeroDocumento) {
		super(numeroDocumento);
		this.chaveDeAcesso = chaveDeAcesso;
	}
	
	public void emitirParaSEFAZ() {
		System.out.println("Nota Fiscal " + super.getNumeroDocumento() + " enviado para a Secretaria da Fazenda(SEFAZ)");
	}

}

package cp3;

//Matheus Guimarães Rosa rm567912
//Pedro Falchi rm566967
public class DocumentoFiscal {
	private int numeroDocumento;
	
	public DocumentoFiscal(int numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}
	
	public int getNumeroDocumento() {
		return numeroDocumento;
	}

	public void setNumeroDocumento(int numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}

	public void imprimir() {
		System.out.println("Documento " + numeroDocumento + " impresso no formato básico.");
	}

}

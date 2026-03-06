package cp3;

//Matheus Guimarães Rosa rm567912
//Pedro Falchi rm566967
public class Main {
	public static void main(String[] args) {
	NotaFical nt1 = new NotaFical("123", 12345);
	ReciboSimples rs1 = new ReciboSimples(124412, 1000.24);
	
	nt1.emitirParaSEFAZ();
	
	nt1.imprimir();
	
	rs1.imprimir();
}
}

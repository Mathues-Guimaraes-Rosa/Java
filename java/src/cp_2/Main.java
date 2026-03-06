package cp_2;
// matheus guimarães rosa rm567912
//manuel pedro gouveia neto rm 567458


public class Main {
	
	public static void main(String[] args) {
		Temperatura temp = new Temperatura();
		
		float [] temperatura = temp.CriarLitas(5);
		float [] negativo = temp.Negativo(temperatura);
		temp.Stats(temp.Maior(), temp.Menor(), negativo, temp.Media());
		System.out.println(temp.Positivos(temperatura,negativo) + " dias que foram positivos");
		
		
		
	}

}

package cp_2;

import java.util.Scanner;

public class Temperatura {
	private int dias;
	private float [] temperatura;
	private float maior;
	private float [] negativo;
	private float menor;
	Scanner input = new Scanner(System.in);
	
	public float[] CriarLitas(int tamanho){
		dias = tamanho;
		float [] temperatura = new float[tamanho];
		this.temperatura = temperatura;
		for(int i = 0; i < temperatura.length; i++) {
			System.out.print("digite a temperatura " + (i + 1) + ": ");
			temperatura[i] = input.nextFloat();
		}
		return temperatura;
	}
	
	public float Maior() {
		for (int i = 0; i < temperatura.length; i++) {
			if(temperatura[i] > maior) {
				maior = temperatura[i];
			}	
		}
		return maior; 
	}
	
	public float Menor() {
		for (int i = 0; i < temperatura.length; i++) {
			if(temperatura[i] < menor) {
				menor = temperatura[i];
			}	
		}
		return menor; 
	}
	
	public float[] Negativo(float[] temperatura) {
		int cont = 0;
		int tamanho = 5;
		float [] negativo = new float[tamanho];
		for(int i = 0; i < temperatura.length; i++) {
			if(temperatura[i] < 0) {
				temperatura[i] = negativo[cont];
				cont ++;
				tamanho ++;
			}
		}
		this.negativo = negativo;
		return negativo;
	}
	
	public float Media() {
		float soma = 0;
		for (int i = 0; i < temperatura.length; i++) {
			soma += temperatura[i];
		}
		return soma/temperatura.length;
	}
	
	public void Stats(float maior, float menor, float[] negativo, float media) {
		System.out.println("maior temperatura = " + maior);
		System.out.println("menor temperatura = " + menor);
		for(int i = 0; i < negativo.length; i++) {
			System.out.print("[" + negativo[i] + "]");
		}
		
		System.out.println("\n a temperatura media foi de " + media);
	}
	
	public int Positivos(float [] temperatura, float [] negativo) {
		int positivos = temperatura.length - negativo.length;
		return positivos;
	}
	
}

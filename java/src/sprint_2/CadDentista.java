package sprint_2;

import java.util.Scanner;
import java.util.Random;

public class CadDentista {
	
	private String nome;
	private String consultorio;
	private int rg_cpf;
	private int CRO;
	private int id;
	private int nAtendimento;
	
	public CadDentista(String nome, String consultorio, int rg_cpf, int CRO) {
		Random gerador = new Random();
		this.id = gerador.nextInt(100000000);
		this.nome = nome;
		this.consultorio = consultorio;
		this.rg_cpf = rg_cpf;
		this.CRO= CRO; 
	}
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getConsultorio() {
		return consultorio;
	}
	public void setConsultorio(String consultorio) {
		this.consultorio = consultorio;
	}
	public int getRg_cpf() {
		return rg_cpf;
	}
	public void setRg_cpf(int rg_cpf) {
		this.rg_cpf = rg_cpf;
	}
	public int getCRO() {
		return CRO;
	}
	public void setCRO(int cRO) {
		CRO = cRO;
	}
	
	public int getnAtendimento() {
		return nAtendimento;
	}
	public void setnAtendimento(int nAtendimento) {
		this.nAtendimento = nAtendimento;
	}
	
	public int quantiAtendimento(boolean confirm) {
		int numero = 0;
		if(confirm == true) {
			numero ++;
			System.out.println("Atendimento adcionado a memoria!");
		}
		else {
			System.out.println("Não foi possivel adcionar o atendimento a memoria.");		
			}
		this.nAtendimento = numero;
		return numero;
	}
	
	public boolean querAtendimeto() {
		Scanner input = new Scanner(System.in);
		boolean flag;
		String resposta;
		int numero;
		System.out.print("Você quer receber atender mais alguem? ");
		resposta = input.next();
		if(resposta.equals("sim") || resposta.equals("Sim") || resposta.equals("s") || resposta.equals("ss") || resposta.equals("SIM")) {
			System.out.print("Quantos atendimentos você quer? ");
			numero = input.nextInt();
			flag = true;
		}
		else {
			flag = false;
			numero = 0;
			System.out.println("Está bem.");
		}
		this.nAtendimento = this.nAtendimento + numero;
		return flag;
	}
	
	public int quantDesconto(int atendimento) {
		int desconto;
		if(atendimento <= 10 && atendimento > 0) {
			desconto = 10;
		}
		else if (atendimento <= 20 && atendimento > 0) {
			desconto = 15;
		}
		else if (atendimento <= 30 && atendimento > 0) {
			desconto =20;
		}
		else if (atendimento <= 40 && atendimento > 0) {
			desconto = 25;
		}
		else {
			System.out.println("Algo deu errado, por favor tente novamente");
			desconto = 0;
		}
		System.out.println("Seu desconto atual é de " + desconto);
		return desconto;
	}

	@Override
	public String toString() {
		return "CadDentista [nome=" + nome + ", consultorio=" + consultorio + ", rg_cpf=" + rg_cpf + ", CRO=" + CRO
				+ ", id=" + id + ", nAtendimento=" + nAtendimento + "]";
	}
}

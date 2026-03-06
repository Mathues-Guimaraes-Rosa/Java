package sprint_2;

import java.util.Scanner;
import java.util.Random;

public class PessoaAtendida{
	private String sexo;
	private int idade;
	private String nome;
	private int id;
	private int rg_cpf;
	
	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public int getIdade() {
		return idade;
	}

	public void setIdade(int idade) {
		this.idade = idade;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public int getRg_cpf() {
		return rg_cpf;
	}

	public void setRg_cpf(int rg_cpf) {
		this.rg_cpf = rg_cpf;
	}

	public void Cadastrar() {
		Scanner input = new Scanner(System.in);
		Random gerador = new Random();
		
		String nome;
		int idade;
		String sexo;
		int rg_cpf;
		int id;
		
		if(this.nome != null) {
			System.out.println("impossivel de se cadastrar novamente");
		}
		else {
			System.out.print("digite seu nome: ");
			nome = input.next();
			System.out.print("digite sua idade: ");
			idade = input.nextInt();
			System.out.print("digite seu sexo: ");
			sexo = input.next();
			System.out.print("digite seu rg ou cpf: ");
			rg_cpf = input.nextInt();
			id = gerador.nextInt(10000000);
			System.out.println("Seu id de usuario é: " + id + "\n");
			sexo = sexo.toLowerCase();
		
			this.nome = nome;
			this.rg_cpf = rg_cpf;
			this.id = id;
			this.idade = idade;
			this.sexo = sexo;
		}
	}
	
	public boolean metCriterios() {
		boolean flag;
		if(idade > 0 && idade < 18) {
			System.out.println("Você possui os criterios para ser atendido. \n");
			flag = true;
		}
		else if (idade > 20 || sexo.equals("feminino")) {
			System.out.println("Você possui os criterios para ser atendido. \n");
			flag = true;
		}
		else {
			System.out.println("Desculpe, você não se encaixa em nenhum de nossos criterios. \n");
			flag = false;
		}
		return flag;
	}
	
	public boolean realizouAtendimento(boolean atendimento) {
		boolean flag;
		
		if(atendimento == true) {
			flag = true;
			System.out.println("Você já recebeu atendimento. \n");
		}
		else {
			System.out.println("Você ainda não recebeu atendimento. \n");
			flag = false;
		}
		
		return flag;
	}
	
	
	@Override
	public String toString() {
		return "Informações: nome: " + nome + ", sexo: " + sexo + ", rg_cpf: " + rg_cpf + ", idade: " + idade + ", id: "
				+ id;
	}

	

}
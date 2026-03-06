package sprint_2;

import java.util.Scanner;

public class Solicitacoes {
	private String nome;
	private String endereco;
	private String relato;
	private int rg_cpf;
	
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getEndereço() {
		return endereco;
	}
	public void setEndereço(String endereço) {
		this.endereco = endereço;
	}
	public String getRelato() {
		return relato;
	}
	public void setRelato(String relato) {
		this.relato = relato;
	}
	public int getRg_cpf() {
		return rg_cpf;
	}
	public void setRg_cpf(int rg_cpf) {
		this.rg_cpf = rg_cpf;
	}
	
	public void novaSolicotacao() {
		Scanner input = new Scanner(System.in);
		String nome;
		String endereco;
		String relato;
		int rg_cpf;
		
		System.out.print("Digite seu nome: ");
		nome = input.next();
		System.out.print("Digite seu endereço: ");
		endereco = input.next();
		
		System.out.print("Digite seu relato: ");
		relato = input.next();
		
		System.out.print("Digite seu Rg ou CPF: ");
		rg_cpf = input.nextInt();
		
		this.nome = nome;
		this.endereco = endereco;
		this.relato = relato;
		this.rg_cpf = rg_cpf;
	}
	
	public boolean metCriterios() {
		boolean flag;
		int idade;
		String sexo;
		Scanner input = new Scanner(System.in);
		
		System.out.print("digite a idade da pessoa que será cadastrada: ");
		idade = input.nextInt();
		System.out.print("digite seu sexo da pessoa que será cadastrada: ");
		sexo = input.next().toLowerCase();
		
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
	
	public boolean metAtendimento() {
		boolean flag;
		String cidade;
		Scanner input = new Scanner(System.in);
		System.out.print("Digite sua cidade: ");
		cidade = input.nextLine().toLowerCase().trim();
		
		if(cidade.equals("são paulo") || cidade.equals("salvador") || cidade.equals("brasília") || cidade.equals("duque de caxias") || cidade.equals("porto alegre") || cidade.equals("belo horizonte") ||  cidade.equals("contagem") || cidade.equals("guararema") || cidade.equals("mogi das cruzes") || cidade.equals("suzano") || cidade.equals("ferraz de vasconcelos")) {
			flag = true;
			System.out.println("Você possui as qualificações para ser atendido.");
		}
		else {
			flag = false;
			System.out.println("Você não possui as qualificações para ser atendido.");
		}
		return flag;
	}
}

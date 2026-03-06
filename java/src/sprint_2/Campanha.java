package sprint_2;

public class Campanha {
	
	private String nome;
	private float meta;
	private float valorArrecadado;
	private String descricao;
	
	public Campanha(String nome,String descricao, float meta) {
		this.descricao = descricao;
		this.nome = nome;
		this.meta = meta;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public float getMeta() {
		return meta;
	}

	public void setMeta(float meta) {
		this.meta = meta;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}
	

	public void addDoacao(float valor) {
		
		if(valor > 0) {
			System.out.println("O valor de " + valor + " foi doado com sucesso! Obrigado(a) pela contribuição.");
			valorArrecadado = valorArrecadado + valor;
		}
		else {
			System.out.println("Erro ao fazer a doação, por favor tente novamente.");
		}
	}
	
	public boolean verifivarMeta() {
		boolean flag;
		float verificacao = meta - valorArrecadado;
		float exendente = valorArrecadado - meta;
		
		if(valorArrecadado >= meta) {
			System.out.println("A meta de "+ meta + " ,foi alcançada com sucesso com um adicional de " + exendente + " R$.");
			flag = true;
		}
		else{
			
			
			flag = false;
			System.out.println("A meta ainda não foi alcançada. Ainda falta " + verificacao + " R$");
		}
		
		
		
		return flag;
	}

}

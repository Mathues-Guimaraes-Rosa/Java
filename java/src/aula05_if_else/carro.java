package aula05_if_else;

public class carro {
    private boolean ligado;
    private float velocidade;
    private int combustivel;


    //contrutor
    public carro(){
        this.ligado = false;
        this.velocidade = 0.0f;  //(0.0f) 0.0 é do tipo float ou (float)0.0
        this.combustivel = 100;
    }
    public carro(boolean ligado){
        this.combustivel = 100;
        this.velocidade = 0;
        this.ligado = ligado;
    }
    //metodo getters and setters

    public boolean getLigado(){
        return ligado;
    }
    public void setLigado(boolean ligado){
        this.ligado = ligado;
    }
    public float getVelocidade() {
        return velocidade;
    }
    public void setVelocidade(float velocidade) {
        this.velocidade = velocidade;
    }
    public int getCombustivel() {
        return combustivel;
    }
    public void setCombustivel(int combustivel) {
        this.combustivel = combustivel;
    }

    //metodos operacionais (define o comportamento do objeto)

    public void ligar(){
        if (this.ligado == true){
            System.out.println("o carro ja esta ligado");
        }
        else {
            this.ligado = true;
            System.out.println("o carro foi ligado");
        }
    }
    public void desligar(){
        if(velocidade > 0){
            System.out.println("o carro nao pode ser desligado");
            System.out.println("velocidade: " + getVelocidade());
        }
        else if (this.ligado == false) {
            System.out.println("o carro ja esta desligado");
        }
        else {
            this.ligado = false;
            System.out.println("o carro foi desligado");
        }
    }
    	public void acelerar(float valor) {
    		if (this.ligado == false) {
    			System.out.println("o carro esta desligado");
    		}
    		else if (this.combustivel == 0) {
    			System.out.println("o carro esta sem combustivel");
    		}
    		else {
    			this.velocidade = valor += 1;
    			this.combustivel -= 1;
    			System.out.println("o carro esta acelerando");
    		}
    	}
    	public void exibirDetalhes() {
    		System.out.println("--- Status do Carro ---");
    		System.out.println("ligado: " + this.ligado);
    		System.out.println("velocidade: " + this.velocidade);
    		
    		if (this.combustivel > 80) {
    		System.out.println("tanque ta cheio");
    	}
    		else if(this.combustivel >= 40 && this.combustivel <= 60 ) {
    			System.out.println("o combustivel esta na metade");
    		}
    		else if(this.combustivel >= 20) {
    			System.out.println("o combustivel esta em um nivel aceiravel");
    		}
    		else {
    			System.out.println("nivel de combustivel baixo");
    		}
    }
}

package aula03_jeito_certo_para_alterar_atributos;

public class Main {
    public static void main(String[] args) {

        Carro c1 = new Carro();
        /**
        Carro c2 = new Carro();
        Carro c3 = new Carro();

        c1.ano = 2025;
        c1.marca = "BMW";
        c1.modelo = "X6";
        c1.cor = "azul";
        c1.ligado = false;

        System.out.println("Marca: " + c1.marca);
        System.out.println("Modelo: " + c1.modelo);
        System.out.println("Cor: " + c1.cor);
        System.out.println("Ano: " + c1.ano);
        System.out.println("Ligado: " + c1.ligado);

        // \n pula uma linha
        System.out.println("\n ----------------------\n");
        **/
       c1.setMarca("BMW");
       c1.setModelo("X6");
       c1.setAno(2026);
       c1.setCor("azul");
       c1.setLigado(false);

       String marca = c1.getMarca();

       System.out.println("Marca: " + marca);
       System.out.println("Modelo: " + c1.getModelo());
       System.out.println("Ano: " + c1.getAno());
       System.out.println("Cor: " + c1.getCor());
       System.out.println("Ligado: " + c1.getLidago());
    }
}
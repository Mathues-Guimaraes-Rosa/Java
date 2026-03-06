// meu primeiro exemplo
/*
comentario
de
mais
de
uma
linha
 */
package aula01_print_e_contas;

public class HelloWorld {

    public static void main(String[] args){
        //declaraçao de variaveis
        String nome;

        //atribuiçao de um valor a variavel
        nome = "matheus";

        int n1 = 5;
        int n2 = 17;


        System.out.println("hello world");
        //concatenaçao (+) com String
        System.out.println("ola " + nome);

        System.out.println("soma: " + (n1+n2));
    }
}
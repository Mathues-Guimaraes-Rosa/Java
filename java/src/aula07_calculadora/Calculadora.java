package aula07_calculadora;
import java.util.Scanner;

public class Calculadora {
    //menu
    public int menu(){ 

        Scanner input = new Scanner(System.in);

        System.out.println("--- Menu ---");
        System.out.println("1 = soma");
        System.out.println("2 = subtração");
        System.out.println("3 = multiplicação");
        System.out.println("4 = divisão");
        System.out.println("5 = sair");
        System.out.println("escolha uma opção");
        int op = input.nextInt();   
        return op; 
    	
    }
        //entrada de dados
        public float entradaDados() {
        	System.out.println("--- Entrada de dados---");
        	Scanner input = new Scanner(System.in);
        	System.out.println("Digite um número: ");
        	float n = input.nextFloat();
        	return n;
        }
         
        //adição
        public float adiçao(float n1,float n2){
        	System.out.println("--- Adição ---");
        	return n1 + n2;
        }
        //subtraçao
        public float subtração(float n1,float n2) {
        	System.out.println("--- Subtração ---");
        	return n1 - n2;
        }
        //multiplicaçao
       public float multiplicaçao(float n1, float n2) {
    	   System.out.println("--- Multiplicação ---");
    	   return n1 * n2;
       }
       //divisao
       public float divisao(float n1, float n2) {
    	   System.out.println("--- Divisão ---");
    	   return n1 / n2;
       }
       
        //imprimir
       public void imprimir(float result) {
    	   System.out.println("--- Imprimir ---");
    	   System.out.println("Resultado:  " + result);
       }
       
       //controlador
       public float controlador(int op, float n1, float n2){
    	   System.out.println("--- Controlado ---");
    	   float result=0;
    	   switch(op) {
    	   case 1:
    		   result = adiçao(n1, n2);
    		   break;
    	   case 2:
    		   result = subtração(n1, n2);
    		   break;
    	   case 3:
    		   result = multiplicaçao(n1, n2);
    		   break;
    	   case 4:
    		   result = divisao(n1, n2);
    		   break; 
    	   }
    	   return result;
       }

}

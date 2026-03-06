package sprint_2;

import java.util.Random;
import java.util.Scanner;

public class Agenda{
	private int id;
	private CadDentista dentista;
	private int dia;
	private int mes;
	private String horario;
	private boolean disponivel;
	private String[] horarios = {"7" , "7:30" , "8" , "8:30" , "9" , "9:30", "10" , "10:30", "11" , "11:30", "12" , "13", "13:30", "14" , "14:30", "15" , "15:30", "16" , "16:30", "17" , "17:30", "18" , "18:30"}; 
	
	
	public boolean marcarAtendimento() {
	    boolean flag = false;
	    int dia;
	    int mes;
	    String horario;
	    int id;

	    Scanner input = new Scanner(System.in);
	    Random gerador = new Random();

	    System.out.print("Qual mês você quer ser atendido? ");
	    mes = input.nextInt();
	    System.out.print("Qual dia você quer ser atendido? ");
	    dia = input.nextInt();
	    input.nextLine();
	    System.out.print("Qual horário você quer ser atendido? ");
	    horario = input.nextLine();

	    boolean horarioValido = false;
	    for (String h : horarios) {
	        if (h.equals(horario)) {
	            horarioValido = true;
	            break;
	        }
	    }

	    if (dia > 0 && dia <= 31 && mes > 0 && mes <= 12 && horarioValido) {
	        flag = true;
	        id = gerador.nextInt(1000000000);
	        System.out.println("Atendimento marcado!");
	        System.out.println("O ID do seu atendimento é " + id + ". Use ele para desmarcar a consulta caso necessário.");

	        this.dia = dia;
	        this.mes = mes;
	        this.horario = horario;
	        this.id = id;
	        this.disponivel = false;

	        removerHorario(horario);
	    } else {
	        System.out.println("O atendimento não pode ser marcado.");
	    }

	    return flag;
	}
	
	public void cancelarHorario() {
		int pergId;
		Scanner input = new Scanner(System.in);
		
		System.out.print("Digite o id da consulta: ");
		pergId = input.nextInt();
		
		if (pergId == id) {
			System.out.println("Horário descamarcado com sucesso");
			horarios = new String[] {"7" , "7:30" , "8" , "8:30" , "9" , "9:30", "10" , "10:30", "11" , "11:30", "12" , "13", "13:30", "14" , "14:30", "15" , "15:30", "16" , "16:30", "17" , "17:30", "18" , "18:30"};
		}
	}
	
	
	private void removerHorario(String horarioRemover) {
	    int novoTamanho = 0;
	    for (String h : horarios) {
	        if (!h.equals(horarioRemover)) {
	            novoTamanho++;
	        }
	    }
	    String[] novoArray = new String[novoTamanho];
	    int i = 0;
	    for (String h : horarios) {
	        if (!h.equals(horarioRemover.trim())) {
	            novoArray[i++] = h;
	        }
	    }
	    horarios = novoArray;
	}
}

package fag;

import java.util.Scanner;

import fag.objetos.Funcionario;

public class Empresa {

	public static void main(String[] args) {
		Scanner ler=new Scanner(System.in);
		Funcionario funcum = new Funcionario();
		System.out.println("Digite seu salario");
		funcum.setSalario(ler.nextDouble());
		System.out.println("Digite a porcentagem que deseja aumenta");
		funcum.aumentarSalario(ler.nextDouble()); 
	}

}

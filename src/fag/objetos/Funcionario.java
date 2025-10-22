package fag.objetos;

public class Funcionario {
	
	private String nome;
	private double salario;
	
	public Funcionario(){
		
	}
	public Funcionario(String nome, double salario){
		setSalario(salario);
		setNome(nome);
	}

	public double getSalario() {
		return salario;
	}

	public void setSalario(double salario) {
		if(salario>0) {
			this.salario = salario;
		}
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome=nome;
		}
	}
	
	public double aumentarSalario(double porcentagem) {
		System.out.printf("Seu salario antes do aumento %.2f\n",salario);
		this.salario=salario+(salario*(porcentagem/100));
		System.out.printf("Seu salario depois do aumento %.2f\n",salario);
		return salario;
		
	}
	
}

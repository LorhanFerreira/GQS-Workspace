package br.com.lorhanferreira.TesteUnitarioBasicoJUnit.model;

import br.com.lorhanferreira.TesteUnitarioBasicoJUnit.util.Teclado;

public class Contracheque {

	private String nome;
	private double salarioBruto;
	private double salarioLiquido;
	private double totalDesconto;
	
	public static Contracheque questionario() {
		String nome = Teclado.lerTexto("Informe o nome do funcionário: ");
		double sb = Teclado.lerDouble("Informe o salário do funcionário: ");
		double td  = Teclado.lerDouble("Informe o total de descontos do funcionário: ");
		
		Contracheque cc = new Contracheque(nome, sb, td); //Utiliza o método construtor personalizado.
		return cc;
	}
	
	public void relatorio() {
		System.out.println("-------------------------------------------------------------");
		System.out.println("Funcionário: " + this.getNome());
		System.out.println("Salário bruto: R$ " + this.getSalarioBruto());
		System.out.println("Total de descontos: R$" + this.getTotalDesconto());
		System.out.println("Salário líquido: R$" + this.getSalarioLiquido());
		System.out.println("-------------------------------------------------------------");
	}
	
	//Método construtor vazio (simples)
	public Contracheque() {
		super();
	}

	//Método construtor completo
	public Contracheque(String nome, double salarioBruto, double salarioLiquido, double totalDesconto) {
		super();
		this.nome = nome;
		this.salarioBruto = salarioBruto;
		this.salarioLiquido = salarioLiquido;
		this.totalDesconto = totalDesconto;
	}
	
	//Método construtor personalizado
	public Contracheque(String nome, double salarioBruto, double totalDesconto) {
		super();
		this.nome = nome;
		this.salarioBruto = salarioBruto;
		this.totalDesconto = totalDesconto;
		this.salarioLiquido = salarioBruto - totalDesconto;
	}

	//Getters and Setters
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public double getSalarioBruto() {
		return salarioBruto;
	}

	public void setSalarioBruto(double salarioBruto) {
		this.salarioBruto = salarioBruto;
	}

	public double getSalarioLiquido() {
		return salarioLiquido;
	}

	public void setSalarioLiquido(double salarioLiquido) {
		this.salarioLiquido = salarioLiquido;
	}

	public double getTotalDesconto() {
		return totalDesconto;
	}

	public void setTotalDesconto(double totalDesconto) {
		this.totalDesconto = totalDesconto;
	}
	
	

	
}

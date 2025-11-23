package model;

public class Carro {

	private String fabricante;
	private String modelo;
	private int ano;
	private boolean motorLigado;
	private int velocidade;

	public String acelerar(int valor) {
		if (this.motorLigado == true) {
			this.velocidade = this.velocidade + valor;
			return this.modelo + "Acelerou!!! Velocidade atual: " + this.velocidade + "km/h";
		} else {
			return this.modelo + " --> Atenção: Não é possível acelerar com o motor desligado!";
		}
	}

	public void detalhes() {
		System.out.println("----detalhes() ---");
		System.out.println("Fabricante:" + this.fabricante);
		System.out.println("Modelo:" + this.modelo);
		System.out.println("Ano:" + this.ano + "\n");
	}

	public String situacaoMotor() {
		if (this.motorLigado == true) {
			return this.modelo + " --> Motor Ligado.";
		} else {
			return this.modelo + " --> Motor Desligado.";
		}
	}

	// Método construtor simples
	public Carro() {
		super();
	}

	// Método construtor completo
	public Carro(String fabricante, String modelo, int ano, boolean motorLigado, int velocidade) {
		super();
		this.fabricante = fabricante;
		this.modelo = modelo;
		this.ano = ano;
		this.motorLigado = motorLigado;
		this.velocidade = velocidade;
	}
	
	
//Método construtor personalizado
	public Carro(String fabricante, String modelo, int ano) {
		super();
		this.fabricante = fabricante;
		this.modelo = modelo;
		this.ano = ano;
		this.motorLigado = false;
		this.velocidade = 0;
	}
	


	// Método get and set

	public String getFabricante() {
		return fabricante;
	}

	
	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public boolean isMotorLigado() {
		return motorLigado;
	}

	public void setMotorLigado(boolean motorLigado) {
		this.motorLigado = motorLigado;
	}

	public int getVelocidade() {
		return velocidade;
	}

	public void setVelocidade(int velocidade) {
		this.velocidade = velocidade;
	}

}

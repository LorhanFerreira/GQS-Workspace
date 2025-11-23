package br.com.lorhanferreira.model;

public class Carro {

	private String fabricante;
	private String modelo;
	private int ano;
	private boolean motorLigado;
	private int velocidade;
	
	
	public String ligarMotor() {
	    if (this.velocidade > 0) {
	        return this.modelo + " --> Não pode ligar o motor em movimento!";
	    }
	    if (this.motorLigado) {
	        return this.modelo + " --> Motor já está ligado!";
	    }
	    this.motorLigado = true;
	    return this.modelo + " --> Motor ligado com sucesso!";
	}
	
	public String desligarMotor() {
	    if (this.velocidade > 0) {
	        return this.modelo + " --> Não pode desligar o motor em movimento!";
	    }
	    if (!this.motorLigado) {
	        return this.modelo + " --> Motor já está desligado!";
	    }
	    this.motorLigado = false;
	    return this.modelo + " --> Motor desligado com sucesso!";
	}

	public String acelerar(int valor) {
		if (this.motorLigado == true) {
			this.velocidade = this.velocidade + valor;
			return this.modelo + "Acelerou!!! Velocidade atual: " + this.velocidade + "km/h";
		} else {
			return this.modelo + " --> Atenção: Não é possível acelerar com o motor desligado!";
		}
	}
	
				//Questão 7
	public String frear(int valor) {
	    if (this.motorLigado == false) {
	        return this.modelo + " --> Atenção: Não é possível frear com o motor desligado!";
	    }
	    if (this.velocidade == 0) {
	        return this.modelo + " --> O carro já está parado!";
	    }
	    if (valor > this.velocidade) {
	        return this.modelo + " --> Frenagem inválida! Valor maior que a velocidade atual.";
	    }
	    this.velocidade = this.velocidade - valor;
	    return this.modelo + " --> Frenagem realizada! Velocidade atual: " + this.velocidade + "km/h";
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

package br.com.lorhanferreira.controller;

import br.com.lorhanferreira.model.Carro;

public class Cadastro {

	public static void main(String[] args) {
		
		//Instanciando objeto pelo método construtor simples
		Carro uno = new Carro();
		uno.setFabricante("Fiat");
		uno.setModelo("Mille");
		uno.setAno(2010);
		uno.setMotorLigado(false);
		uno.setVelocidade(0);
		
		//Instanciando objeto pelo método construtor completo
		Carro gol = new Carro("VW", "Gol G5", 2015, true, 70);
		
		
		//Instanciando objeto pelo método construtor personalizado
		Carro ka = new Carro("Ford", "Ka Sedan", 2019, false, 0);
		
		uno.detalhes();
		gol.detalhes();
		ka.detalhes();
		
		
	}
}

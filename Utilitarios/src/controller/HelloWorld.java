package controller;

import util.Teclado;

public class HelloWorld {

	public static void main(String[] args) {
		
		System.out.println("Olá, mundo!");
		
		String nome = Teclado.lerTexto("Qual é o seu nome?");
		System.out.println("Olá, " + nome);

	}

}

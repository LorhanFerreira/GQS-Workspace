package br.com.lorhanferreira.TesteUnitarioBasicoJUnit.controller;

import br.com.lorhanferreira.TesteUnitarioBasicoJUnit.model.Contracheque;

public class Emissao {

	public static void main(String[] args) {
		
		br.com.lorhanferreira.TesteUnitarioBasicoJUnit.model.Contracheque contracheque = Contracheque.questionario();
		contracheque.relatorio();
		
	}

}

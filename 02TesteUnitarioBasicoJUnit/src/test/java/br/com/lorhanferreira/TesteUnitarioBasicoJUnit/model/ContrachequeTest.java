package br.com.lorhanferreira.TesteUnitarioBasicoJUnit.model;

import org.junit.Assert;
import org.junit.Test;

public class ContrachequeTest {
	
	@Test
	public void realatorioTest() {
		
		//Cenário
		String nomeTest = "Manuel";
		double salarioBrutoTest = 6000.00;
		double totalDescontoTest = 1000.00;
		
		Contracheque cTest = new Contracheque(nomeTest, salarioBrutoTest, totalDescontoTest);
		
		//Ação
		cTest.relatorio();
		
		//Verificação
		Assert.assertEquals("Falha do atributo nome", nomeTest, cTest.getNome());
		Assert.assertEquals("Falha do atributo salarioBruto", salarioBrutoTest, cTest.getSalarioBruto(), 0.01);
		Assert.assertEquals("Falha do atributo totalDesconto", totalDescontoTest, cTest.getTotalDesconto(), 0.01);
		Assert.assertEquals("Falha do atributo salarioLiguido", salarioBrutoTest - totalDescontoTest, cTest.getSalarioLiquido(), 0.01);
		

	}

}

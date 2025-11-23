package test;

import model.Contracheque;

public class ContrachequeTest {

	public static void main(String[] args) {
		
		//Cenário
		String nomeTest = "Manuel";
		double salarioBrutoTest = 6000.00;
		double totalDescontoTest = 1000.00;
		
		Contracheque c1 = new Contracheque(nomeTest, salarioBrutoTest, totalDescontoTest);
		
		//Ação
		c1.relatorio();
		
		//Verificação
		System.out.println(c1.getNome().equals(nomeTest));
		System.out.println(c1.getSalarioBruto() == salarioBrutoTest);
		System.out.println(c1.getTotalDesconto() == totalDescontoTest);
		System.out.println(c1.getSalarioLiquido() == salarioBrutoTest - totalDescontoTest);

	}

}

package br.com.lorhanferreira.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

public class CarroTest {

	// Questão 4
	
	@Test
	public void testLigarMotor() {
		// cenário A - 3 variáveis locais com modelos de carro
		String modelo1 = "Uno Mille";
		String modelo2 = "Gol GTI";
		String modelo3 = "Fusca 1500";

		// cenário B - 3 objetos Carro com estados diferentes
		Carro carro1 = new Carro("Fiat", modelo1, 2010, false, 0); // Motor desligado e parado
		Carro carro2 = new Carro("Volkswagen", modelo2, 2015, true, 0); // Motor ligado e parado
		Carro carro3 = new Carro("Volkswagen", modelo3, 1978, true, 60); // Motor ligado e em movimento

		// Ação C - Exibir situação do motor no console
		System.out.println("=== Situação Inicial dos Carros ===");
		System.out.println("Carro 1: " + carro1.situacaoMotor());
		System.out.println("Carro 2: " + carro2.situacaoMotor());
		System.out.println("Carro 3: " + carro3.situacaoMotor());
		System.out.println("==================================");

		// Verificação D - Testar ligarMotor() com assertEquals
		// Teste para carro1 (motor desligado)
		assertEquals(modelo1 + " --> Motor ligado com sucesso!", carro1.ligarMotor());
		assertTrue(carro1.isMotorLigado()); // Verifica se o motor realmente ligou

		// Teste para carro2 (motor já ligado)
		assertEquals(modelo2 + " --> Motor já está ligado!", carro2.ligarMotor());

		// Teste para carro3 (em movimento)
		assertEquals(modelo3 + " --> Não pode ligar o motor em movimento!", carro3.ligarMotor());

		// Exibir situação final para verificação visual
		System.out.println("\n=== Situação Após ligarMotor() ===");
		System.out.println("Carro 1: " + carro1.situacaoMotor() + " | Velocidade: " + carro1.getVelocidade() + "km/h");
		System.out.println("Carro 2: " + carro2.situacaoMotor());
		System.out.println("Carro 3: " + carro3.situacaoMotor());
	}

	// Questão 5
	@Test
	public void testDesligarMotor() {
		// **Cenário A e B (mesmos objetos da Questão 4)**
		String modelo1 = "Uno Mille";
		String modelo2 = "Gol GTI";
		String modelo3 = "Fusca 1500";

		Carro carro1 = new Carro("Fiat", modelo1, 2010, false, 0); // Desligado/parado
		Carro carro2 = new Carro("Volkswagen", modelo2, 2015, true, 0); // Ligado/parado
		Carro carro3 = new Carro("Volkswagen", modelo3, 1978, true, 60); // Ligado/em movimento

		// **Ação C - Exibe situação no console**
		System.out.println("--- TESTE DESLIGAR MOTOR ---");
		System.out.println("1. " + carro1.situacaoMotor());
		System.out.println("2. " + carro2.situacaoMotor());
		System.out.println("3. " + carro3.situacaoMotor());

		// **Verificação D - Testes com assertEquals**
		// Carro1 (já desligado) → deve avisar "já está desligado"
		assertEquals(modelo1 + " --> Motor já está desligado!", carro1.desligarMotor());

		// Carro2 (ligado e parado) → deve desligar
		assertEquals(modelo2 + " --> Motor desligado com sucesso!", carro2.desligarMotor());

		// Carro3 (em movimento) → deve bloquear desligamento
		assertEquals(modelo3 + " --> Não pode desligar o motor em movimento!", carro3.desligarMotor());

		// (Opcional) Mostra resultado final
		System.out.println("\n--- RESULTADO FINAL ---");
		System.out.println("1. " + carro1.situacaoMotor());
		System.out.println("2. " + carro2.situacaoMotor());
		System.out.println("3. " + carro3.situacaoMotor());
	}

	// Questão 6
	@Test
	public void testAcelerar() {
		// Cenário A - 3 variáveis locais com modelos de carro
		String modelo1 = "Uno Mille";
		String modelo2 = "Gol GTI";
		String modelo3 = "Fusca 1500";

		// Cenário B - 3 objetos Carro com estados diferentes
		Carro carro1 = new Carro("Fiat", modelo1, 2010, false, 0); // Motor desligado e parado
		Carro carro2 = new Carro("Volkswagen", modelo2, 2015, true, 0); // Motor ligado e parado
		Carro carro3 = new Carro("Volkswagen", modelo3, 1978, true, 60); // Motor ligado e em movimento

		// Ação C - Exibir situação do motor no console
		System.out.println("=== Situação Inicial dos Carros ===");
		System.out.println("Carro 1: " + carro1.situacaoMotor());
		System.out.println("Carro 2: " + carro2.situacaoMotor());
		System.out.println("Carro 3: " + carro3.situacaoMotor());
		System.out.println("==================================");

		// Verificação D - Testar acelerar(20) com assertEquals
		// Carro1 (motor desligado) - Não deve acelerar
		assertEquals(modelo1 + " --> Atenção: Não é possível acelerar com o motor desligado!", carro1.acelerar(20));

		// Carro2 (motor ligado e parado) - Deve acelerar de 0 para 20
		assertEquals(modelo2 + "Acelerou!!! Velocidade atual: 20km/h", carro2.acelerar(20));

		// Carro3 (motor ligado e em movimento) - Deve acelerar de 60 para 80
		assertEquals(modelo3 + "Acelerou!!! Velocidade atual: 80km/h", carro3.acelerar(20));

		// Exibir situação final para verificação visual
		System.out.println("\n=== Situação Após acelerar(20) ===");
		System.out.println("Carro 1: " + carro1.situacaoMotor());
		System.out.println("Carro 2: " + carro2.situacaoMotor() + " | Velocidade: " + carro2.getVelocidade() + "km/h");
		System.out.println("Carro 3: " + carro3.situacaoMotor() + " | Velocidade: " + carro3.getVelocidade() + "km/h");
	}

	// Questão 7
	@Test
	public void testFrear() {
		// Cenário A - 4 variáveis locais com modelos de carro
		String modelo1 = "Uno Mille";
		String modelo2 = "Gol GTI";
		String modelo3 = "Fusca 1500";
		String modelo4 = "Corolla";

		// Cenário B - 4 objetos Carro com estados diferentes
		Carro carro1 = new Carro("Fiat", modelo1, 2010, false, 0); // Motor desligado e parado
		Carro carro2 = new Carro("Volkswagen", modelo2, 2015, true, 0); // Motor ligado e parado
		Carro carro3 = new Carro("Volkswagen", modelo3, 1978, true, 60); // Motor ligado e em movimento (60km/h)
		Carro carro4 = new Carro("Toyota", modelo4, 2020, true, 30); // Motor ligado e em movimento (30km/h)

		// Ação C - Exibir situação do motor no console
		System.out.println("=== Situação Inicial dos Carros ===");
		System.out.println("Carro 1: " + carro1.situacaoMotor());
		System.out.println("Carro 2: " + carro2.situacaoMotor());
		System.out.println("Carro 3: " + carro3.situacaoMotor());
		System.out.println("Carro 4: " + carro4.situacaoMotor());
		System.out.println("==================================");

		// Verificação D - Testar frear(40) com assertEquals
		// Carro1 (motor desligado) - Não deve frear
		assertEquals(modelo1 + " --> Atenção: Não é possível frear com o motor desligado!", carro1.frear(40));

		// Carro2 (motor ligado e parado) - Deve informar que já está parado
		assertEquals(modelo2 + " --> O carro já está parado!", carro2.frear(40));

		// Carro3 (60km/h) - Deve frear para 20km/h (60 - 40)
		assertEquals(modelo3 + " --> Frenagem realizada! Velocidade atual: 20km/h", carro3.frear(40));

		// Carro4 (30km/h) - Frenagem maior que velocidade (30 < 40)
		assertEquals(modelo4 + " --> Frenagem inválida! Valor maior que a velocidade atual.", carro4.frear(40));

		// Exibir situação final para verificação visual
		System.out.println("\n=== Situação Após frear(40) ===");
		System.out.println("Carro 1: " + carro1.situacaoMotor());
		System.out.println("Carro 2: " + carro2.situacaoMotor());
		System.out.println("Carro 3: " + carro3.situacaoMotor() + " | Velocidade: " + carro3.getVelocidade() + "km/h");
		System.out.println("Carro 4: " + carro4.situacaoMotor() + " | Velocidade: " + carro4.getVelocidade() + "km/h");
	}
}

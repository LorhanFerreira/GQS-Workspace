package controller;

import model.Aluno;

public class Cadastro {

	public static void main(String[] args) {
		
		//Criação de um objeto da classe aluno
		Aluno joao = new Aluno();
		
		//Cadastrando dados utilizando os métodos sets
		joao.setNome("João da Silva");
		joao.setTelefone("(21) 99876-5432");
		joao.setNascimento("18/08/2001");
		
		//Visualizar dados utilizando os métodos gets
		System.out.println("Nome: " + joao.getNome());
		System.out.println("Telefone: " + joao.getTelefone());
		System.out.println("Nascimento: " + joao.getNascimento());
		
		
		//Criação de um objeto utilizando um método construtor completo
		Aluno maria = new Aluno("Maria Nascimento", "(21)99679-9226)", "18/08/2001");
		System.out.println(maria);
	}

}

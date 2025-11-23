package model;

public class Aluno {

	public String nome;
	public String telefone;
	public String nascimento;
	
	
	
	
	
	@Override
	public String toString() {
		return "Aluno IMBR nome:" + nome + ", telefone:" + telefone + ", nascimento:" + nascimento;
	}

	//Método construtor simples
	public Aluno() {
		super();
	}
	
	//Método construtor completo
	public Aluno(String nome, String telefone, String nascimento) {
		super();
		this.nome = nome;
		this.telefone = telefone;
		this.nascimento = nascimento;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTelefone() {
		return telefone;
	}
	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}
	public String getNascimento() {
		return nascimento;
	}
	public void setNascimento(String nascimento) {
		this.nascimento = nascimento;
	}
	
}

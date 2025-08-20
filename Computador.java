package aula4;

public class Computador {
	
	String nome;
	String marca;
	String modelo;
	String cor;
	int ano;
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getMarca() {
		return marca;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public String getModelo() {
		return modelo;
	}
	public void setModelo(String modelo) {
		this.modelo = modelo;
	}
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public int getAno() {
		return ano;
	}
	public void setAno(int ano) {
		this.ano = ano;
	}


	public void exibirComputador() {
		
		System.out.println(nome);
		System.out.println("Marca: " + marca);
		System.out.println("Modelo: " + modelo);
		System.out.println("Cor: " + cor);
		System.out.println("Ano de fabricação: " + ano);
		System.out.println();
	}
	
	public void ligar() {
		System.out.println("O " + nome + " está ligando." );
	}
	
	public void desligar() {
		System.out.println("O " + nome + " está desligando." );
	}
	
	public void reiniciar() {
		System.out.println("O " + nome + " está reiniciando." );
	}
	
	public void bateria() {
		System.out.println("A bateria do " + nome + " está acabando." );
	}
	
	
	
	
	
	

}

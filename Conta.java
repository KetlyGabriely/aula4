package aula4;

import java.util.Scanner;

public class Conta {
	
	Scanner ler = new Scanner(System.in);
	
	int id;
	String tipo;
	double saldo;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
	public void exibirConta() {
		System.out.println("Saldo: " + saldo);
	}
	
	public void sacar() {
		System.out.println("Informe o valor do saque: ");
		double saque = ler.nextInt();
		
		if (saldo>= saque) {
			saldo -= saque;
		}
		else {
			System.out.println("Saldo insuficiente!");
		}
	}
	
	public void depositar() {
		System.out.println("Informe o valor do depósito: ");
		double deposito = ler.nextInt();
		
		saldo += deposito;

	}

}

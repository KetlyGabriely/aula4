package aula4;

public class ObjetoConta {
	public static void main(String[] args) {
		
		Conta conta1 = new Conta();
		
		conta1.setId(1);
		conta1.setTipo("Corrente");
		conta1.setSaldo(0);
		
		conta1.exibirConta();
		
		System.out.println();
		
		conta1.depositar();
		System.out.println();
		
		conta1.sacar();
		System.out.println();
		conta1.exibirConta();
	}

}

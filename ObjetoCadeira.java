package aula4;

public class ObjetoCadeira {
	public static void main(String[] args) {
		
		Cadeira cadeira1 = new Cadeira();
		
		cadeira1.setTipo("Escritório");
		cadeira1.setMaterial("Couro");
		cadeira1.setCor("Preto");
		cadeira1.setRodas(4);
		
		cadeira1.exibirCadeira();

		System.out.println();
		
		cadeira1.subir();
		cadeira1.descer();
		cadeira1.inclinar();
		cadeira1.girar();
		
	}

}

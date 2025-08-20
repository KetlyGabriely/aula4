package aula4;

public class Cadeira {
	
	String cor;
	String material;
	String tipo;
	int rodas;
	
	
	public String getCor() {
		return cor;
	}
	public void setCor(String cor) {
		this.cor = cor;
	}
	public String getMaterial() {
		return material;
	}
	public void setMaterial(String material) {
		this.material = material;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public int getRodas() {
		return rodas;
	}
	public void setRodas(int rodas) {
		this.rodas = rodas;
	}
	
	public void exibirCadeira() {
		
		System.out.println("Tipo: " + tipo);
		System.out.println("Material: " + material);
		System.out.println("Cor: " + cor);
		System.out.println("Nº de rodas: " + rodas);
	}
	
	public void girar() {
		System.out.println("A cadeira está girando.");
	}
	
	public void subir() {
		System.out.println("A cadeira está subindo.");
	}
	
	public void descer() {
		System.out.println("A cadeira está descendo.");
	}
	
	public void inclinar() {
		System.out.println("A cadeira está inclinando.");
	}

}

package aula4;

public class ObjetoComputador {
	public static void main(String[] args) {
		
		Computador monitor = new Computador();
		Computador mouse = new Computador();
		Computador teclado = new Computador();
		Computador gabinete = new Computador();
	
		
		monitor.setNome("Monitor");
		monitor.setMarca("Dell");
		monitor.setModelo("");
		monitor.setCor("Preto");
		monitor.setAno(2024);
		
		
		mouse.setNome("Mouse");
		mouse.setMarca("Dell");
		mouse.setModelo("Sem fio");
		mouse.setCor("Preto");
		mouse.setAno(2025);
		
		teclado.setNome("Teclado");
		teclado.setMarca("Redragon");
		teclado.setModelo("G915");
		teclado.setCor("Preto");
		teclado.setAno(2024);
		
		gabinete.setNome("Gabinete");
		gabinete.setMarca("Corsair");
		gabinete.setModelo("Mid-Tower");
		gabinete.setCor("Preto");
		gabinete.setAno(2020);
		
		monitor.exibirComputador();
		mouse.exibirComputador();
		teclado.exibirComputador();
		gabinete.exibirComputador();
		
		monitor.reiniciar();
		gabinete.desligar();
		monitor.ligar();
		mouse.bateria();
		
		
		
		
	}

}

package aula4;

public class ObjetoUsuario {
	
	public static void main(String[] args) {
		
		Usuario usuario1 = new Usuario();
		
		usuario1.setId(1);
		usuario1.setNome("Maria Clara");
		usuario1.setPassword(2358415);
		usuario1.setPermissao("Usuário");
		usuario1.setUsuario("maria.clara");
		
		usuario1.exibirUsuario();
		
		System.out.println();
		
		usuario1.senhaIncorreta();
		usuario1.entrar();
		usuario1.permitir();
		usuario1.sair();
		
	}

}

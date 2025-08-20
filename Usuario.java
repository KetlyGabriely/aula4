package aula4;

public class Usuario {
	
	int id;
	String nome;
	int password;
	String permissao;
	String usuario;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public int getPassword() {
		return password;
	}
	public void setPassword(int password) {
		this.password = password;
	}
	public String getPermissao() {
		return permissao;
	}
	public void setPermissao(String permissao) {
		this.permissao = permissao;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	public void exibirUsuario() {
		System.out.println("ID: " + id);
		System.out.println("Nome: " + nome);
		System.out.println("Senha: " + password);
		System.out.println("Permissão: " + permissao);
		System.out.println("Usuário: " + usuario);
	}
	
	public void entrar() {
		System.out.println(nome + " está entrando.");
	}
	
	public void sair() {
		System.out.println(nome + " está saindo.");
	}
	
	public void permitir() {
		System.out.println(nome + " não tem permissão para acessar.");
	}
		
	public void senhaIncorreta() {
		System.out.println(nome + " sua senha está incorreta. Tente novamente!");
	}
}

package aula4;

public class ObjetoFornecedor {
	public static void main(String[] args) {
		
		Fornecedor forn1 = new Fornecedor();
		
		forn1.setId(1);
		forn1.setNomeFantasia("SENAI");
		forn1.setCnpj("12.345.678/0001-91");
		forn1.setEmail("senaisp.gmail.com");
		forn1.setEndereco("Santa Rosália - 1350");
		forn1.setFone("15991234567");
		forn1.setInscricaoEstadual("123.456.789.012");
		forn1.setRazaoSocial("Serviço Nacional de Aprendizagem Industrial");
		
		forn1.exibirFornecedor();
	}

}

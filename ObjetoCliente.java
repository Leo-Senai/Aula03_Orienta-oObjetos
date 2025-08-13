package Aula03Teste;

public class ObjetoCliente {
public static void main(String[] args) {
	Cliente cliente1 =new Cliente();
	Cliente cliente2 =new Cliente();
	
	cliente1.setId(2222);
	cliente1.setNome("João");
	cliente1.setTelefone("15 992222789");
	cliente1.setCpf("45433333333-0");
	cliente1.setRg("23.4444444-x");
	
	cliente2.setId(3333);
	cliente2.setNome("Maria");
	cliente2.setTelefone("15 9927878787");
	cliente2.setCpf("454000003333-0");
	cliente2.setRg("28.55555444-x");
	
	System.out.println(cliente1.getId());
	System.out.println(cliente1.getNome());
	System.out.println(cliente1.getTelefone());
	System.out.println(cliente1.getCpf());
	System.out.println(cliente1.getRg());
	
	System.out.println();
	
	System.out.println(cliente2.getId());
	System.out.println(cliente2.getNome());
	System.out.println(cliente2.getTelefone());
	System.out.println(cliente2.getCpf());
	System.out.println(cliente2.getRg());
}
}

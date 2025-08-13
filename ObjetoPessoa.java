package Aula03Teste;

import java.util.Scanner;

public class ObjetoPessoa {
	public static void main(String[] args) {
		// DECLARANDO PESSOAS
		Pessoa pessoa1 = new Pessoa();
		Pessoa pessoa2 = new Pessoa();
		Scanner ler = new Scanner(System.in);

		// PESSOA1 SET
		System.out.println("Digite o nome : ");
		pessoa1.setNome(ler.next());
		System.out.println("Digite a idade");
		pessoa1.setIdade(ler.nextInt());
		System.out.println("Digite o endereço :");
		pessoa1.setEndereco(ler.next());
		System.out.println("Digite a profissão");
		pessoa1.setProfissao(ler.next());
		System.out.println("Digite o CPF");
		pessoa1.setCpf(ler.next());
		System.out.println("Digite o RG");
		pessoa1.setRg(ler.next());

		// PESSOA2 SET
		System.out.println("Digite o nome :");
		pessoa2.setNome(ler.next());
		System.out.println("Digite a idade :");
		pessoa2.setIdade(ler.nextInt());
		System.out.println("Digite o endereço :");
		pessoa2.setEndereco(ler.next());
		System.out.println("Digite a profissão :");
		pessoa2.setProfissao(ler.next());
		System.out.println("Digite o CPF");
		pessoa2.setCpf(ler.next());
		System.out.println("Digite o RG");
		pessoa2.setRg(ler.next());

		System.out.println();// ESPAÇO

		// MOSTAR PESSOA1 GET
		System.out.println(pessoa1.getNome());
		System.out.println(pessoa1.getIdade());
		System.out.println(pessoa1.getEndereco());
		System.out.println(pessoa1.getProfissao());
		System.out.println(pessoa1.getCpf());
		System.out.println(pessoa1.getRg());

		System.out.println();// ESPAÇO

		// MOSTAR PESSOA2 GET
		System.out.println(pessoa2.getNome());
		System.out.println(pessoa2.getIdade());
		System.out.println(pessoa2.getEndereco());
		System.out.println(pessoa2.getProfissao());
		System.out.println(pessoa2.getCpf());
		System.out.println(pessoa2.getRg());

	}
}

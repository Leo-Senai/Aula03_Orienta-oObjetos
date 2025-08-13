package Aula03Teste;

public class ObjetoAnimal {
	public static void main(String[] args) {

		Animal animal_01 = new Animal();
		Animal animal_02 = new Animal();
		Animal animal_03 = new Animal();
		Animal animal_04 = new Animal();

		animal_01.setRaca("Vaca");
		animal_01.setSexo("Femea");
		animal_01.setCor("Malhada");
		animal_01.setIdade(6);
	
		animal_02.setRaca("Cachorro");
		animal_02.setSexo("Femea");
		animal_02.setCor("Marrom");
		animal_02.setIdade(2);
	
	
		animal_03.setRaca("Coelho");
		animal_03.setSexo("Macho");
		animal_03.setCor("Branco");
		animal_03.setIdade(10);
		
		animal_04.setRaca("Galinha");
		animal_04.setSexo("Femea");
		animal_04.setCor("Branca e marrom");
		animal_04.setIdade(1);
		
		System.out.println(animal_01.getRaca());
		System.out.println(animal_01.getSexo());
		System.out.println(animal_01.getCor());
		System.out.println(animal_01.getIdade());
		
		System.out.println();
		
		System.out.println(animal_02.getRaca());
		System.out.println(animal_02.getSexo());
		System.out.println(animal_02.getCor());
		System.out.println(animal_02.getIdade());
		
		System.out.println();
		
		System.out.println(animal_03.getRaca());
		System.out.println(animal_03.getSexo());
		System.out.println(animal_03.getCor());
		System.out.println(animal_03.getIdade());
		
		System.out.println();
		
		System.out.println(animal_04.getRaca());
		System.out.println(animal_04.getSexo());
		System.out.println(animal_04.getCor());
		System.out.println(animal_04.getIdade());
	}
}

package Aula03Teste;

public class ObjetoCarro {
public static void main(String[] args) {
	
	Carro carro1 =  new Carro();
	Carro carro2 =  new Carro();
	Carro carro3 =  new Carro();
	Carro carro4 =  new Carro();
	
	carro1.setMarca("Fiat");
	carro1.setCor("Azul");
	carro1.setRodas(4);
	carro1.setVidros(1);
	

	 
	carro2.setMarca("Ford");
	carro2.setCor("Rosa");
	carro2.setRodas(4);
	carro2.setVidros(4);
	

	
	carro3.setMarca("Ferrari");
	carro3.setCor("vermelha");
	carro3.setRodas(4);
	carro3.setVidros(3);
	
	
	
	carro4.setMarca("Bugatti");
	carro4.setCor("Branca");
	carro4.setRodas(4);
	carro4.setVidros(1);
	
	
	
	System.out.println(carro1.getMarca());
	System.out.println(carro1.getCor());
	System.out.println(carro1.getRodas());
	System.out.println(carro1.getVidros());
	
	System.out.println();
	
	System.out.println(carro2.getMarca());
	System.out.println(carro2.getCor());
	System.out.println(carro2.getRodas());
	System.out.println(carro2.getVidros());
	
	System.out.println();
	
	System.out.println(carro3.getMarca());
	System.out.println(carro3.getCor());
	System.out.println(carro3.getRodas());
	System.out.println(carro3.getVidros());
	
	System.out.println();
	
	System.out.println(carro4.getMarca());
	System.out.println(carro4.getCor());
	System.out.println(carro4.getRodas());
	System.out.println(carro4.getVidros());
}
}

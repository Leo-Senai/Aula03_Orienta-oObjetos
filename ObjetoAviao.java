package Aula03Teste;

public class ObjetoAviao {
public static void main(String[] args) {
	Aviao aviao1 = new Aviao();
	Aviao aviao2 = new Aviao();
	Aviao aviao3 = new Aviao();
	Aviao aviao4 = new Aviao();
	
	aviao1.setMarca("Azul");
	aviao1.setTamanho("Grande");
	aviao1.setLugares(122);
	aviao1.setCor("Azul e branco");
	
	aviao2.setMarca("Gol");
	aviao2.setTamanho("Grande");
	aviao2.setLugares(200);
	aviao2.setCor("Branco e laranja");
	
	aviao3.setMarca("latam");
	aviao3.setTamanho("pequeno");
	aviao3.setLugares(15);
	aviao3.setCor("Azul e laranja");
	
	aviao4.setMarca("Tam");
	aviao4.setTamanho("Grande");
	aviao4.setLugares(250);
	aviao4.setCor("Branco com detalhes vermelhos");
	
	
	System.out.println(aviao1.getMarca());
	System.out.println(aviao1.getTamanho());
	System.out.println(aviao1.getLugares());
	System.out.println(aviao1.getCor());
	
	System.out.println();
	
	System.out.println(aviao2.getMarca());
	System.out.println(aviao2.getTamanho());
	System.out.println(aviao2.getLugares());
	System.out.println(aviao2.getCor());
	
	System.out.println();
	
	System.out.println(aviao3.getMarca());
	System.out.println(aviao3.getTamanho());
	System.out.println(aviao3.getLugares());
	System.out.println(aviao3.getCor());
	
	System.out.println();
	
	System.out.println(aviao4.getMarca());
	System.out.println(aviao4.getTamanho());
	System.out.println(aviao4.getLugares());
	System.out.println(aviao4.getCor());
	
	
}
}

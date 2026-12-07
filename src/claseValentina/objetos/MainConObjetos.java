package claseValentina.objetos;

public class MainConObjetos {

	public static void main(String[] args) {
		Perro coffee = new Perro();

		coffee.setColor("marroncito");
		coffee.setRaza("callejero");
		coffee.setEdad(6);
		coffee.setDieta("carnivoro");

		
		Perro tita = new Perro(4, "omnívoro", 0, "mini snauser", "blanco");
		
		System.out.println("color: " + coffee.getColor());
		coffee.ladrar();
		
		Lobo lobito = new Lobo();
		
		lobito.setColor("gris");
		lobito.setEdad(10);
		
		lobito.aullar();
		
		
		
	}
}

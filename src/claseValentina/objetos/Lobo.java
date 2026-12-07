package claseValentina.objetos;

public class Lobo extends Canino {
	
	public Lobo() {
		super();
	}
	
	public Lobo(int patas, String dieta, int edad, String raza, String color) {
		super(patas, dieta, edad, raza, color);
	}
	
	public void aullar() {
		System.out.println("auuuu auuuu");
	}
}

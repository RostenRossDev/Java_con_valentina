package claseValentina.objetos;


//En java no existe la herencia MULTIPLE, solo se puede heredar de UNA clase.
public class Perro extends Canino {
	
	private String duenio;
	
	public Perro() {
		super();
	}
	
	public Perro(int patas, String dieta, int edad, String raza, String color) {
		super(patas, dieta, edad, raza, color);
	}
	

	public void ladrar() {
		System.out.println("guau guau");
	}
	
}

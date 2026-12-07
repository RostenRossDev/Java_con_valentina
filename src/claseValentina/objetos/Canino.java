package claseValentina.objetos;

public class Canino {

	private int patas;
	private String dieta;
	private int edad;
	private String raza;
	private String color;
	
	public Canino() {
		
	}
	
	public Canino(int patas, String dieta, int edad, String raza, String color) {
		this.patas = patas;
		this.dieta = dieta;
		this.edad = edad;
		this.raza = raza;
		this.color = color;
	}
	
	public void comer() {
		System.out.println("comiendo...");
	}
	
	
	public int getPatas() {
		return patas;
	}
	public void setPatas(int patas) {
		this.patas = patas;
	}
	public String getDieta() {
		return dieta;
	}
	public void setDieta(String dieta) {
		this.dieta = dieta;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public String getRaza() {
		return raza;
	}
	public void setRaza(String raza) {
		this.raza = raza;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
}

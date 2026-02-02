package FCF;

import java.util.ArrayList;

public class Estudiante {

	private String nombre;
	private String apellidos;
	private String fechaNacimiento;
	private ArrayList <Asignatura> asignatura;
	
	public Estudiante(String nombre, String apellidos, String fechaNacimiento, ArrayList<Asignatura> asignatura) {
		super();
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.fechaNacimiento = fechaNacimiento;
		this.asignatura = asignatura;
	}



	public void matricula(String nombreAsig, int nota, int curso) {
		
	}
}

package Entidades;

public class Estudiantes {
	private String Nombre;
	private String Apellido;
	private String Carrera;
	private int Semestre;
	private long Matricula;
	private double Promedio;
	
	public Estudiantes() {
		
	}

	public Estudiantes(String nombre, String apellido, String carrera, int semestre, long matricula, double promedio) {
		super();
		Nombre = nombre;
		Apellido = apellido;
		Carrera = carrera;
		Semestre = semestre;
		Matricula = matricula;
		Promedio = promedio;
	}

	public Estudiantes(String nombre) {
		// TODO Auto-generated constructor stub
		this.Nombre = nombre;
	}

	public String getNombre() {
		return Nombre;
	}

	public void setNombre(String nombre) {
		Nombre = nombre;
	}

	public String getApellido() {
		return Apellido;
	}

	public void setApellido(String apellido) {
		Apellido = apellido;
	}

	public String getCarrera() {
		return Carrera;
	}

	public void setCarrera(String carrera) {
		Carrera = carrera;
	}

	public int getSemestre() {
		return Semestre;
	}

	public void setSemestre(int semestre) {
		Semestre = semestre;
	}

	public long getMatricula() {
		return Matricula;
	}

	public void setMatricula(long matricula) {
		Matricula = matricula;
	}

	public double getPromedio() {
		return Promedio;
	}

	public void setPromedio(double promedio) {
		Promedio = promedio;
	}

	@Override
	public String toString() {
		return "Estudiante [Nombre=" + Nombre + ", Apellido=" + Apellido + ", Carrera=" + Carrera + ", Semestre="
				+ Semestre + ", Matricula=" + Matricula + ", Promedio=" + Promedio + "]\n";
	}
	
}

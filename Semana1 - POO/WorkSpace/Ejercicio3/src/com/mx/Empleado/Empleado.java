package com.mx.Empleado;

public class Empleado {
	private String Nombre; //clave: 
	private String Apellido;
	private int edad;
	private long Contacto;
	private String Puesto;
	private String Area;
	private double Sueldo;
	
	public Empleado() {
		
	}
	

	public Empleado(String nombre, String apellido, int edad, long contacto, String puesto, String area,
			double sueldo) {
		super();
		Nombre = nombre;
		Apellido = apellido;
		this.edad = edad;
		Contacto = contacto;
		Puesto = puesto;
		Area = area;
		Sueldo = sueldo;
	}



	public Empleado(String nombre) {
		// TODO Auto-generated constructor stub
		this.Nombre = nombre;
	}


	@Override
	public String toString() {
		return "Empleado [Nombre=" + Nombre + ", Apellido=" + Apellido + ", edad=" + edad + ", Contacto=" + Contacto
				+ ", Puesto=" + Puesto + ", Area=" + Area + ", Sueldo=" + Sueldo + "]\n";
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

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public long getContacto() {
		return Contacto;
	}

	public void setContacto(long contacto) {
		Contacto = contacto;
	}

	public String getPuesto() {
		return Puesto;
	}

	public void setPuesto(String puesto) {
		Puesto = puesto;
	}

	public String getArea() {
		return Area;
	}

	public void setArea(String area) {
		Area = area;
	}

	public double getSueldo() {
		return Sueldo;
	}

	public void setSueldo(double sueldo) {
		Sueldo = sueldo;
	}
	
}

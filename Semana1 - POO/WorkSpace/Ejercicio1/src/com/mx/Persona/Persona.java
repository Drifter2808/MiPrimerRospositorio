package com.mx.Persona;

public class Persona {
	//declaracion de atributos: son las variables que representan el estado del objeto: 
	private String nombre;
	private String apellido;
	private int edad;
	private String nacionalidad;
	
	//declaracion de los metodos: son las funciones que describen el comportamiento de los objetos 
	// constructo por defecto(default) o conocido como vacio: inicializa el objeto
	
	public Persona() {
		
	}
	
	//constructor parametrizado; inicializa el objeto  de los parametros(Atributos) especificos
	public Persona(String nombre,String apellido, int edad, String nacionalidad) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.edad = edad;
		this.nacionalidad = nacionalidad;
	}
	
	//metodos Get y Set: en algun momento yo voy a querer acceder a los atrbitos, pero al ser declarados en private no se puede acceder desde otra clase
	//Get: Permite obtener el valor del atributo
	
	public String getNombre() {
		return nombre;
	}
	//Set: permite modificar el valor del atributo con validaciones
	//void: es un tipo de valor de retorno pero no devuelve ningun valor
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public String getNacionalidad() {
		return nacionalidad;
	}
	public void setNacionalidad(String nacionalidad) {
		this.nacionalidad = nacionalidad;
	}
	//metodo toString: va a convertir mis atributos en legibles para que puedan ser impresos en consola
	
	public String toString() {
		return "Persona [nombre = " + nombre + ", apellido=" + apellido + ", edad = "+ edad + ", nacionalidad = "+ nacionalidad
				+ "]\n";
	}
}

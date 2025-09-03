package com.mx.Empleado;
import java.util.HashMap;


public class Implementacion implements IMetodos {
 /*Sintaxis del hashMap 
  * hashMap<key, value> hash = new hashMap<key, Value>();
  * hashMap --> es una libreria de java.util 
  * keyDataType --> clase contenedora del dato primitivo de la  CLAVE
  * ValueDataType --> el nombre de la clase 
  * nombre(hash) --> asignado por el programador
  * new --> palabra reservada para invocar al constructor
  */
	
	HashMap<String, Empleado> hash = new HashMap<String, Empleado>();
	

	@Override
	public void guardar(Empleado empleado) {
		hash.put(empleado.getNombre(), empleado);
	}

	@Override
	public Empleado buscar(Empleado empleado) {
		// TODO Auto-generated method stub
		return hash.get(empleado.getNombre());
	}

	@Override
	public void editar(Empleado empleado) {
		hash.replace(empleado.getNombre(), empleado);
	}

	@Override
	public void eliminar(Empleado empleado) {
		hash.remove(empleado.getNombre());
		
	}

	@Override
	public void mostrar() {
		System.out.println(hash);
		
	}
	
	//metodo personalizado contar
	public void contar() {
		System.out.println("El HashMap contiene: "+ hash.size() + " empleados");
		
	}

}

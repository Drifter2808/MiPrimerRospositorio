package com.mx.Estudiante;

import java.util.HashMap;

public class Implementacion implements IMetodos{
	
	HashMap<String, Estudiante> hash = new HashMap<String, Estudiante>();

	@Override
	public void guardar(Estudiante estudiante) {
		hash.put(estudiante.getNombre(), estudiante);
		
	}

	@Override
	public Estudiante buscar(Estudiante estudiante) {
		// TODO Auto-generated method stub
		return hash.get(estudiante.getNombre());
	}

	@Override
	public void editar(Estudiante estudiante) {
		// TODO Auto-generated method stub
		hash.remove(estudiante.getNombre());
	}

	@Override
	public void eliminar(Estudiante estudiante) {
		// TODO Auto-generated method stub
		hash.remove(estudiante.getNombre());
	}

	@Override
	public void mostrar() {
		System.out.println(hash);
	}

	public void contar() {
		System.out.println("El HashMap Contiene: "+ hash.size() + " estudiantes");
	}
}

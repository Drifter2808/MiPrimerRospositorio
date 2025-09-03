package com.mx.Estudiante;

public interface IMetodos {
	public void guardar(Estudiante empleado);
	public Estudiante buscar(Estudiante empleado);
	public void editar(Estudiante empleado);
	public void eliminar(Estudiante empleado);
	public void mostrar();
}

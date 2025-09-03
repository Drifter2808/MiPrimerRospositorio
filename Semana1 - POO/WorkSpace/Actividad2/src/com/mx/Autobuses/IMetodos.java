package com.mx.Autobuses;


public interface IMetodos {
	public void guardar(Autobus bus);
	public void editar(int indice, Autobus bus);
	public void mostrar();
	public void eliminar(int indice);
	public Autobus buscar(int indice);
}

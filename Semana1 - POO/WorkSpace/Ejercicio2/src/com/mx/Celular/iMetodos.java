package com.mx.Celular;
//Una interace es como una plantilla, que nos ayuda para la construccion de otras clases
public interface iMetodos {
	//las interfaces solo pueden tener metodos abstractors
	public void guardar(Celular celular);
	public void editar(int indice, Celular celular);
	public void mostrar();
	public void eliminar(int indice);
	public Celular buscar(int indice);
	
}

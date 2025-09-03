package com.mx.Autobuses;
import java.util.*;


public class Implementacion implements IMetodos{

	List<Autobus> lista = new ArrayList<Autobus>();
	
	@Override
	public void guardar(Autobus bus) {
		// TODO Auto-generated method stub
		lista.add(bus);
	}

	@Override
	public void editar(int indice, Autobus bus) {
		// TODO Auto-generated method stub
		lista.set(indice, bus);
	}

	@Override
	public void mostrar() {
		// TODO Auto-generated method stub
		System.out.println(lista);
	}

	@Override
	public void eliminar(int indice) {
		lista.remove(indice);
	}

	@Override
	public Autobus buscar(int indice) {
		// TODO Auto-generated method stub
		return lista.get(indice);
	}
	
	public void contar() {
		int contador = lista.size();
		System.out.println("La lista contiene: "+ contador + " Autobuses");
	}
	
	public void buscarPorMarca(String buscar) {
	    boolean encontrado = false;
	    for (Autobus c : lista) {
	        if (c.getMarca().equalsIgnoreCase(buscar)) {
	            System.out.println("Encontrado: " + c);
	            encontrado = true;
	        }
	    }
	    if (!encontrado) {
	        System.out.println("No se encontró ningún autobús con la marca: " + buscar);
	    }
	}
	
	public void eliminarPorMarca(String eliminar) {
	    boolean eliminado = false;
	    Iterator<Autobus> it = lista.iterator();
	    while (it.hasNext()) {
	        Autobus c = it.next();
	        if (c.getMarca().equalsIgnoreCase(eliminar)) {
	            it.remove();
	            System.out.println("Autobús eliminado: " + c);
	            eliminado = true;
	        }
	    }
	    if (!eliminado) {
	        System.out.println("No se encontró ningún autobús con la marca: " + eliminar);
	    }
	}
}

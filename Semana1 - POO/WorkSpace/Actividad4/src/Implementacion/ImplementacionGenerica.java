package Implementacion;

import java.util.ArrayList;

public class ImplementacionGenerica {
	// Declaración de la lista
    protected ArrayList<Object> lista = new ArrayList<>();

    // Guardar un objeto en la lista
    public void guardar(Object value) {
        lista.add(value);
    }

    // Editar: reemplaza el objeto en la posición dada
    public void editar(int index, Object value) {
        if (index >= 0 && index < lista.size()) {
            lista.set(index, value);
        } else {
            System.out.println("Índice fuera de rango, no se puede editar.");
        }
    }

    // Eliminar:
    public void eliminar(int index) {
        if (index >= 0 && index < lista.size()) {
            lista.remove(index);
        } else {
            System.out.println("Índice fuera de rango, no se puede eliminar.");
        }
    }

    // Buscar: 
    public Object buscar(int index) {
    	if (index >= 0 && index < lista.size()) {
            return lista.get(index);
        }
        return null;
    }

    // Mostrar todos los elementos
    public void Mostrar() {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
        } else {
            for (int i = 0; i < lista.size(); i++) {
                System.out.println("Índice " + i + ": " + lista.get(i));
            }
        }
    }
}

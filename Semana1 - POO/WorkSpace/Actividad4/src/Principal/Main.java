package Principal;

import java.util.Scanner;
import Entidades.Autobus;
import Implementacion.ImplementacionAutobuses;

public class Main {
	public static void main(String[] args) {
		Autobus a0 = new Autobus("Volvo", "9800", 50, "Blanco");
        Autobus a1 = new Autobus("Mercedes-Benz", "MBO 1421", 40, "Azul");
        Autobus a2 = new Autobus("Scania", "Irizar i8", 55, "Rojo");
        Autobus a3 = new Autobus("Dina", "Linner G", 45, "Amarillo");
        Autobus a4 = new Autobus("International", "4700", 35, "Verde");
        
        Autobus au = null;
        Scanner sc = new Scanner(System.in);
        ImplementacionAutobuses imp = new ImplementacionAutobuses();
        
        imp.guardar(a0);
		imp.guardar(a1);
		imp.guardar(a2);
		imp.guardar(a3);
		imp.guardar(a4);
		

		// Mostrar
        imp.Mostrar();
        
        // Buscar 
        au = (Autobus) imp.buscar(1);
        System.out.println("Buscada en índice: " + au);
        
        // Editar 
        Autobus cEditada = new Autobus("FUTURA", "Irizar", 55, "Rojo");
        imp.editar(1, cEditada);
        imp.Mostrar();
        
        // Eliminar 
        imp.eliminar(3);
        imp.Mostrar();
        
        // Contar
        imp.contar();
	}
}

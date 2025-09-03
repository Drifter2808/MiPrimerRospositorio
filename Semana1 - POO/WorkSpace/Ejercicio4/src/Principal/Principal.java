package Principal;

import Entidades.Computadora;
import Implementacion.ImplementacionCompu;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Computadora c1 = new Computadora(3512, "DELL" ,"INTEL CORE I7 12TH",16,"500 GB","NEGRO");
		Computadora c2 = new Computadora(1234,"HP","AMD RYZEN 3",8,"1 TB","AZUL");
		Computadora c3 = new Computadora(6541, "ASUS","CELEROM",4,"256 GB","BLANCA");
		
		//OBJETO AUXILIAR
		Computadora compu = null;
		
		//implementacion
		ImplementacionCompu impC = new ImplementacionCompu();
		
		impC.guardar(c1.getSku(), c1);
		impC.guardar(c2.getSku(),c2);
		impC.guardar(c3.getSku(),c3);
		
		impC.Mostrar();
		
		//buscar casteo:cambioo de datos
		compu = (Computadora) impC.buscar(c1.getSku());
		System.out.println(compu);
		
		//eliminar
		impC.eliminar(c1.getSku());
		impC.Mostrar();
		
		//contar
		impC.contar();
		
		/*van a realizar el uso de la lcase Object con una lista generica (no se usara el hashMap)
		 * van a realizar la replicacion del ejercicio con 3 entidades  diefrentes, ocupando una lista en lugar de hashmap
		 * para las pruebas cada entidad debera tener por lo menos 3 instancias y deben de llevar todas sus respectivas pruebas
		 * agregar a la lista, mostrar, editar, eliminar contar
		 * 
		 */
		
	}

}

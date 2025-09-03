package com.mx.Empleado;

public class Principal {
	public static void main(String[] args) {
		
		//instancia
		Empleado e0 = new Empleado("Jesus","Diaz",30,234781728,"Auxiliar Administrativo","Finanzas",6500.80);
		Empleado e1 = new Empleado("jorge", "contreas", 25, 238123478, "Programador", "TI", 7500.00);
		Empleado e2 = new Empleado("Pepe","Blanco",25,23811998,"CEO","Redes",8920.80);
		Empleado e3 = new Empleado("Cesar", "Martinez", 24, 551978773, "Programador Jr.", "Desarrollo", 7999.99);
		Empleado e4 = new Empleado("Sergio","Covarrubias",38, 65632478,"Auxiliar.comtable","finanzas",8500.90);
		
		Empleado emp = null;
		
		//Implementacion 
		Implementacion imp = new Implementacion();
		
		//guardar
		imp.guardar(e0);
		imp.guardar(e1);
		imp.guardar(e2);
		imp.guardar(e3);
		imp.guardar(e4);
		
		//Mostrar
		imp.mostrar();
		
		//buscar
		emp = new Empleado("jorge");
		emp = imp.buscar(emp);
		System.out.println("Informiacion completa: "+ emp);
		
		//editar
		emp = new Empleado("Pepe");
		emp = imp.buscar(emp);
		emp.setPuesto("Barrendero");
		emp.setSueldo(12000);
		imp.editar(emp);
		System.out.println("Informacion editada "+ emp);
		
		//eliminar
		emp = new Empleado("Jesus");
		emp = imp.buscar(emp);
		imp.eliminar(emp);
		System.out.println("Lista actualizada");
		imp.mostrar();
		
		//contar
		
		imp.contar();
		//actividad realizar la replicacion  del ejercicio con un objeto diferente
		
	}
}

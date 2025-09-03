package com.mx.Estudiante;

public class Main {
	public static void main(String[] args) {
		Estudiante e0 = new Estudiante("Jose", "Blanco", "Ing.Sistemas", 8, 201871276, 8.3);
		Estudiante e1 = new Estudiante("Jaqueline", "Bonilla", "Ing.Sistemas", 10, 201671245, 9.2);
		Estudiante e2 = new Estudiante("Mauricio", "Juarez", "Ing.Electrico", 9, 201554654, 10);
		Estudiante e3 = new Estudiante("Antonio", "Acosta", "Ing.Civil",5, 202134276, 8);
		Estudiante e4 = new Estudiante("Aurora", "Quintero", "Ing.Energia-Renobable", 8, 201871276, 9.3);
		Estudiante e5 = new Estudiante("Aidee", "Vargas", "LIC. Administracion", 9, 202271276, 9.5);
		
		Estudiante emp = null;
		
		Implementacion imp = new Implementacion();
		
		imp.guardar(e0);
		imp.guardar(e1);
		imp.guardar(e2);
		imp.guardar(e3);
		imp.guardar(e4);
		imp.guardar(e5);
		
		imp.mostrar();
		
		emp = new Estudiante("Aurora");
		emp = imp.buscar(emp);
		System.out.println("Infomracion Completa: "+ emp);
		
		//editar
		emp = new Estudiante("Jose");
		emp = imp.buscar(emp);
		emp.setCarrera("Ing.Mecatronica");
		emp.setSemestre(9);
		imp.editar(emp);
		System.out.println("Informacion editada");
		
		//eliminar
		emp = new Estudiante("Aurora");
		emp  = imp.buscar(emp);
		imp.eliminar(emp);
		System.out.println("Lista Actualizada");
		imp.mostrar();
		
		imp.contar();
	}
}

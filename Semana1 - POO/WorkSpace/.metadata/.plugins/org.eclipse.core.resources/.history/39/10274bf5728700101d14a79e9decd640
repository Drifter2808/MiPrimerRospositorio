package com.mx.Persona;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//respetar el camelclase, es la forma de escribir en java donde, las mayusculas hacen la separacion de las palabras, apellidos. paterno
//la clases no pueden ser creadas en plural y deben de inicar con mayusculas

public class Principal {
	//metodos que hacen que compile el programa
	public static void main(String[] args ) {
		
		//instanciar los objetos(crear el objeto con los metodos delcarados en mi clase Persona
		//se manda a llamar a la clase para darle el valor de esa clase a una variable (objeto)
		//utilizo la palabra reservada new, que mande a traer a mi constructor
		
		
		Persona gente1 = new Persona("Raul", " Jimenez", 23, "Mexicana");
		Persona gente2 = new Persona("Eduardo", "Blanco", 25 , "Mexicana");
		Persona gente3 = new Persona("Jorge", "Hernandez", 25, "Mexicana");
		Persona gente4 = new Persona("Carlos", "Jaramillo", 24, "Mexicana");
		Persona gente5 = new Persona("Takio", "Sanchez", 31, "Mexicana");
		Persona gente6= new Persona("sergio", "covarrubias", 33, "mexicano");
		
		//crear una lista para almacenar esos objetos
		//lista: es una estructura de datos que permite almacenar objetos de manera ordenada y dinamica
		//List<Persona> lista = new Arraylist<Persona>();
		//List: es la interfaz que viene de java.util <...> se le conoce como operacion diamante
		// = y new palabre reservado que manda a traer al constructor, y Arraylist, es el arreglo que voy a utilizar
		
		List<Persona> lista = new ArrayList<Persona>();
		
		lista.add(gente1);
		lista.add(gente2);
		lista.add(gente3);
		lista.add(gente4);
		lista.add(gente5);
		lista.add(gente6);
		
//		//Mostrar lo que tiene la lista
//		
//		System.out.println(lista);
//		
//		//Crear un Auxiliar
//		Persona persona = null;
//		//busqueda de un objeto por indice
//		persona = lista.get(0);
//		System.out.println(persona);
//		
//		//Editar un objeto
//		persona = lista.get(2);
//		persona.setNombre("Mariana");
//		persona.setEdad(45);
//		System.out.println(persona);
//		
//		//eliminar un objeto de la lista
//		lista.remove(0);
//		System.out.println("Lista actualizada\n"+ lista);
//		
//		//contar elementos en la lista
//		System.out.println("Existen: " + lista.size() + " personas registradas");
//		
//		//limpiar la lista
//		
//		lista.clear();
//		
//		//validar si la lista esta vacia
//		if(lista.isEmpty()) {
//			System.out.println("Lista esta vacia");
//		}else {
//			System.out.println("Esta es la lista\n" + lista);
//		}
		Persona pers = null;
		
		//creacion de un menu interactivo para manipular la informacion desde consola
		Scanner scan = null; //se utiliza para ller la entrada de un usuario;
		
		int menuPrincipal = 0, menuSecundario= 0, indice = 0;
		
		//los menus: son variables que van a almacenar opciones
		//indice va a simular el indice de un objeto
		
		//Variable locales
		String nombre, apellido, nacionalidad;
		int edad;
		
		//inicio de mi menu interactivo
		//uso  del ciclo do-while:_ en ja2va es una
		
		do {
			System.out.println("\t M E N U");
			System.out.println("1.- AGREGAR UN NUEVO REGISTRO");
			System.out.println("2.- MOSTRAR LA LISTA");
			System.out.println("3.- EDITAR");
			System.out.println("4.- BUSCAR UN ELEMENTO EN LA LISTA");
			System.out.println("5.- ELIMINAR UN ELEMENTO");
			System.out.println("6.- CONTAR TODOS LOS ELEMENTOS");
			System.out.println("7.- SALIR DEL MENU");
			System.out.println("***ELIGE UNA OPCION DENTRO DEL MENU***");
			
			scan = new Scanner(System.in);
			menuPrincipal = scan.nextInt();
			
			//metodo swich o metodo case: es una estructura de control de flujo que permite ejecutar diferentes bloques
			// de codigo basado enb el valor de la expresion, tambien es conocido como metodo case porque dentro de un
			//switch se utiliza diferentes case para manejar los diferentes casos de una posible expresion
			switch(menuPrincipal) {
					case 1: 
						
						System.out.println("\t AGREGAR UN NUEVO REGISTRO");
						System.out.println("Ingrese el Nombre de la persona");
						scan = new Scanner(System.in);
						nombre = scan.nextLine();
						
						System.out.println("Ingrese el Apellido de la persona");
						scan = new Scanner(System.in);
						apellido = scan.nextLine();
						
						System.out.println("Ingrese la Edad de la persona");
						scan = new Scanner(System.in);
						edad = scan.nextInt();
						scan.nextLine();//limpieza de buffer
						
						System.out.println("Ingrese la nacionalidad de la persona");
						scan = new Scanner(System.in);
						nacionalidad = scan.nextLine();
						
						pers = new Persona(nombre, apellido, edad, nacionalidad);
						//guardar
						lista.add(pers);
						System.out.println("El registro se guardo con exito");
						
						break;// indica que se rompe el primer case
						
						
					case 2:
						System.out.println("\t MOSTRAR LA LISTA");
						System.out.println("La informacion de la lista es:\n"+ lista);
						
						break;
						
					case 3:
						System.out.println("\t Editar");
						System.out.println("Ingrese el indice para editar");
						scan = new Scanner(System.in);
						indice = scan.nextInt();
						
						pers = lista.get(indice);
						do {
							System.out.println("1.- EDITAR NOMBRE");
							System.out.println("2.- EDITAR APELLIDO");
							System.out.println("3.- EDITAR EDAD");
							System.out.println("4.- EDITAR NACIONALIDAD");
							System.out.println("5.- REGRESAR EL MENU PRINCIPAL");
							System.out.println("Elige una opcion valida en el menu: ");
							scan = new Scanner(System.in);
							menuSecundario = scan.nextInt();
							
							switch(menuSecundario) {
								case 1:
									System.out.println("Ingrese el nuevo Nombre: ");
									scan = new Scanner(System.in);
									nombre = scan.nextLine();
									pers.setNombre(nombre);
									lista.set(indice, pers);
									System.out.println("Se edito correctamente");
									break;
									
								case 2:
									System.out.println("Ingrese el nuevo Apellido: ");
									scan = new Scanner(System.in);
									apellido = scan.nextLine();
									pers.setApellido(apellido);
									lista.set(indice, pers);
									System.out.println("Se edito correctamente");
									break;	
								
								case 3:
									System.out.println("Ingrese la nueva Edad: ");
									scan = new Scanner(System.in);
									edad = scan.nextInt();
									pers.setEdad(edad);
									lista.set(indice, pers);
									System.out.println("Se edito correctamente");
									break;
									
								case 4:
									System.out.println("Ingrese la nueva Nacionalidad: ");
									scan = new Scanner(System.in);
									nacionalidad = scan.nextLine();
									pers.setNacionalidad(nacionalidad);
									lista.set(indice, pers);
									System.out.println("Se edito correctamente");
									break;
									
								case 5:
									System.out.println("Saliendo del menu");
									break;
									default:
										System.out.println("Opcion Invalida... Intenta con un indice dentro del menu");
										break;
							}//Cierra el metodo swithc secundario
							
							
						}while(menuSecundario != 5);
						
						break;
						
					case 4: 
						System.out.println("BUSCAR UN ELEMENTO EN LA LISTA");
						System.out.print("¿Cual es el indice a buscar?" );
						scan = new Scanner(System.in);
						indice = scan.nextInt();
						pers = lista.get(indice);
						System.out.println("elemento encontrado: "+ pers);
						break;
					case 5: 
						System.out.println("ELIMINAR UN ELEMENTO");
						System.out.println("¿Que desea eliminar? ");
						scan = new Scanner(System.in);
						indice = scan.nextInt();
						lista.remove(indice);
						System.out.println("Elemento eliminado\nLista Actualizada"+ lista);
						break;
					case 6: 
						System.out.println("CONTAR LOS ELEMENTOS DE LA LISTA");
						System.out.println("Existen: "+lista.size()+" Personas Registradas");
						break;
					
					case 7: 
						System.out.println("Saliendo del menu, ¡HASTA LUEGO!");
						break;
						default:
							System.out.println("Opcion invalida... intente de nuevo");
							break; 
			}
			
		}while(menuPrincipal !=7);
	}
}

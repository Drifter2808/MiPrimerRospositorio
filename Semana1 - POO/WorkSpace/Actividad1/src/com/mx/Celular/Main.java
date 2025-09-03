package com.mx.Celular;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Celular cel = new Celular("Samsung", "S21", 2021, 8999);
		Celular ce2 = new Celular("Motorola", "Edge", 2023, 6574);
		Celular ce3 = new Celular("LG", " G ", 2019, 4000);
		Celular ce4 = new Celular("Honor", "x6s", 2022, 9870);
		Celular ce5 = new Celular("Infinix", "note", 2024, 3800);
		Celular ce6 = new Celular("Poco", "lite", 2021, 5700);
		
		List<Celular> lista = new ArrayList<Celular>();
		
		lista.add(cel);
		lista.add(ce2);
		lista.add(ce3);
		lista.add(ce4);
		lista.add(ce5);
		lista.add(ce6);
		
		
		Celular celu = null;
		Scanner scan = null;
		
		int mp = 0, ms = 0, indice = 0;
		
		String marca, modelo, marcaEditar;
		int precio, anio;
		
		
		do {
			System.out.println("\t M E N U");
			System.out.println("1.- AGREGAR UN NUEVO CELULAR");
			System.out.println("2.- MOSTRAR LA LISTA");
			System.out.println("3.- EDITAR");
			System.out.println("4.- BUSCAR UN ELEMENTO EN LA LISTA");
			System.out.println("5.- ELIMINAR UN ELEMENTO");
			System.out.println("6.- CONTAR TODOS LOS ELEMENTOS");
			System.out.println("7.- BORRAR TODOS LOS DATOS");
			System.out.println("8.- SALIR");
			System.out.println("***ELIGE UNA OPCION DENTRO DEL MENU***");
			scan = new Scanner(System.in);
			mp = scan.nextInt();
			
			switch(mp) {
				case 1:
					
					System.out.println("\t AGREGAR UN NUEVO CELULAR");
					
					
					System.out.print("Ingrese la Marca: ");
					scan = new Scanner(System.in);
					marca = scan.nextLine();
					
					boolean existe = false;
                    for (Celular c : lista) {
                        if (c.getMarca().equalsIgnoreCase(marca)) {
                            existe = true;
                            break;
                        }
                    }
                    if (existe) {
                        System.out.println("Ya existe un celular con esa marca, no se puede duplicar.");
                        break;
                    }
					
					System.out.print("Ingrese el Modelo: ");
					scan = new Scanner(System.in);
					modelo = scan.nextLine();
					
					System.out.print("Ingrese el año: ");
					scan = new Scanner(System.in);
					anio = scan.nextInt();
					scan.nextLine();//limpieza de buffer
					
					System.out.print("Ingrese el precio: ");
					scan = new Scanner(System.in);
					precio = scan.nextInt();
					
					cel = new Celular(marca, modelo, anio, precio);
					lista.add(cel);
					System.out.println("El registro se guardo con exito");
					
					break;
				case 2:
					System.out.println("\t MOSTRAR LA LISTA");
					System.out.println("La informacion de la lista es:\n"+ lista);
					
					break;
				case 3:
					System.out.println("\t Editar");
					System.out.println("Ingrese el indice para editar");
					scan = new Scanner(System.in);
					indice = scan.nextInt();
					
					celu = lista.get(indice);
					do {
					System.out.println("\t EDICION");
					System.out.println("1.- EDITAR MARCA");
					System.out.println("2.- EDITAR MODELO");
					System.out.println("3.- EDITAR AÑO");
					System.out.println("4.- EDITAR PRECIO");
					System.out.println("5.- REGRESAR EL MENU PRINCIPAL");
					System.out.println("Elige una opcion valida en el menu: ");
					scan = new Scanner(System.in);
					ms = scan.nextInt();
					
					switch(ms) {
						case 1:
							System.out.println("INGRESE LA MARCA: ");
							scan = new Scanner(System.in);
							marca = scan.nextLine();
							celu.setMarca(marca);
							lista.set(indice, celu);
							System.out.println("Se edito correctamente");
							break;
						case 2:
							System.out.println("INGRESE EL MODELO: ");
							scan = new Scanner(System.in);
							marca = scan.nextLine();
							celu.setMarca(marca);
							lista.set(indice, celu);
							System.out.println("Se edito correctamente");
							break;
							
						case 3:
							System.out.println("INGRESE EL AÑO: ");
							scan = new Scanner(System.in);
							anio = scan.nextInt();
							celu.setAnio(anio);
							lista.set(indice, celu);
							System.out.println("Se edito correctamente");
							break;
						
						case 4:
							System.out.println("INGRESE EL PRECIO: ");
							scan = new Scanner(System.in);
							precio = scan.nextInt();
							celu.setPrecio(precio);
							lista.set(indice, celu);
							System.out.println("Se edito correctamente");
							break;
							
						case 5:
							System.out.println("Saliendo del menu");
							break;
							default:
								System.out.println("Opcion Invalida... Intenta con un indice dentro del menu");
								break;	
					}
					
					}while(ms!=5);
					
					break;
				case 4:
					System.out.print("Ingrese la marca a buscar: ");
					scan = new Scanner(System.in);
                    String buscar = scan.nextLine().trim();
                    boolean encontrado = false;
                    for (Celular c : lista) {
                        if (c.getMarca().equalsIgnoreCase(buscar)) {
                            System.out.println("Encontrado: " + c);
                            encontrado = true;
                        }
                    }
                    if (!encontrado) {
                        System.out.println("No se encontró ningún celular con esa marca.");
                    }
                    break;

				case 5:
					System.out.print("Ingrese la marca del celular a eliminar: ");
					scan = new Scanner(System.in);
                    String eliminarMarca = scan.nextLine().trim();
                    Celular eliminar = null;

                    for (Celular c : lista) {
                        if (c.getMarca().equalsIgnoreCase(eliminarMarca)) {
                            eliminar = c;
                            break;
                        }
                    }

                    if (eliminar != null) {
                        lista.remove(eliminar);
                        System.out.println("Se eliminó: " + eliminar);
                    } else {
                        System.out.println("No se puede eliminar: el elemento no existe en la lista.");
                    }
                    break;

				case 6: 
					System.out.println("Total de elementos: " + lista.size());
                    break;
                
				case 7: 
					if (lista.isEmpty()) {
                        System.out.println("La lista ya está vacía.");
                    } else {
                        lista.clear();
                        System.out.println("Se borraron todos los datos.");
                    }
                    break;
                    
				case 8:
					System.out.println("Saliendo...");
                    break;
				default:
                    System.out.println("Opción inválida.");
			}
			
			
			
		}while(mp != 8);
		
		
	}
}

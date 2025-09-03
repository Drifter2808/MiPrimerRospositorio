package com.mx.Autobuses;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;




public class Main {
	public static void main(String[] args ) {
		Autobus a0 = new Autobus("Volvo", "9800", 50, "Blanco");
        Autobus a1 = new Autobus("Mercedes-Benz", "MBO 1421", 40, "Azul");
        Autobus a2 = new Autobus("Scania", "Irizar i8", 55, "Rojo");
        Autobus a3 = new Autobus("Dina", "Linner G", 45, "Amarillo");
        Autobus a4 = new Autobus("International", "4700", 35, "Verde");
        
        Autobus au = null;
        Scanner sc = new Scanner(System.in);
        Implementacion imp = new Implementacion();
        
                
        imp.guardar(a0);
		imp.guardar(a1);
		imp.guardar(a2);
		imp.guardar(a3);
		imp.guardar(a4);
		
//		imp.mostrar();
//		
//		a = imp.buscar(0);
//		System.out.println(a);
//		
//		a = imp.buscar(1);
//		a.setColor("Morado");
//		imp.editar(1, a);
//		imp.mostrar();
//		
//		imp.eliminar(0);
//		imp.mostrar();
//		
//		imp.contar();
		
		Scanner datos = new Scanner(System.in);
		int mp=0,ms=0,indice=0;
		//vartiables locales
		String marca,modelo,color;
		int capacidad;

		do {
			System.out.println("\n======= MENÚ AUTOBUSES =======");
            System.out.println("1. Alta");
            System.out.println("2. Mostrar");
            System.out.println("3. Editar");
            System.out.println("4. Eliminar por atributo");
            System.out.println("5. Buscar por atributo");
            System.out.println("6. Contar");
            System.out.println("7. Salir");
            System.out.print("Elige una opción: ");
            mp = sc.nextInt();
            sc.nextLine(); // limpiar buffer
            try {
            	switch (mp) {
                case 1: // ALTA
                	System.out.println("<<<<<<<<<< A L T A >>>>>>>>");
					System.out.println("Llena los siguientes datos sobre el celular");
                       
					System.out.print("Marca: ");
					marca = datos.nextLine();
					
					System.out.print("Modelo: ");
					modelo = datos.nextLine();
					
					System.out.println("Capacidad: ");
					capacidad = datos.nextInt();
					datos.nextLine();
					
					System.out.print("Color: ");
					color = datos.nextLine();
					datos.nextLine();
					
					boolean existe = false;
                    for (Autobus a : imp.lista) {
                        if (a.getMarca().equalsIgnoreCase(marca)) {
                            existe = true;
                            break;
                        }
                    }
                    if (existe) {
                        System.out.println("Ese autobús ya existe.");
                    } else {
                        imp.guardar(new Autobus(marca, modelo, capacidad, color));
                        System.out.println("Autobús agregado correctamente.");
                    }
					
					//a = new Autobus(marca,modelo,capacidad,color);
					
                    break;

                case 2: // MOSTRAR
                	System.out.println("<<<<<<<<< M O S T R A R >>>>>>>>>");
					if(imp.lista.size()>0){
						imp.mostrar();
						
					}else {
						System.out.println("No hay registros en la lista");
					}
					break;

                case 3: // EDITAR
                	System.out.println("<<<<<<<<<< E D I T A R >>>>>>>>>>");
					impimirdatos(imp);
					if(imp.lista.size()>0) {
						System.out.println("Indique el indice que desea editar: ");
						indice = datos.nextInt();
						datos.nextLine();
						
						if(indice >=0 && indice < imp.lista.size()) {
							do {
								System.out.println("Menu de edicion");
								System.out.println("1.- EDITAR MARCA");
								System.out.println("2.- EDITAR MODELO");
								System.out.println("3.- EDITAR CAPACIDAD");
								System.out.println("4.- EDITAR COLOR");
								System.out.println("5.- REGRESAR EL MENU PRINCIPAL/SALIR");
								System.out.println("Elige una opcion valida en el menu: ");
								
								ms = datos.nextInt();
								datos.nextLine();
								au = imp.buscar(indice);
								
								switch(ms) {
									case 1:
										System.out.print("Ingrese la nueva marca: ");
										marca = datos.nextLine();
										au.setMarca(marca);
										break;
									case 2:
										System.out.print("Ingrese el nuevo modelo: ");
										modelo = datos.nextLine();
										au.setModelo(modelo);
										break;
									case 3:
										System.out.print("Ingrese la nueva capacidad: ");
										capacidad = datos.nextInt();
										au.setCapacidadPasajeros(capacidad);
										break;
									case 4:
										System.out.print("Ingrese el nuevo Color: ");
										color = datos.nextLine();
										au.setColor(color);
										break;
									case 5:
										System.out.println("Regresando al menu principal");
										break;
									default:
										System.out.println("Indice fuera de rango, intente de nuevo");
										break;
								}
									System.out.println("Registro Exitoso");
							}while(ms !=5);
						}else {
							System.out.println("Indice fuera de rango, pruebe con uno dentro del listado");
						}
					}
                    break;

                case 4: // ELIMINAR POR ATRIBUTO
                	System.out.println("Ingrese la marca del autobús a eliminar: ");
                    String eliminar = datos.nextLine().trim();
                    imp.eliminarPorMarca(eliminar);
                    break;

                case 5: // BUSCAR POR ATRIBUTO
                	System.out.println("Ingrese la marca del autobús a buscar: ");
                    String buscar = datos.nextLine().trim();
                    imp.buscarPorMarca(buscar);
                    
                    break;

                case 6: // CONTAR
                	System.out.println("<<<<<<<<<< C O N T A R >>>>>>>>>>");
					imp.contar();
					break;

                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida, intenta de nuevo.");
            }
            	
            }catch(InputMismatchException e ) {
				System.out.println("Entrada invalida, por favor ingrese un numero");
				datos.nextLine();
			}
		}while(mp!=7);
		
	}
		private static void impimirdatos(Implementacion imp) {
			// TODO Auto-generated method stub
				System.out.println("---CELULARES REGISTRADOS---");
				if(imp.lista.size()>0) {
					for(int i = 0; i< imp.lista.size(); i++) {
						System.out.println("El Autobus["+i+"] de la marca: "+imp.lista.get(i).getMarca());
					}
				}else {
					System.out.println("No hay Autobuses registrados");
				}
		}
}

package com.mx.Celular;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		//Instanciar
		
		
		Celular cel2 = new Celular("Infinix","Note35","Negro",631330890,"Mediatek",4050);
		Celular cel = new Celular("Huawei", "P40", "GRIS", 52144561, "octacore", 2300);
		Celular cel1 = new Celular("Xiaomi", "Redmi Note 14", "Blanco", 5623124, "Snapdragon", 7500);
		Celular cell3 = new Celular("Xiaomi", "Redmi Note 11", "gris", 557894321, "octacore", 7200);
		Celular cel5 = new Celular("Motorola","Motog8s","Blanco",27189209,"Octacore",4323);
		
		Celular celu = null;
		
		Implementacion imp = new Implementacion();
		
		imp.guardar(cel);
		imp.guardar(cel1);
		imp.guardar(cel2);
		imp.guardar(cell3);
		imp.guardar(cel5);
		
//		imp.mostrar();//mostrar
//		
//		//buscar
//		celu = imp.buscar(0);
//		System.out.println(celu);
//		
//		//eliminar
//		celu = imp.buscar(1);
//		celu.setColor("Amazul");
//		imp.editar(1, celu);
//		imp.mostrar();
//		
//		imp.eliminar(0);
//		imp.mostrar();
//		
//		//metodo personalizado
//		imp.contar();
		
		Scanner datos = new Scanner(System.in);
		int mp=0,ms=0,indice=0;
		//vartiables locales
		String marca,modelo,color,procesador;
		int imei,precio;
		
		do {
			System.out.println("\t M E N U");
			System.out.println("1.- ALTA");
			System.out.println("2.- BUSCAR");
			System.out.println("3.- EDITAR");
			System.out.println("4.- ELIMINAR");  
			System.out.println("5.- MOSTRAR");
			System.out.println("6.- CONTAR");
			System.out.println("7.- SALIR");
			System.out.println("----ELIGE UNA OPCION DENTRO DEL MENU----");
			//trycatch es para evitar que el programa se detenga cuando el usuario introduzca un caracter no numerico
			try {
				mp=datos.nextInt();
				datos.nextLine();
				
				switch(mp) {
				case 1:
						System.out.println("<<<<<<<<<< A L T A >>>>>>>>");
						System.out.println("Llena los siguientes daos sobre el celular");
						
						System.out.print("Marca: ");
						marca = datos.nextLine();
						
						System.out.print("Modelo: ");
						modelo = datos.nextLine();
						
						System.out.print("Color: ");
						color = datos.nextLine();
						
						System.out.println("IMEI: ");
						imei = datos.nextInt();
						datos.nextLine();
						
						System.out.print("Procesador: ");
						procesador = datos.nextLine();
						datos.nextLine();
						
						System.out.print("Precio: ");
						precio = datos.nextInt();
						datos.nextLine();
						
						celu = new Celular(marca,modelo,color,imei,procesador, precio);
						imp.guardar(celu);
						
						
					break;
				case 2:
					System.out.println("<<<<<<<<<< B U S C A R >>>>>>>>>>");
					impimirdatos(imp);
					if(imp.lista.size()>0) {
						System.out.println("Indica el indice para mostrar la informacion");
						indice = datos.nextInt();
						datos.nextLine();
						
						if(indice >= 0 && indice  < imp.lista.size()) {
							celu = imp.buscar(indice);
							System.out.println("Esta es la informacion completa del celular: "+celu);
						}else {
							System.out.println("Indice fuera del rango, intenta con uno dentro de la lista");
						}
					}
					break;
					
				case 3:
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
								System.out.println("3.- EDITAR COLOR");
								System.out.println("4.- EDITAR IMEI");
								System.out.println("5.- EDITAR PROCESADOR");
								System.out.println("6.- EDITAR PRECIO");
								System.out.println("7.- REGRESAR EL MENU PRINCIPAL/SALIR");
								System.out.println("Elige una opcion valida en el menu: ");
								
								ms = datos.nextInt();
								datos.nextLine();
								celu = imp.buscar(indice);
								
								switch(ms) {
									case 1:
										System.out.print("Ingrese la nueva marca: ");
										marca = datos.nextLine();
										celu.setMarca(marca);
										break;
									case 2:
										System.out.print("Ingrese el nuevo modelo: ");
										modelo = datos.nextLine();
										celu.setModelo(modelo);
										break;
									case 3:
										System.out.print("Ingrese el nuevo Color: ");
										color = datos.nextLine();
										celu.setColor(color);
										break;
									case 4:
										System.out.print("Ingrese el nuemo IMEI: ");
										imei = datos.nextInt();
										celu.setImei(imei);
										break;
									case 5:
										System.out.print("Ingrese el nuevo procesador: ");
										procesador = datos.nextLine();
										celu.setProcesador(procesador);
										break;
									case 6:
										System.out.print("Ingrese el nuevo precio: ");
										precio = datos.nextInt();
										celu.setPrecios(precio);
										break;
									case 7:
										System.out.println("Regresando al menu principalk");
										break;
										default:
											System.out.println("Indice fuera de rango, intente de nuevo");
											break;
								}
									System.out.println("Registro Exitoso");
							}while(ms !=7);
						}else {
							System.out.println("Indice fuera de rango, pruebe con uno dentro del listado");
						}
					}
					
					break;
				case 4:
						System.out.println("<<<<<<<<<< E L I M I N A R >>>>>>>>>>");
						impimirdatos(imp);
						if(imp.lista.size()>0) {
							System.out.println("Indique que desea eliminar");
							indice = datos.nextInt();
							datos.nextLine();
							if(indice >=0 && indice < imp.lista.size()) {
								imp.eliminar(indice);
							}else {
								System.out.println("Indice esta fuera de rango");
							}
						}
					break;
				case 5:
						System.out.println("<<<<<<<<< M O S T R A R >>>>>>>>>");
						if(imp.lista.size()>0){
							imp.mostrar();
							
						}else {
							System.out.println("No hay registros en la lista");
						}
					break;
				case 6: 
						System.out.println("<<<<<<<<<< C O N T A R >>>>>>>>>>");
						imp.contar();
						break;
				case 7: 
						System.out.println("Slaiendo del menu, vuelva pronto!");
						break;
						default:
							System.out.println("Indice fuera de rango, intente con un numero dentro delmenu");
						break;
				}
			}catch(InputMismatchException e ) {
				System.out.println("Entrada invalida, por favor ingrese un numero");
				datos.nextLine();
			}
			
		}while(mp!=7);
	}//finaliza el metodo main
//mi metodo estatico necesita estar relacioado con el clase
	private static void impimirdatos(Implementacion imp) {
		// TODO Auto-generated method stub
			System.out.println("---CELULARES REGISTRADOS---");
			if(imp.lista.size()>0) {
				for(int i = 0; i< imp.lista.size(); i++) {
					System.out.println("El celular["+i+"] de la marca: "+imp.lista.get(i).getMarca());
				}
			}else {
				System.out.println("No hay celulares registrados");
			}
	}

}//finaliza mi clase

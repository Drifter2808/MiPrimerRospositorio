package main

import "fmt"

func main() {

	//declaracion de variables explicita:
	var nombre string = "Eduardo"
	var edad int = 26
	//declaracion de variable inferida
	var puesto = "Desarrollador"
	var sueldo float32 = 26000
	//declaracion de variable corta
	ubicacion := "Ciudad de México"
	modalidad := "Remoto"
	activo := true

	fmt.Println("Hola mundo")
	fmt.Println("Nombre:", nombre)
	fmt.Println("Edad:", edad)
	fmt.Println("Puesto:", puesto)
	fmt.Println("Sueldo:", sueldo)
	fmt.Println("Ubicacion:", ubicacion)
	fmt.Println("Modalidad:", modalidad)
	fmt.Println("Activo:", activo)
}

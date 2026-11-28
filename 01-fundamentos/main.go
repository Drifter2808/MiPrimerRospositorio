package main

import "fmt"

func calcularQuincena(sueldo float32) float32 {
	return sueldo / 2
}
func calcularSueldoAnual(sueldo float32) float32 {
	return sueldo * 12
}
func calcularAumento(sueldo float32) float32 {
	return sueldo * 1.10
}
func calcularNuevoSueldo(sueldo float32) float32 {
	return (sueldo * 1.10)
}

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

	quincena := calcularQuincena(sueldo)
	anual := calcularSueldoAnual(sueldo)
	aumento := calcularAumento(sueldo)
	nuevoSueldo := calcularNuevoSueldo(sueldo)

	fmt.Println("Sueldo Quincenal: ", quincena)
	fmt.Println("Sueldo Anual: ", anual)
	fmt.Println("Sueldo con aumento del 10%: ", aumento)
	fmt.Println("Nuevo Sueldo: ", nuevoSueldo)
}

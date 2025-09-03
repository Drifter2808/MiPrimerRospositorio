package Implementacion;
//la palabra reservada "extends" para traer los metodos que tengo declarados en la implementacionGenerica
//hace que yo pueda utilizar tanto los metodos como los atributos de la superclass que estoy refiriendo
public class ImplementacionCompu extends ImplementacionGenerica{
	
	//metodo personailiado contar
	public void contar() {
		System.out.println("Existen "+hash.size() + " computadoras registradas"); 
	}
}

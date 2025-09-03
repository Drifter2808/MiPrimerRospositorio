package Principal;
//voy a utilizar mi clase object: es la clase raiz de todas las clases
//se usa un HashMap con una lista por ejemplo HashMap<Object, object> estamos indicando que tanto
//la clave como el valor pueden ser de cualquier tipo de dato
public interface IMetodos{
	public void guardar(Object key, Object value);
	public void editar(Object key, Object value);
	public void eliminar(Object key);
	public Object buscar(Object key);
	public void Mostrar();
	
	
}

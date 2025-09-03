package Implementacion;

import java.util.HashMap;

import Principal.IMetodos;

public class ImplementacionGenerica  implements IMetodos{

	//declaracion 
	protected HashMap<Object, Object> hash = new HashMap<Object, Object>();
	
	
	public void guardar(Object key, Object value) {
		hash.put(key,value);
	}

	
	public void editar(Object key, Object value) {
		hash.replace(key, value);
		
	}

	public void eliminar(Object key) {
		// TODO Auto-generated method stub
		hash.remove(key);
	}

	@Override
	public Object buscar(Object key) {
		// TODO Auto-generated method stub
		return hash.get(key);
	}

	@Override
	public void Mostrar() {
		// TODO Auto-generated method stub
		System.out.println(hash);
	}

}

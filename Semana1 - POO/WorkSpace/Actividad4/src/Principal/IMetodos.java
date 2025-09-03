package Principal;

public interface IMetodos {
	public void guardar(Object value);
    public void editar(int index, Object value);
    public void eliminar(int index);
    public Object buscar(int index);
    public void Mostrar();
}

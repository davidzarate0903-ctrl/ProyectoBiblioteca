package Interface;

import java.util.List;

import Dominio.Libros;

public interface Metodos {
	
	//Guardar
	public void guardar(Libros libro);
	
	//Mostrar
	public List<Libros> mostrar();
	
	//Buscar
	public Libros buscar (int indice);
	
	//Editar
	public void editar (int indice, Libros libro);
	
	//Eliminar
	public void eliminar(int indice);

}

package Interface;

import java.util.List;

import Dominio.Libros;

public interface Metodos2 {
	
	public Libros buscarTitulo (String titulo);
	
	public List<Libros> buscarGenero (String genero);
	
	public void editarTitulo (Libros libro);
	
	public void eliminarTitulo(String titulo);
	
}

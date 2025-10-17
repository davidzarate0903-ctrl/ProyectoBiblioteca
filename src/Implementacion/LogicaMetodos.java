package Implementacion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import Dominio.Libros;
import Interface.Metodos;
import Interface.Metodos2;

public class LogicaMetodos implements Metodos, Metodos2{
	
	boolean bandera = false;
	
	//Lista
	List<Libros> lista = new ArrayList<Libros>();
	
	//Validar que el titulo no se repita
	@Override
	public void guardar(Libros libro) {
		
		// TODO Auto-generated method stub
		boolean bandera = false;
		for(Libros l: lista) {
			
			if(l.getTitulo().equals(libro.getTitulo())) {
				
				System.out.println("Ya existe un registro con ese nombre");
				bandera = true;
				break;
			}
			
			
			
		} 
		
		if (!bandera ) {
			
			lista.add(libro);
			System.out.println("Se agrego el libro correctamente");
			
		}
		
	}

	@Override
	public List<Libros> mostrar() {
		
		// TODO Auto-generated method stub
		return lista;
	}

	@Override
	public Libros buscar(int indice) {
		
		// TODO Auto-generated method stub
		return lista.get(indice);
	}

	@Override
	public void editar(int indice, Libros libro) {
		
		// TODO Auto-generated method stub
		lista.set(indice, libro);
	}

	@Override
	public void eliminar(int indice) {
		
		// TODO Auto-generated method stub
		lista.remove(indice);
		
	}

	//METODOS 2
	
	@Override
	public Libros buscarTitulo(String titulo) {
		
		// TODO Auto-generated method stub
		for (Libros l : lista) {
			if(l.getTitulo().equalsIgnoreCase(titulo)) {
				return l;
			}
		}
		return null;
	}
	
	/* Forma en la que el instructor lo resuelve
	   
	La diferencia entre "equals" y "equalsIsIgnoreCase" es que el equals normal pide que sea exactamente igual 
	mientras que el IgnoreCase solo ocupa que las letras sean iguales, sin importar las mayusculas o minusculas
	 
	 @Override
	public Libros buscarTitulo(String titulo) {
		
		// TODO Auto-generated method stub
		for(Libros l: lista) {
		
			if(l.getTitulo().equals(titulo)) {
			
				return l;
			
			}
		
		}
		
		return null;
	}
	 
	 */

	@Override
	public List<Libros> buscarGenero(String genero) {
		
		// TODO Auto-generated method stub
		List<Libros>librosEncontrados = new ArrayList<Libros>();
		
		for (Libros l : lista) {
			
			if(l.getGenero().equalsIgnoreCase(genero)) {
				librosEncontrados.add(l);
			}
			
		}
		
		return librosEncontrados;
	}

	@Override
	public void editarTitulo(Libros libro) {
		
		// TODO Auto-generated method stub
		
		for(int i = 0; i < lista.size(); i++) {
			
			if(lista.get(i).getTitulo().equals(libro.getTitulo())) {
				
				lista.set(i, libro);
				System.out.println("Se a editado correctamente");
				break;
				
			}
			
		}
		
	}

	@Override
	public void eliminarTitulo(String titulo) {
		// TODO Auto-generated method stub

		boolean bandera = false;
		
		for(Libros l : lista){
			
			if(l.getTitulo().equals(titulo)) {
				
				lista.remove(l);
				System.out.println("Se elimino correctamente");
				bandera = true;
				break;
			}
			
		} if (!bandera) {
			
			System.out.println("No existe ese registro");
			
		}
		
	}	

}

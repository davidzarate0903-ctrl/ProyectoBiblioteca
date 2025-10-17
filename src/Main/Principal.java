package Main;

import java.time.LocalDate;
import java.util.Scanner;

import Dominio.Libros;
import Implementacion.LogicaMetodos;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner lectura = null;
		
		String titulo;
		String genero;
		float precio;
		LocalDate fechaEdicion;
		int menuPrinc, indice;
		boolean bandera = false;
		
		Libros libro;
		
		LogicaMetodos imp = new LogicaMetodos();
		
		do {
			
			System.out.println("1---Alta");
			System.out.println("2---Mostrar");
			System.out.println("3---Buscar");
			System.out.println("4---Editar");
			System.out.println("5---Eliminar");
			System.out.println("6---Buscar por titulo");
			System.out.println("7---Buscar por genero");
			System.out.println("8---Editar el precio buscando el titulo");
			System.out.println("9---Eliminar buscando por titulo");
			System.out.println("10---Salir");
			
			lectura = new Scanner(System.in);
			menuPrinc = lectura.nextInt();
			
			switch (menuPrinc) {
			case 1:
				try {
					
					System.out.println("Ingresa el nombre del titulo");
					lectura = new Scanner(System.in);
					titulo = lectura.nextLine();
					
					System.out.println("Ingresa el genero del titulo");
					lectura = new Scanner(System.in);
					genero = lectura.nextLine();
					
					System.out.println("Ingresa el precio del titulo");
					lectura = new Scanner(System.in);
					precio = lectura.nextFloat();
					
					System.out.println("Ingresa la fecha de edicion del titulo");
					lectura = new Scanner(System.in);
					String fechaIngresada = lectura.nextLine();
					//Polimorfismo puro "Casteo"
					fechaEdicion = LocalDate.parse(fechaIngresada);
					
					//Crear objeto
					libro = new Libros(titulo, genero, precio, fechaEdicion);
					//Guardar
					imp.guardar(libro);
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("Error al guardar " + e.getMessage());
				}
				
				break;
			case 2:
				System.out.println(imp.mostrar());
				break;
			case 3:
				
					try {
						
						System.out.println("Ingresa el indice que deseas buscar");
						lectura = new Scanner(System.in);
						indice = lectura.nextInt();
						
						libro = imp.buscar(indice);
						System.out.println(libro);
						
					} catch (Exception e) {
						// TODO: handle exception
						System.out.println("No existe un registro con ese indice");
					}
				
				break;
			case 4:
				
				try {
					
					//Buscar
					System.out.println("Ingresa el indice que deseas buscar");
					lectura = new Scanner(System.in);
					indice = lectura.nextInt();
					
					libro = imp.buscar(indice);
					System.out.println(libro);
					
					//editar
					System.out.println("Ingresa el nuevo genero");
					lectura = new Scanner(System.in);
					genero = lectura.nextLine();
					
					//Actualizar
					libro.setGenero(genero);
					imp.editar(indice, libro);
					System.out.println("Se edito correctamente");
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("No existe un registro con ese indice");
				}
				
				break;
			case 5:
				
				try {
					
					System.out.println("Ingresa el indice a eliminar");
					lectura = new Scanner(System.in);
					indice = lectura.nextInt();
					
					imp.eliminar(indice);
					System.out.println("Se elimino correctamente");
					
				} catch (Exception e) {
					// TODO: handle exception
					System.out.println("No existe ese registro");
				}
				
				break;
			case 6:
	
				try {
					
					System.out.println("Ingresa el titulo que deseas buscar");
					lectura = new Scanner(System.in);
					titulo = lectura.nextLine();
					libro = imp.buscarTitulo(titulo);
				
					if(libro != null) {
						
						System.out.println("El libro que buscas es: " + libro);
						
					} else {
						
						System.out.println("No se encuentra un libro con ese titulo");
						
					}
				
				} catch (Exception e) {
					
					// TODO: handle exception
					System.out.println("No existe ese registro");
				}	
				
				break;
			case 7:
				
				try {
					
					System.out.println("Ingresa el genero de libro que quieres buscar");
					lectura = new Scanner(System.in);
					genero = lectura.nextLine();
				
					if(imp.buscarGenero(genero).size() > 0) {
					
						System.out.println("El genero que buscas es: " + imp.buscarGenero(genero));
					
					} else {
					
						System.out.println("No se encuentra un libro con ese titulo");
					
					}
					
				}catch(Exception e) {
					
					// TODO: handle exception
					System.out.println("No existe ese registro");
					
				}
				
				break;
			case 8:
				
				try {
					
					System.out.println("Ingrese el titulo a editar");
					lectura = new Scanner(System.in);
					titulo = lectura.nextLine();
					libro = imp.buscarTitulo(titulo);
					
					if(libro != null) {
						
						System.out.println("Ingresa el nuevo precio");
						lectura = new Scanner(System.in);
						precio = lectura.nextFloat();
						
						libro.setPrecio(precio);
						
						imp.editarTitulo(libro);
						
					}
				
				}catch(Exception e) {
					
					// TODO: handle exception
					System.out.println("No existe ese registro");
					
				}
				
				break;
			case 9:
				
				System.out.println("Ingrese el titulo a eliminar");
				lectura = new Scanner(System.in);
				titulo = lectura.nextLine();
				
				imp.eliminarTitulo(titulo);
				
				break;
			case 10:
				
				break;
			}	
			
		}while (menuPrinc < 10);

	}

}

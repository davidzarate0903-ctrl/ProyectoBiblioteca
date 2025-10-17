package Dominio;

import java.time.LocalDate;

public class Libros {
	
	//Variables
	private String titulo;
	private String genero;
	private float precio;
	private LocalDate fechaEdicion;
	
	//Constructor
	public Libros(String titulo, String genero, float precio, LocalDate fechaEdicion) {
		this.titulo = titulo;
		this.genero = genero;
		this.precio = precio;
		this.fechaEdicion = fechaEdicion;
	}

	//Cadena
	@Override
	public String toString() {
		return "Libros [titulo=" + titulo + ", genero=" + genero + ", precio=" + precio + ", fechaEdicion="
				+ fechaEdicion + "]";
	}

	
	//Encapsulamiento
	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public float getPrecio() {
		return precio;
	}

	public void setPrecio(float precio) {
		this.precio = precio;
	}

	public LocalDate getFechaEdicion() {
		return fechaEdicion;
	}

	public void setFechaEdicion(LocalDate fechaEdicion) {
		this.fechaEdicion = fechaEdicion;
	}
	
}

package com.clases;

public class ProductoElectrodomestico {
	
	// atributos 
	
	
	private String nombre;
	private double precio;
	private int cantidadDisponible;
	
	//constructores
	
	
	public ProductoElectrodomestico(String nombre, double precio, int cantidadDisponible){
		this.nombre = nombre;
		this.precio = precio;
		this.cantidadDisponible = cantidadDisponible;
	}
	
	
	//sobrecarga
	
	public ProductoElectrodomestico(String nombre, double precio) {
		this(nombre, precio, 0);
	}
	
	
	//getters y setters
	
	public String getNombre() {
		return nombre;
	}
	
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	
	
	public double getPrecio() {
		return precio;
	}
	
	public void setPrecio(Double precio) {
		this.precio = precio;
	}
	
	
	public int getCantidadDisponible() {
		return cantidadDisponible;
	}
	
	public void setCantidadDisponible(int cantidadDisponible) {
		this.cantidadDisponible = cantidadDisponible;
	}
	
	
	
	//mostrar info
	
	
	public void mostrarInformacion() {
		System.out.println("Nombre: " + nombre + "Precio: " + precio + "Cantidad Disponible: " + cantidadDisponible );
	}
	

}

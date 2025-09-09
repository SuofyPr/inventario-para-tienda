package com.clases;

public class Televisor extends ProductoElectrodomestico {
	
	//atributos
	
	private int tamañoPantalla;
	private String resolucion;
	
	//constructor
	
	public Televisor (String nombre, double precio, int cantidadDisponible, int tamañoPantalla, String resolucion) {
		super(nombre, precio, cantidadDisponible);
		this.tamañoPantalla = tamañoPantalla;
		this.resolucion = resolucion;
		
	}
	
	 // getters y setters
	
    public int getTamañoPantalla() {
        return tamañoPantalla;
    }

    public void setTamañoPantalla(int tamañoPantalla) {
        this.tamañoPantalla = tamañoPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    // sobreescribir
    
    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tamaño de pantalla: " + tamañoPantalla);
        System.out.println("Resolución: " + resolucion);
    }
	
	
	

}

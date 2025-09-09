package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
	
	
	 private ArrayList<ProductoElectrodomestico> listaDeProductos;

	 
	    // Constructor
	 
	    public TiendaElectronica() {
	        listaDeProductos = new ArrayList<>();
	    }

	    
	    
	    // agregar un producto al inventario
	    
	    public void agregarProducto(ProductoElectrodomestico producto) {
	        listaDeProductos.add(producto);
	        System.out.println("Producto agregado: " + producto.getNombre());
	    }

	    
	    // muestra los productos disponibles
	    
	    
	    public void mostrarProductos() {
	        System.out.println("Productos en inventario");
	        for (ProductoElectrodomestico producto : listaDeProductos) {
	            producto.mostrarInformacion();
	            System.out.println("---°----°---°---°----");
	        }
	    }

	    
	    // busca un producto por nombre
	    
	    
	    public ProductoElectrodomestico buscarProducto(String nombre) {
	        for (ProductoElectrodomestico producto : listaDeProductos) {
	            if (producto.getNombre().equalsIgnoreCase(nombre)) {
	                return producto;
	            }
	        }
	        return null;
	    }
	    
	    

	    // realiza una venta
	    
	    
	    public void venderProducto(String nombre) {
	        ProductoElectrodomestico producto = buscarProducto(nombre);
	        if (producto != null) {
	            if (producto.getCantidadDisponible() > 0) {
	                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
	                System.out.println("Venta realizada: " + producto.getNombre());
	            } else {
	                System.out.println("Producto agotado: " + producto.getNombre());
	            }
	        } else {
	            System.out.println("Producto no encontrado: " + nombre);
	        }
	    }
	}
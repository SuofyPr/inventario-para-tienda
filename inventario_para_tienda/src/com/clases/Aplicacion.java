package com.clases;

public class Aplicacion {
	
    public static void main(String[] args) {
      
    	
        TiendaElectronica tienda = new TiendaElectronica();

        
        // productos creadoss
        
        Televisor tv1 = new Televisor("Samsung Smart TV", 550000, 3, 55, "4K");
        Televisor tv2 = new Televisor("LG TV", 750000, 2, 65, "4K");
        ComputadoraPortatil comp1 = new ComputadoraPortatil("Laptop Gamer", 1200000, 1, "Dell", 16, "SN123456");
        ComputadoraPortatil comp2 = new ComputadoraPortatil("Laptop Oficina", 800000, 4, "HP", 8, "SN654321");

        
        
        // nuevo producto agregado
        
        
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(comp1);
        tienda.agregarProducto(comp2);

        System.out.println("----Inventario---");
        tienda.mostrarProductos();

        // ventas
        
        
        System.out.println("----Ventas---");
        
        tienda.venderProducto("Samsung Smart TV");
        tienda.venderProducto("Samsung Smart TV"); 
        tienda.venderProducto("Samsung Smart TV"); 
        tienda.venderProducto("Samsung Smart TV"); 

        tienda.venderProducto("Laptop Gamer");     
        tienda.venderProducto("Laptop Gamer");     
        tienda.venderProducto("LG TV");     

        
        // muestra inventario actualizado
        
        
        System.out.println("----Inventario actualizado--- ");
        tienda.mostrarProductos();
    }
}
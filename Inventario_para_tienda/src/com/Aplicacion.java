package com;

import com.clases.ComputadoraPortatil;
import com.clases.TiendaElectronica;
import com.clases.Televisor;

public class Aplicacion {
    public static void main(String[] args) {
        TiendaElectronica tienda = new TiendaElectronica();

      
        Televisor tv1 = new Televisor("Samsung Smart TV", 500000, 3, 55, "4K");
        Televisor tv2 = new Televisor("LG OLED", 800000, 2, 65, "8K");

        ComputadoraPortatil laptop1 = new ComputadoraPortatil("Laptop Gamer", 1200000, 5, "Asus", 16, "SN12345");
        ComputadoraPortatil laptop2 = new ComputadoraPortatil("Ultrabook", 950000, 1, "Dell", 8, "SN67890");

    
        tienda.agregarProducto(tv1);
        tienda.agregarProducto(tv2);
        tienda.agregarProducto(laptop1);
        tienda.agregarProducto(laptop2);

        
        tienda.mostrarProductos();

   
        tienda.realizarVenta("Samsung Smart TV");
        tienda.realizarVenta("Ultrabook");
        tienda.realizarVenta("Ultrabook"); 

        tienda.mostrarProductos();
    }
}

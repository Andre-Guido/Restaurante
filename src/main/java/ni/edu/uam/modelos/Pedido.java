package ni.edu.uam.modelos;

import javax.swing.*;
import java.awt.*;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class Pedido {
    private String estado;
    private ArrayList<Producto> productos;
    public Pedido(){this.productos=new ArrayList();}

    public void agregarProducto(Producto productos){
        this.productos.add(productos);
    }

    public String cambiarEstado(String estado){
        if (this.estado.toUpperCase().equals("EN PREPARACION")){
            JOptionPane.showMessageDialog(null, "Pedido en preparación.");
        }
        else{
            JOptionPane.showMessageDialog(null, "Pedido finalizado.");
        }
        return estado;
    }
}

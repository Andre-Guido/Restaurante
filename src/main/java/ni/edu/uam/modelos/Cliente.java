package ni.edu.uam.modelos;

import javax.swing.*;

public class Cliente {
    private String nombreCliente;

    public Cliente() {
    }

    public Cliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("Cliente{");
        sb.append("nombreCliente='").append(nombreCliente).append('\'');
        sb.append('}');
        return sb.toString();
    }

    public Pedido hacerPedido() {
        nombreCliente = JOptionPane.showInputDialog("Nombre del cliente:");
        Pedido pedido = new Pedido();
        return pedido;
    }
}

package ni.edu.uam.modelos;

import javax.swing.*;

public class Cajero {
    private String nombreCajero;

    public Cajero() {
    }

    public Cajero(String nombreCajero) {
        this.nombreCajero = nombreCajero;
    }

    public String getNombreCajero() {
        return nombreCajero;
    }

    public void setNombreCajero(String nombreCajero) {
        this.nombreCajero = nombreCajero;
    }

    public void recibirPedido(){
        JOptionPane.showMessageDialog(null, "Pedido recibido.");
    }

    public void notificarCliente(){
        String mensaje1 = "Estimado cliente, su pedido se encuentra en preparación.";
        String mensaje2 = "Estimado cliente, su pedido está listo.";
    }

    public void enviarPedido(Pedido pedido){

    }
}

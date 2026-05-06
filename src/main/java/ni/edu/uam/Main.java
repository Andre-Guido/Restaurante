package ni.edu.uam;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        String opcion = "0";

        String menu = "1. Hacer Pedido. \n2. Agregar Producto. \n3. Cambiar Estado. \n4. Notificar Pedido. \n.5. Salir.";
        do {
            opcion = JOptionPane.showInputDialog(null, menu);
            switch (opcion) {
                case "1" -> {
                    JOptionPane.showMessageDialog(null, "Ingresa el nombre del cliente: ");
                }
            }
        }while(!opcion.equals("5"));
    }
}
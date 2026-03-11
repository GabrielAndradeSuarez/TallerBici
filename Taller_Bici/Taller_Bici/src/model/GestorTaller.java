package model;

import javax.swing.JOptionPane;

public class GestorTaller {
    private Cliente clienteActual;
    private boolean sesionIniciada = false;

    private Mecanico[] mecanicos = new Mecanico[10];
    private int contMecanicos = -1;

    private OrdenServicio[] ordenes = new OrdenServicio[10];
    private int contOrdenes = -1;

    public GestorTaller() {
    }

    public boolean isSesionIniciada() {
        return sesionIniciada;
    }

    public void crearCliente(int id, String nombre, String celular) {
        clienteActual = new Cliente(id, nombre, celular);
        sesionIniciada = true;
    }

    public void crearBici() {
        if (sesionIniciada) {
            clienteActual.adicionar_Bici(clienteActual.getId());
        }
    }

    public void mostrarBicis() {
        if (sesionIniciada) {
            clienteActual.mostrarBicis();
        }
    }

    public void imprimirPerfil() {
        if (sesionIniciada) {
            JOptionPane.showMessageDialog(null, clienteActual.imprimir());
        }
    }

    public void crearMecanico(String nombre, int id) {
        if (contMecanicos < 9) {
            contMecanicos++;
            mecanicos[contMecanicos] = new Mecanico(nombre, id);
            JOptionPane.showMessageDialog(null, "Mecánico pedido correctamente");
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden añadir más mecánicos");
        }
    }

    public int getContMecanicos() {
        return contMecanicos;
    }

    public Mecanico getMecanico(int id) {
        for (int i = 0; i <= contMecanicos; i++) {
            if (mecanicos[i].getId() == id) {
                return mecanicos[i];
            }
        }
        return null;
    }

    public void crearOrden(int serieBusqueda, int nOrden, String desc, String fecha) {
        if (contOrdenes < 9) {
            Bicicleta biciEncontrada = clienteActual.getBiciPorSerie(serieBusqueda);
            if (biciEncontrada != null) {
                contOrdenes++;
                ordenes[contOrdenes] = new OrdenServicio(nOrden, desc, fecha, biciEncontrada);
                JOptionPane.showMessageDialog(null, "Orden creada. Estado inicial: Recibida.");
            } else {
                JOptionPane.showMessageDialog(null,
                        "Bicicleta no encontrada en el cliente actual. Verifique el número de serie.");
            }
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden añadir más órdenes");
        }
    }

    public int getContOrdenes() {
        return contOrdenes;
    }

    public OrdenServicio getOrden(int nOrd) {
        for (int i = 0; i <= contOrdenes; i++) {
            if (ordenes[i].getnOrden() == nOrd) {
                return ordenes[i];
            }
        }
        return null;
    }
}

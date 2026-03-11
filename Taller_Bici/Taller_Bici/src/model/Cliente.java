package model;

import javax.swing.*;

public class Cliente {
    private int id, cont = -1;
    private String nombre, celular;
    Bicicleta obj;
    Bicicleta[] lista = new Bicicleta[10];

    public Cliente(int id, String nombre, String celular) {
        this.id = id;
        this.nombre = nombre;
        this.celular = celular;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public String imprimir() {
        return "Cliente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", celular='" + celular + '\'' +
                '}';
    }

    public void adicionar_Bici(int id_cliente) {
        if (cont < 9) {
            int serie = Integer.parseInt(JOptionPane.showInputDialog("Digite el número de serie de la bicicleta"));
            String marca = JOptionPane.showInputDialog("Digite la marca de la bicicleta");
            String color = JOptionPane.showInputDialog("Digite el color de la bicicleta");
            obj = new Bicicleta(id_cliente, serie, marca, color);
            cont++;
            lista[cont] = obj;
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden añadir más bicicletas a este cliente.");
        }
    }

    public void mostrarBicis() {
        if (cont == -1) {
            JOptionPane.showMessageDialog(null, "El cliente no tiene bicicletas registradas.");
            return;
        }
        String acu = "";
        for (int i = 0; i <= cont; i++) {
            acu = acu + lista[i].imprimir() + "\n";
        }
        JOptionPane.showMessageDialog(null, acu);
    }

    // método para buscar una bicicleta a través de la serie
    public Bicicleta getBiciPorSerie(int serieBusqueda) {
        for (int i = 0; i <= cont; i++) {
            if (lista[i].getIdSerie() == serieBusqueda) {
                return lista[i];
            }
        }
        return null; // Si no se encuentra
    }
}

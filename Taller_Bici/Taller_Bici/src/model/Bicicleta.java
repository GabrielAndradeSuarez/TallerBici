package model;

public class Bicicleta {
    private int id_cliente, id_serie;
    private String marca, color;

    public Bicicleta(int id_cliente, int id_serie, String marca, String color) {
        this.id_cliente = id_cliente;
        this.id_serie = id_serie;
        this.marca = marca;
        this.color = color;
    }

    public int getIdSerie() {
        return id_serie;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String imprimir() {
        return "Bicicleta{" +
                " Id Cliente=" + id_cliente +
                ", Serie=" + id_serie +
                ", Marca='" + marca + '\'' +
                ", Color='" + color + '\'' +
                '}';
    }
}

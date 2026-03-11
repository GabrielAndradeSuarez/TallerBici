package model;

public class Repuesto {
    private int nSerie;
    private String descripcion;
    private int cosUni; // cambiado a int para hacer calculos
    private int cantidad; // añadido para calcular el costo total (Req 4/5)

    public Repuesto(int nSerie, String descripcion, int cosUni, int cantidad) {
        this.nSerie = nSerie;
        this.descripcion = descripcion;
        this.cosUni = cosUni;
        this.cantidad = cantidad;
    }

    public int getnSerie() {
        return nSerie;
    }

    public void setnSerie(int nSerie) {
        this.nSerie = nSerie;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCosUni() {
        return cosUni;
    }

    public void setCosUni(int cosUni) {
        this.cosUni = cosUni;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public String imprimir() {
        return "Repuesto{" +
                "Numero de serie=" + nSerie +
                ", descripcion='" + descripcion + '\'' +
                ", Costo por unidad=" + cosUni +
                ", Cantidad=" + cantidad +
                '}';
    }
}

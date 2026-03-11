package model;

public class Reparaciones {
    private int id, VLmanoObra;
    private String descripcion;

    // Se eliminó idRepuesto ya que las tareas son independientes
    public Reparaciones(int id, int VLmanoObra, String descripcion) {
        this.id = id;
        this.VLmanoObra = VLmanoObra;
        this.descripcion = descripcion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVLmanoObra() {
        return VLmanoObra;
    }

    public void setVLmanoObra(int VLmanoObra) {
        this.VLmanoObra = VLmanoObra;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String imprimir() {
        return "Reparaciones{" +
                "id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", mano de obra=" + VLmanoObra +
                '}';
    }
}

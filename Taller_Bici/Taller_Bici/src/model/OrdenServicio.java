package model;

import javax.swing.JOptionPane;

public class OrdenServicio {
    private int nOrden;
    private String descripcion, fechaIngreso, estado;
    private Bicicleta bicicleta;
    private Mecanico mecanico;

    // Arreglos para requerimiento 4
    private Reparaciones[] listaTareas = new Reparaciones[10];
    private int contTareas = -1;

    private Repuesto[] listaRepuestos = new Repuesto[10];
    private int contRepuestos = -1;

    // Requerimiento 2: Vincular bicicleta especifica y asignar estado
    public OrdenServicio(int nOrden, String descripcion, String fechaIngreso, Bicicleta bicicleta) {
        this.nOrden = nOrden;
        this.descripcion = descripcion;
        this.fechaIngreso = fechaIngreso;
        this.estado = "Recibida"; // Estado inicial por defecto
        this.bicicleta = bicicleta;
    }

    // Requerimiento 3: Asignar y cambiar mecanico
    public void setMecanico(Mecanico mecanico) {
        this.mecanico = mecanico;
    }

    public Mecanico getMecanico() {
        return mecanico;
    }

    // Requerimiento 4: Añadir tareas
    public void agregarTarea(Reparaciones tarea) {
        if (contTareas < 9) {
            contTareas++;
            listaTareas[contTareas] = tarea;
            JOptionPane.showMessageDialog(null, "Tarea agregada con éxito.");
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden añadir más tareas.");
        }
    }

    // Requerimiento 4: Añadir repuestos
    public void agregarRepuesto(Repuesto repuesto) {
        if (contRepuestos < 9) {
            contRepuestos++;
            listaRepuestos[contRepuestos] = repuesto;
            JOptionPane.showMessageDialog(null, "Repuesto agregado con éxito.");
        } else {
            JOptionPane.showMessageDialog(null, "No se pueden añadir más repuestos.");
        }
    }

    // Requerimiento 5: Calcular costo total
    public int calcularCostoTotal() {
        int total = 0;

        // Sumar costo de tareas - mano de obra
        for (int i = 0; i <= contTareas; i++) {
            total += listaTareas[i].getVLmanoObra();
        }

        // Sumar costo de repuestos - cantidad * costo unitario
        for (int i = 0; i <= contRepuestos; i++) {
            total += (listaRepuestos[i].getCosUni() * listaRepuestos[i].getCantidad());
        }

        return total;
    }

    // Requerimiento 6: Cambiar el estado de la orden
    public void avanzarEstado() {
        if (estado.equals("Recibida")) {
            estado = "En proceso";
        } else if (estado.equals("En proceso")) {
            estado = "Finalizada";
        } else if (estado.equals("Finalizada")) {
            estado = "Entregada";
        } else {
            JOptionPane.showMessageDialog(null, "La orden ya ha sido entregada. No hay más estados.");
            return;
        }
        JOptionPane.showMessageDialog(null, "El estado ha sido actualizado a: " + estado);
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getnOrden() {
        return nOrden;
    }

    public Bicicleta getBicicleta() {
        return bicicleta;
    }

    public String imprimir() {
        String mecNombre = (mecanico != null) ? mecanico.getNombre() : "Sin asignar";
        String biciInfo = (bicicleta != null) ? (bicicleta.getMarca() + " - " + bicicleta.getColor()) : "Ninguna";

        String detalle = "OrdenServicio{" +
                "nOrden=" + nOrden +
                ", descripcion='" + descripcion + '\'' +
                ", fechaIngreso='" + fechaIngreso + '\'' +
                ", estado='" + estado + '\'' +
                ", bicicleta=" + biciInfo +
                ", mecanico=" + mecNombre +
                ", Costo Total Base Estimado=$" + calcularCostoTotal() +
                '}' + "\n";

        // Imprimir lista de tareas
        if (contTareas >= 0) {
            detalle += "-- Tareas asignadas --\n";
            for (int i = 0; i <= contTareas; i++) {
                detalle += listaTareas[i].imprimir() + "\n";
            }
        }
        // Imprimir lista de repuestos
        if (contRepuestos >= 0) {
            detalle += "-- Repuestos usados --\n";
            for (int i = 0; i <= contRepuestos; i++) {
                detalle += listaRepuestos[i].imprimir() + "\n";
            }
        }

        return detalle;
    }
}

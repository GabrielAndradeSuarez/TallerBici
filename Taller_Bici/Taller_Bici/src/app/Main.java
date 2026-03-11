package app;

import model.*;
import javax.swing.*;

public class Main {
    GestorTaller gestor = new GestorTaller();

    public static void main(String[] args) {
        Main item = new Main();
        item.menu();
    }

    public void menu() {
        String menu = "Bienvenido al Taller de reparacion de bicicletas.\n¿Que desea hacer?\n1---Iniciar sesion como Cliente\n2---Perfil de Cliente actual\n3---Vincular Bicicleta\n4---Mostrar Bicicletas"
                +
                "\n5---Contratar Mecánico\n6---Crear Orden de Servicio\n7---Gestionar Orden\n8---Salir";
        int b = 0;
        do {
            try {
                b = Integer.parseInt(JOptionPane.showInputDialog(menu));
                switch (b) {
                    case 1: {
                        crearCliente();
                    }
                        break;
                    case 2: {
                        if (gestor.isSesionIniciada())
                            gestor.imprimirPerfil();
                        else
                            JOptionPane.showMessageDialog(null, "Debe iniciar sesion primero");
                    }
                        break;
                    case 3: {
                        if (gestor.isSesionIniciada())
                            gestor.crearBici();
                        else
                            JOptionPane.showMessageDialog(null, "Debe iniciar sesion primero");
                    }
                        break;
                    case 4: {
                        if (gestor.isSesionIniciada())
                            gestor.mostrarBicis();
                        else
                            JOptionPane.showMessageDialog(null, "Debe iniciar sesion primero");
                    }
                        break;
                    case 5: {
                        crearMecanico();
                    }
                        break;
                    case 6: {
                        if (gestor.isSesionIniciada())
                            crearOrden();
                        else
                            JOptionPane.showMessageDialog(null,
                                    "Debe existir al menos un cliente con bicicleta antes de crear una orden");
                    }
                        break;
                    case 7: {
                        if (gestor.getContOrdenes() >= 0)
                            gestionarOrden();
                        else
                            JOptionPane.showMessageDialog(null, "No hay órdenes creadas aún");
                    }
                        break;
                    case 8:
                        JOptionPane.showMessageDialog(null, "Fue un placer servirle.");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida");
                }
            } catch (NumberFormatException e) {
                // Prevenir cierre abrupto si no se digita un número
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido.");
            }

        } while (b != 8);
    }

    void crearCliente() {
        int id = Integer.parseInt(JOptionPane.showInputDialog("Digite el número Id del cliente"));
        String nombre = JOptionPane.showInputDialog("Digite el nombre completo");
        String celular = JOptionPane.showInputDialog("Digite el número del celular");
        gestor.crearCliente(id, nombre, celular);
    }

    public void crearMecanico() {
        String nombre = JOptionPane.showInputDialog("Digite el nombre del mecánico");
        int id = Integer.parseInt(JOptionPane.showInputDialog("Digite el ID del mecánico"));
        gestor.crearMecanico(nombre, id);
    }

    public void crearOrden() {
        int serieBusqueda = Integer
                .parseInt(JOptionPane.showInputDialog("Digite el número de serie de la bicicleta para la orden"));
        int nOrden = Integer.parseInt(JOptionPane.showInputDialog("Digite el número de la orden (EJ: 1, 2)"));
        String desc = JOptionPane.showInputDialog("Descripción del problema");
        String fecha = JOptionPane.showInputDialog("Fecha de ingreso (EJ: 2024-05-20)");

        gestor.crearOrden(serieBusqueda, nOrden, desc, fecha);
    }

    public void gestionarOrden() {
        int nOrd = Integer.parseInt(JOptionPane.showInputDialog("Digite el número de la orden a gestionar"));
        OrdenServicio ordActual = gestor.getOrden(nOrd);

        if (ordActual == null) {
            JOptionPane.showMessageDialog(null, "Orden no encontrada.");
            return;
        }

        int opc = 0;
        String menuGestion = "\nGestión de Orden #" + nOrd + "\n" +
                "1- Asignar/Cambiar Mecánico\n" +
                "2- Añadir Tarea\n" +
                "3- Añadir Repuesto\n" +
                "4- Avanzar Estado\n" +
                "5- Ver Detalles y Costo\n" +
                "6- Volver";

        do {
            try {
                opc = Integer.parseInt(JOptionPane.showInputDialog(menuGestion));
                switch (opc) {
                    case 1:
                        if (gestor.getContMecanicos() >= 0) {
                            int idMec = Integer
                                    .parseInt(JOptionPane.showInputDialog("Digite el ID del mecánico a asignar"));
                            Mecanico mecAsignar = gestor.getMecanico(idMec);
                            if (mecAsignar != null) {
                                ordActual.setMecanico(mecAsignar);
                                JOptionPane.showMessageDialog(null, "Mecánico asignado con éxito.");
                            } else {
                                JOptionPane.showMessageDialog(null, "Mecánico no encontrado.");
                            }
                        } else {
                            JOptionPane.showMessageDialog(null,
                                    "Primero debe crear mecánicos (Opción 5 menú principal).");
                        }
                        break;
                    case 2:
                        int idTarea = Integer
                                .parseInt(JOptionPane.showInputDialog("Digite un ID o código para la nueva tarea"));
                        String descTarea = JOptionPane
                                .showInputDialog("Descripción de la tarea (Ej: Ajuste de frenos)");
                        int valorMano = Integer
                                .parseInt(JOptionPane.showInputDialog("Costo de mano de obra (Ej: 15000)"));
                        ordActual.agregarTarea(new Reparaciones(idTarea, valorMano, descTarea));
                        break;
                    case 3:
                        int nSerieRepuesto = Integer
                                .parseInt(JOptionPane.showInputDialog("Digite número de serie del repuesto"));
                        String descRepuesto = JOptionPane.showInputDialog("Nombre / Descripción del repuesto");
                        int costoUni = Integer.parseInt(JOptionPane.showInputDialog("Costo unitario del repuesto"));
                        int cant = Integer.parseInt(JOptionPane.showInputDialog("Cantidad a usar"));
                        ordActual.agregarRepuesto(new Repuesto(nSerieRepuesto, descRepuesto, costoUni, cant));
                        break;
                    case 4:
                        ordActual.avanzarEstado();
                        break;
                    case 5:
                        JOptionPane.showMessageDialog(null, ordActual.imprimir());
                        break;
                    case 6:
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Por favor ingrese un número válido.");
            }
        } while (opc != 6);
    }
}

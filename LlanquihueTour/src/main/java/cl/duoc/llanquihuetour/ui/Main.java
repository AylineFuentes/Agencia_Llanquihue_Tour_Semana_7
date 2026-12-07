package cl.duoc.llanquihuetour.ui;

import cl.duoc.llanquihuetour.data.GestorServicios;
import cl.duoc.llanquihuetour.model.ServicioTuristico;

public class Main {

    public static void main(String[] args){
        GestorServicios gestor = new GestorServicios();

        //Opción1: gestor que recorre polimorficamente
        gestor.mostrarTodosLosServicios();

        //Opción 2: Obtiene la lista recorre desde el Main
        System.out.println("\n Total de Servicios Registrados: " + gestor.obtenerServicios().size());
    }
}

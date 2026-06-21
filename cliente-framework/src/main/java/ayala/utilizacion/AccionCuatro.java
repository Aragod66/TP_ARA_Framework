package ayala.utilizacion;

import ayala.framework.Accion;

public class AccionCuatro implements Accion {

    @Override
    public String nombreItemMenu() {
        return "Acción 4";
    }

    @Override
    public String descripcionItemMenu() {
        return "Prueba del framework desacoplado";
    }

    @Override
    public void ejecutar() {
        System.out.println("Ejecutando Acción 4");
    }
}
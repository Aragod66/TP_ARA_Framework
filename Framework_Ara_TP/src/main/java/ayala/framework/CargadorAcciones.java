package ayala.framework;

import java.util.ArrayList;
import java.util.List;

public class CargadorAcciones {

    public List<Accion> cargar(String clases) {

        List<Accion> acciones = new ArrayList<>();

        String[] nombresClases = clases.split(";");

        for (String nombreClase : nombresClases) {

            try {
                Class<?> clazz = Class.forName(nombreClase.trim());

                Accion accion =
                        (Accion) clazz.getDeclaredConstructor().newInstance();

                acciones.add(accion);

            } catch (Exception e) {
                System.out.println(
                        "No se pudo cargar: " + nombreClase
                );
            }
        }

        return acciones;
    }
}
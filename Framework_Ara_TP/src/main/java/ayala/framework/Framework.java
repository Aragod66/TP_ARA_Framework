package ayala.framework;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Framework {

    private final List<Accion> acciones;

    public Framework(String pathConfiguracion) throws IOException {

        Configuracion configuracion =
                new Configuracion(pathConfiguracion);

        this.acciones = new CargadorAcciones()
                .cargar(configuracion.obtenerAcciones());
    }

    public void iniciar() {

        Scanner scanner = new Scanner(System.in);

        while (true) {

            mostrarMenu();

            System.out.print("Ingrese su opción: ");

            int opcion = scanner.nextInt();

            if (opcion == acciones.size() + 1) {
                System.out.println("Hasta luego.");
                break;
            }

            if (opcion < 1 || opcion > acciones.size()) {
                System.out.println("Opción inválida.");
                continue;
            }

            try {

                acciones.get(opcion - 1).ejecutar();

                System.out.println("Acción ejecutada correctamente.");

            } catch (Exception e) {

                System.out.println(
                        "Error al ejecutar la acción."
                );
            }

            System.out.println();
        }
    }

    private void mostrarMenu() {

        System.out.println();
        System.out.println("Bienvenido, estas son sus opciones:");

        for (int i = 0; i < acciones.size(); i++) {

            Accion accion = acciones.get(i);

            System.out.printf(
                    "%d. %s (%s)%n",
                    i + 1,
                    accion.nombreItemMenu(),
                    accion.descripcionItemMenu()
            );
        }

        System.out.printf(
                "%d. Salir%n",
                acciones.size() + 1
        );
    }
}
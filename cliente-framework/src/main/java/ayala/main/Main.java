package ayala.main;

import ayala.framework.Framework;

public class Main {

    public static void main(String[] args) throws Exception {

        if (args.length == 0) {

            System.out.println(
                    "Debe indicar el path del archivo de configuración."
            );

            return;
        }

        Framework framework = new Framework(args[0]);

        framework.iniciar();
    }
}
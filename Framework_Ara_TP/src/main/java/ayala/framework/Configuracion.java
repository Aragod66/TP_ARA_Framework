package ayala.framework;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class Configuracion {

    private final Properties properties;

    public Configuracion(String path) throws IOException {
        properties = new Properties();

        try (FileInputStream input = new FileInputStream(path)) {
            properties.load(input);
        }
    }

    public String obtenerAcciones() {
        return properties.getProperty("acciones");
    }
}
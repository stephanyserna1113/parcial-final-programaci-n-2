package Main;

import controlador.ControladorVentas;
import modelo.ModeloVentas;

public class Main {
    public static void main(String[] args) {
        ModeloVentas modelo = new ModeloVentas();
        ControladorVentas controlador = new ControladorVentas(modelo);
        controlador.iniciar();
    }
}

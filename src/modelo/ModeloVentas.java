    package modelo;

public class ModeloVentas {
    private String usuarioValido = "Operario";
    private String passwordValida = "Caliventas";

    private String ultimaCedula = "";
    private int boletasDeEsaCedula = 0;

    public boolean validarLogin(String usuario, String password) {
        if (usuario.equals(usuarioValido) && password.equals(passwordValida)) {
            return true;
        } else {
            return false;
        }
    }

    public int obtenerPrecioEvento(int indiceEvento) {
        if (indiceEvento == 0) {
            return 146000;
        } else if (indiceEvento == 1) {
            return 120000;
        } else {
            return 105000;
        }
    }

    public String obtenerNombreEvento(int indiceEvento) {
        if (indiceEvento == 0) {
            return "CALI SE VISTE DE SALSA";
        } else if (indiceEvento == 1) {
            return "CONCIERTO DE VALLENATO - 6 VOCES";
        } else {
            return "CALI VIVE EL FLOW 2026";
        }
    }

    public String registrarCompra(String cedula, String nombre, String apellido, int indiceEvento, int cantidad, String metodoPago) {
        if (cedula.equals("") || nombre.equals("") || apellido.equals("") || metodoPago.equals("")) {
            return "ERROR: Complete Nombre, Apellido, Cédula y seleccione CR o DÉBITO.";
        }

        for (int i = 0; i < cedula.length(); i++) {
            char caracter = cedula.charAt(i);
            if (caracter < '0' || caracter > '9') {
                return "ERROR: La cédula debe contener únicamente números.";
            }
        }

        // Límite máximo de 3 boletas por cédula (según Caso de estudio B)
        if (cedula.equals(ultimaCedula)) {
            if (boletasDeEsaCedula + cantidad > 3) {
                int disponibles = 3 - boletasDeEsaCedula;
                return "ERROR: Esta cédula ya tiene " + boletasDeEsaCedula + " boleta(s). Solo puede comprar " + disponibles + " más (Máx. 3).";
            }
            boletasDeEsaCedula = boletasDeEsaCedula + cantidad;
        } else {
            if (cantidad > 3) {
                return "ERROR: Solo se permiten máximo 3 boletas por cédula.";
            }
            ultimaCedula = cedula;
            boletasDeEsaCedula = cantidad;
        }

        String evento = obtenerNombreEvento(indiceEvento);
        int totalPagar = obtenerPrecioEvento(indiceEvento) * cantidad;

        return "TICKET | " + nombre + " " + apellido + " (CC: " + cedula + ") | " +
               evento + " | Cant: " + cantidad + " | Total: $" + totalPagar + " | Pago: " + metodoPago;
    }
}

package controlador;

import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import modelo.ModeloVentas;
import vista.VistaLogin;
import vista.VistaPrincipal;

public class ControladorVentas implements ActionListener {
    private ModeloVentas modelo;
    private VistaLogin vistaLogin;
    private VistaPrincipal vistaPrincipal;
    private int indiceCarrusel = 0;

    private ImageIcon iconoLogo = null;
    private ImageIcon iconoEvento1 = null;
    private ImageIcon iconoEvento2 = null;
    private ImageIcon iconoEvento3 = null;

    public ControladorVentas(ModeloVentas modelo) {
        this.modelo = modelo;
        cargarFotosGuardadas(); // Carga las fotos automáticamente al iniciar
    }

    private void cargarFotosGuardadas() {
        File carpeta = new File("fotos_guardadas");
        if (!carpeta.exists()) {
            carpeta.mkdir();
        }
        if (new File("fotos_guardadas/logo.png").exists()) {
            iconoLogo = new ImageIcon("fotos_guardadas/logo.png");
        }
        if (new File("fotos_guardadas/evento1.png").exists()) {
            iconoEvento1 = new ImageIcon("fotos_guardadas/evento1.png");
        }
        if (new File("fotos_guardadas/evento2.png").exists()) {
            iconoEvento2 = new ImageIcon("fotos_guardadas/evento2.png");
        }
        if (new File("fotos_guardadas/evento3.png").exists()) {
            iconoEvento3 = new ImageIcon("fotos_guardadas/evento3.png");
        }
    }

    public void iniciar() {
        vistaLogin = new VistaLogin();
        vistaLogin.btnCargarLogo.addActionListener(this);
        vistaLogin.btnIngresar.addActionListener(this);

        if (iconoLogo != null) {
            Image imgEscalada = iconoLogo.getImage().getScaledInstance(130, 105, Image.SCALE_SMOOTH);
            vistaLogin.lblLogoImg.setText("");
            vistaLogin.lblLogoImg.setIcon(new ImageIcon(imgEscalada));
        }

        vistaLogin.setVisible(true);
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        if (vistaLogin != null) {
            if (e.getSource() == vistaLogin.btnCargarLogo) {
                ImageIcon seleccionado = seleccionarYGuardarFoto(vistaLogin, "logo.png");
                if (seleccionado != null) {
                    iconoLogo = seleccionado;
                    Image imgEscalada = iconoLogo.getImage().getScaledInstance(130, 105, Image.SCALE_SMOOTH);
                    vistaLogin.lblLogoImg.setText("");
                    vistaLogin.lblLogoImg.setIcon(new ImageIcon(imgEscalada));
                }
            }

            if (e.getSource() == vistaLogin.btnIngresar) {
                String user = vistaLogin.txtUsuario.getText();
                String pass = new String(vistaLogin.txtPassword.getPassword());

                if (modelo.validarLogin(user, pass)) {
                    vistaLogin.dispose();
                    abrirVentanaPrincipal();
                } else {
                    JOptionPane.showMessageDialog(vistaLogin, "Usuario o contraseña incorrectos.");
                }
            }
        }

        if (vistaPrincipal != null) {
            if (e.getSource() == vistaPrincipal.btnAnterior) {
                indiceCarrusel = indiceCarrusel - 1;
                if (indiceCarrusel < 0) {
                    indiceCarrusel = 2;
                }
                actualizarCarrusel();
            }

            if (e.getSource() == vistaPrincipal.btnSiguiente) {
                indiceCarrusel = indiceCarrusel + 1;
                if (indiceCarrusel > 2) {
                    indiceCarrusel = 0;
                }
                actualizarCarrusel();
            }

            if (e.getSource() == vistaPrincipal.btnCargarFotoEvento) {
                String nombreDestino = "evento" + (indiceCarrusel + 1) + ".png";
                ImageIcon seleccionado = seleccionarYGuardarFoto(vistaPrincipal, nombreDestino);
                if (seleccionado != null) {
                    if (indiceCarrusel == 0) {
                        iconoEvento1 = seleccionado;
                    } else if (indiceCarrusel == 1) {
                        iconoEvento2 = seleccionado;
                    } else {
                        iconoEvento3 = seleccionado;
                    }
                    actualizarCarrusel();
                }
            }

            if (e.getSource() == vistaPrincipal.comboEventos) {
                actualizarPrecioTotal();
            }

            if (e.getSource() == vistaPrincipal.btnValidar) {
                if (vistaPrincipal.txtNombre.getText().trim().equals("") ||
                    vistaPrincipal.txtApellido.getText().trim().equals("") ||
                    vistaPrincipal.txtCedula.getText().trim().equals("")) {
                    JOptionPane.showMessageDialog(vistaPrincipal, "Complete Nombre, Apellido y Cédula primero.");
                } else {
                    vistaPrincipal.rbCredito.setEnabled(true);
                    vistaPrincipal.rbDebito.setEnabled(true);
                    vistaPrincipal.btnGuardar.setEnabled(true);
                    JOptionPane.showMessageDialog(vistaPrincipal, "Datos validados. Seleccione CR o DÉBITO y presione Guardar.");
                }
            }

            if (e.getSource() == vistaPrincipal.btnGuardar) {
                procesarCompra();
            }
        }
    }
    private ImageIcon seleccionarYGuardarFoto(java.awt.Component ventana, String nombreArchivoDestino) {
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Seleccione una imagen (.png o .jpg)");
        int resultado = selector.showOpenDialog(ventana);
        if (resultado == JFileChooser.APPROVE_OPTION) {
            File archivoOrigen = selector.getSelectedFile();
            File archivoDestino = new File("fotos_guardadas/" + nombreArchivoDestino);
            try {
                Files.copy(archivoOrigen.toPath(), archivoDestino.toPath(), StandardCopyOption.REPLACE_EXISTING);
                return new ImageIcon(archivoDestino.getAbsolutePath());
            } catch (Exception ex) {
                return new ImageIcon(archivoOrigen.getAbsolutePath());
            }
        }
        return null;
    }

    private void abrirVentanaPrincipal() {
        vistaPrincipal = new VistaPrincipal();

        if (iconoLogo != null) {
            Image imgMini = iconoLogo.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);
            vistaPrincipal.lblLogoMini.setText("");
            vistaPrincipal.lblLogoMini.setIcon(new ImageIcon(imgMini));
        }

        indiceCarrusel = 0;
        actualizarCarrusel();
        actualizarPrecioTotal();

        vistaPrincipal.btnAnterior.addActionListener(this);
        vistaPrincipal.btnCargarFotoEvento.addActionListener(this);
        vistaPrincipal.btnSiguiente.addActionListener(this);
        vistaPrincipal.comboEventos.addActionListener(this);
        vistaPrincipal.btnValidar.addActionListener(this);
        vistaPrincipal.btnGuardar.addActionListener(this);

        vistaPrincipal.spinCantidad.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                actualizarPrecioTotal();
            }
        });

        vistaPrincipal.pestanas.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                if (vistaPrincipal.pestanas.getSelectedIndex() == 2) {
                    vistaPrincipal.dispose();
                    iniciar();
                }
            }
        });

        vistaPrincipal.setVisible(true);
    }

    private void actualizarPrecioTotal() {
        int indiceEvento = vistaPrincipal.comboEventos.getSelectedIndex();
        int cantidad = (int) vistaPrincipal.spinCantidad.getValue();
        int precioUnitario = modelo.obtenerPrecioEvento(indiceEvento);
        int total = precioUnitario * cantidad;
        vistaPrincipal.lblTotalCalculado.setText("$ " + total);
    }

    private void actualizarCarrusel() {
        String nombre = "";
        String detalle = "";
        Color colorFondo = new Color(18, 18, 18);
        ImageIcon fotoActual = null;

        if (indiceCarrusel == 0) {
            nombre = "CALI SE VISTE DE SALSA";
            detalle = "Sáb 26 Dic 2026 | Diamante de Béisbol | $146.000";
            colorFondo = new Color(18, 18, 18);
            fotoActual = iconoEvento1;
        } else if (indiceCarrusel == 1) {
            nombre = "CONCIERTO DE VALLENATO";
            detalle = "Lun 28 Dic 2026 | Diamante de Béisbol (Cali) | $120.000";
            colorFondo = new Color(32, 32, 32);
            fotoActual = iconoEvento2;
        } else {
            nombre = "CALI VIVE EL FLOW 2026";
            detalle = "Mar 29 Dic 2026 - 9:00 PM | Estadio Pascual Guerrero | $105.000";
            colorFondo = new Color(24, 24, 27);
            fotoActual = iconoEvento3;
        }

        if (fotoActual != null) {
            Image imagenEscalada = fotoActual.getImage().getScaledInstance(190, 200, Image.SCALE_SMOOTH);
            vistaPrincipal.lblImagenEvento.setText("");
            vistaPrincipal.lblImagenEvento.setIcon(new ImageIcon(imagenEscalada));
        } else {
            vistaPrincipal.lblImagenEvento.setIcon(null);
            vistaPrincipal.lblImagenEvento.setText("Sin imagen (Clic en Cargar)");
        }

        vistaPrincipal.panelBanner.setBackground(colorFondo);
        vistaPrincipal.lblNombreEvento.setText(nombre);
        vistaPrincipal.lblFechaEvento.setText("<html>" + detalle + "</html>");
        vistaPrincipal.lblContador.setText("Concierto " + (indiceCarrusel + 1) + " de 3");
    }

    private void procesarCompra() {
        String nombre = vistaPrincipal.txtNombre.getText().trim();
        String apellido = vistaPrincipal.txtApellido.getText().trim();
        String cedula = vistaPrincipal.txtCedula.getText().trim();
        int indiceEvento = vistaPrincipal.comboEventos.getSelectedIndex();
        int cantidad = (int) vistaPrincipal.spinCantidad.getValue();

        String metodoPago = "";
        if (vistaPrincipal.rbCredito.isSelected()) {
            metodoPago = "CR (Crédito)";
        } else if (vistaPrincipal.rbDebito.isSelected()) {
            metodoPago = "DÉBITO";
        }

        String respuesta = modelo.registrarCompra(cedula, nombre, apellido, indiceEvento, cantidad, metodoPago);

        if (respuesta.startsWith("TICKET")) {
            vistaPrincipal.areaVentas.append(respuesta + "\n-----------------------------------------------------------------------\n");
            JOptionPane.showMessageDialog(vistaPrincipal, "¡Compra guardada con éxito!");
            vistaPrincipal.limpiarFormulario();
            actualizarPrecioTotal();
        } else {
            JOptionPane.showMessageDialog(vistaPrincipal, respuesta);
        }
    }
}


    
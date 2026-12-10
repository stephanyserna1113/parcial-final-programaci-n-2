package vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingConstants;

public class VistaPrincipal extends JFrame {
    public JTabbedPane pestanas;

    // Encabezado
    public JLabel lblLogoMini;

    // Pestaña 1: Eventos (Carrusel)
    public JPanel panelBanner;
    public JLabel lblImagenEvento, lblNombreEvento, lblFechaEvento, lblContador;
    public JButton btnAnterior, btnCargarFotoEvento, btnSiguiente;

    // Pestaña 2: Compra de Boletas
    public JTextField txtNombre, txtApellido, txtCedula;
    public JComboBox<String> comboEventos;
    public JSpinner spinCantidad;
    public JLabel lblTotalCalculado;
    public JRadioButton rbCredito, rbDebito;
    public ButtonGroup grupoPago;
    public JButton btnValidar, btnGuardar;
    public JTextArea areaVentas;

    public VistaPrincipal() {
        setTitle("SERNA TICKETS - Gestión de Ventas");
        setSize(700, 600);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(new Color(245, 245, 245));

        JPanel header = new JPanel();
        header.setLayout(null);
        header.setBounds(0, 0, 700, 60);
        header.setBackground(new Color(18, 18, 18));
        add(header);

        lblLogoMini = new JLabel("ST", SwingConstants.CENTER);
        lblLogoMini.setBounds(15, 5, 50, 50);
        lblLogoMini.setFont(new Font("Arial", Font.BOLD, 16));
        lblLogoMini.setForeground(new Color(212, 175, 55));
        lblLogoMini.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 1));
        header.add(lblLogoMini);

        JLabel lblLogoTexto = new JLabel("SERNA TICKETS  |  Punto de Venta Oficial");
        lblLogoTexto.setBounds(75, 15, 450, 30);
        lblLogoTexto.setFont(new Font("Arial", Font.BOLD, 18));
        lblLogoTexto.setForeground(new Color(212, 175, 55));
        header.add(lblLogoTexto);

        pestanas = new JTabbedPane();
        pestanas.setBounds(15, 70, 655, 480);
        pestanas.setFont(new Font("Arial", Font.BOLD, 13));
        add(pestanas);

        // --- PESTAÑA 1: EVENTOS ---
        JPanel tabEventos = new JPanel();
        tabEventos.setLayout(null);
        tabEventos.setBackground(Color.WHITE);

        JLabel lblTituloTab1 = new JLabel("Próximos Conciertos - Feria de Cali", SwingConstants.CENTER);
        lblTituloTab1.setBounds(125, 20, 400, 30);
        lblTituloTab1.setFont(new Font("Arial", Font.BOLD, 19));
        lblTituloTab1.setForeground(new Color(18, 18, 18));
        tabEventos.add(lblTituloTab1);

        panelBanner = new JPanel();
        panelBanner.setLayout(null);
        panelBanner.setBounds(55, 65, 545, 245);
        panelBanner.setBackground(new Color(18, 18, 18));
        panelBanner.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 2));
        tabEventos.add(panelBanner);

        lblImagenEvento = new JLabel("Afiche del Evento", SwingConstants.CENTER);
        lblImagenEvento.setBounds(20, 22, 190, 200);
        lblImagenEvento.setForeground(new Color(243, 229, 171));
        lblImagenEvento.setFont(new Font("Arial", Font.ITALIC, 12));
        lblImagenEvento.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 1));
        panelBanner.add(lblImagenEvento);

        lblNombreEvento = new JLabel("", SwingConstants.LEFT);
        lblNombreEvento.setBounds(225, 45, 305, 35);
        lblNombreEvento.setFont(new Font("Arial", Font.BOLD, 19));
        lblNombreEvento.setForeground(new Color(212, 175, 55));
        panelBanner.add(lblNombreEvento);

        lblFechaEvento = new JLabel("", SwingConstants.LEFT);
        lblFechaEvento.setBounds(225, 90, 305, 65);
        lblFechaEvento.setFont(new Font("Arial", Font.PLAIN, 13));
        lblFechaEvento.setForeground(Color.WHITE);
        panelBanner.add(lblFechaEvento);

        lblContador = new JLabel("", SwingConstants.LEFT);
        lblContador.setBounds(225, 190, 305, 20);
        lblContador.setFont(new Font("Arial", Font.ITALIC, 12));
        lblContador.setForeground(new Color(243, 229, 171));
        panelBanner.add(lblContador);

        btnAnterior = new JButton("<< Anterior");
        btnAnterior.setBounds(105, 335, 130, 35);
        btnAnterior.setBackground(new Color(18, 18, 18));
        btnAnterior.setForeground(new Color(212, 175, 55));
        btnAnterior.setFont(new Font("Arial", Font.BOLD, 13));
        tabEventos.add(btnAnterior);

        btnCargarFotoEvento = new JButton("Cargar Imagen");
        btnCargarFotoEvento.setBounds(255, 335, 145, 35);
        btnCargarFotoEvento.setBackground(new Color(212, 175, 55));
        btnCargarFotoEvento.setForeground(new Color(18, 18, 18));
        btnCargarFotoEvento.setFont(new Font("Arial", Font.BOLD, 12));
        tabEventos.add(btnCargarFotoEvento);

        btnSiguiente = new JButton("Siguiente >>");
        btnSiguiente.setBounds(420, 335, 130, 35);
        btnSiguiente.setBackground(new Color(18, 18, 18));
        btnSiguiente.setForeground(new Color(212, 175, 55));
        btnSiguiente.setFont(new Font("Arial", Font.BOLD, 13));
        tabEventos.add(btnSiguiente);

        pestanas.addTab("Eventos", tabEventos);

        // --- PESTAÑA 2: COMPRA DE BOLETAS ---
        JPanel tabCompras = new JPanel();
        tabCompras.setLayout(null);
        tabCompras.setBackground(Color.WHITE);

        JLabel lblN = new JLabel("Primer Nombre:");
        lblN.setBounds(25, 12, 180, 20);
        lblN.setFont(new Font("Arial", Font.BOLD, 12));
        tabCompras.add(lblN);

        txtNombre = new JTextField();
        txtNombre.setBounds(25, 34, 190, 28);
        tabCompras.add(txtNombre);

        JLabel lblA = new JLabel("Primer Apellido:");
        lblA.setBounds(235, 12, 180, 20);
        lblA.setFont(new Font("Arial", Font.BOLD, 12));
        tabCompras.add(lblA);

        txtApellido = new JTextField();
        txtApellido.setBounds(235, 34, 190, 28);
        tabCompras.add(txtApellido);

        JLabel lblCant = new JLabel("# Boletas (Máx 3):");
        lblCant.setBounds(450, 12, 150, 20);
        lblCant.setFont(new Font("Arial", Font.BOLD, 12));
        tabCompras.add(lblCant);

        // Permite subir hasta 5 para disparar la alerta de error si pasa de 3
        spinCantidad = new JSpinner(new SpinnerNumberModel(1, 1, 5, 1));
        spinCantidad.setBounds(450, 34, 165, 28);
        spinCantidad.setFont(new Font("Arial", Font.BOLD, 14));
        tabCompras.add(spinCantidad);

        JLabel lblE = new JLabel("Evento ($):");
        lblE.setBounds(25, 75, 190, 20);
        lblE.setFont(new Font("Arial", Font.BOLD, 12));
        tabCompras.add(lblE);

        comboEventos = new JComboBox<>();
        comboEventos.addItem("CALI SE VISTE DE SALSA");
        comboEventos.addItem("CONCIERTO DE VALLENATO - 6 VOCES");
        comboEventos.addItem("CALI VIVE EL FLOW 2026");
        comboEventos.setBounds(25, 97, 190, 28);
        tabCompras.add(comboEventos);

        JLabel lblCed = new JLabel("Cédula Cliente:");
        lblCed.setBounds(235, 75, 190, 20);
        lblCed.setFont(new Font("Arial", Font.BOLD, 12));
        tabCompras.add(lblCed);

        txtCedula = new JTextField();
        txtCedula.setBounds(235, 97, 190, 28);
        tabCompras.add(txtCedula);

        JLabel lblTituloPrecio = new JLabel("PRECIO (E x B):", SwingConstants.CENTER);
        lblTituloPrecio.setBounds(450, 75, 165, 20);
        lblTituloPrecio.setFont(new Font("Arial", Font.BOLD, 12));
        tabCompras.add(lblTituloPrecio);

        lblTotalCalculado = new JLabel("$ 146000", SwingConstants.CENTER);
        lblTotalCalculado.setBounds(450, 97, 165, 32);
        lblTotalCalculado.setFont(new Font("Arial", Font.BOLD, 18));
        lblTotalCalculado.setForeground(new Color(18, 18, 18));
        lblTotalCalculado.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 2));
        tabCompras.add(lblTotalCalculado);

        btnValidar = new JButton("Habilitar Pago");
        btnValidar.setBounds(25, 148, 140, 32);
        btnValidar.setBackground(new Color(18, 18, 18));
        btnValidar.setForeground(new Color(212, 175, 55));
        btnValidar.setFont(new Font("Arial", Font.BOLD, 12));
        tabCompras.add(btnValidar);

        rbCredito = new JRadioButton("CR (Crédito)");
        rbCredito.setBounds(195, 150, 110, 28);
        rbCredito.setBackground(Color.WHITE);
        rbCredito.setFont(new Font("Arial", Font.BOLD, 12));
        rbCredito.setEnabled(false);
        tabCompras.add(rbCredito);

        rbDebito = new JRadioButton("DÉBITO");
        rbDebito.setBounds(315, 150, 100, 28);
        rbDebito.setBackground(Color.WHITE);
        rbDebito.setFont(new Font("Arial", Font.BOLD, 12));
        rbDebito.setEnabled(false);
        tabCompras.add(rbDebito);

        grupoPago = new ButtonGroup();
        grupoPago.add(rbCredito);
        grupoPago.add(rbDebito);

        btnGuardar = new JButton("GUARDAR COMPRA");
        btnGuardar.setBounds(450, 148, 165, 32);
        btnGuardar.setBackground(new Color(212, 175, 55));
        btnGuardar.setForeground(new Color(18, 18, 18));
        btnGuardar.setFont(new Font("Arial", Font.BOLD, 12));
        btnGuardar.setEnabled(false);
        tabCompras.add(btnGuardar);

        JLabel lblHistorial = new JLabel("Registro de Ventas - SERNA TICKETS:");
        lblHistorial.setBounds(25, 195, 350, 20);
        lblHistorial.setFont(new Font("Arial", Font.BOLD, 12));
        tabCompras.add(lblHistorial);
        areaVentas = new JTextArea();
        areaVentas.setEditable(false);
        areaVentas.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scroll = new JScrollPane(areaVentas);
        scroll.setBounds(25, 220, 590, 210);
        tabCompras.add(scroll);

        pestanas.addTab("Compra de Boletas", tabCompras);

        // --- PESTAÑA 3: CERRAR SESIÓN ---
        JPanel tabSalir = new JPanel();
        pestanas.addTab("Cerrar Sesión", tabSalir);
    }

    public void limpiarFormulario() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        spinCantidad.setValue(1);
        grupoPago.clearSelection();
        rbCredito.setEnabled(false);
        rbDebito.setEnabled(false);
        btnGuardar.setEnabled(false);
    }
}


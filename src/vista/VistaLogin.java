
       package vista;

import java.awt.Color;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class VistaLogin extends JFrame {
    public JLabel lblLogoImg;
    public JButton btnCargarLogo;
    public JTextField txtUsuario;
    public JPasswordField txtPassword;
    public JButton btnIngresar;

    public VistaLogin() {
        setTitle("SERNA TICKETS - Inicio de Sesión");
        setSize(420, 440);
        setLayout(null);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(new Color(18, 18, 18));

        // Cuadro para mostrar el Logo
        lblLogoImg = new JLabel("SERNA TICKETS", SwingConstants.CENTER);
        lblLogoImg.setBounds(145, 12, 130, 105);
        lblLogoImg.setFont(new Font("Arial", Font.BOLD, 13));
        lblLogoImg.setForeground(new Color(212, 175, 55));
        lblLogoImg.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 1));
        add(lblLogoImg);

        // Botón para seleccionar el archivo Logo.png
        btnCargarLogo = new JButton("Seleccionar Logo");
        btnCargarLogo.setBounds(145, 122, 130, 22);
        btnCargarLogo.setBackground(new Color(32, 32, 32));
        btnCargarLogo.setForeground(new Color(243, 229, 171));
        btnCargarLogo.setFont(new Font("Arial", Font.PLAIN, 10));
        add(btnCargarLogo);

        JLabel lblSubtitulo = new JLabel("Tu entrada directa a los mejores conciertos", SwingConstants.CENTER);
        lblSubtitulo.setBounds(50, 150, 320, 20);
        lblSubtitulo.setFont(new Font("Arial", Font.ITALIC, 11));
        lblSubtitulo.setForeground(new Color(243, 229, 171));
        add(lblSubtitulo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(65, 180, 290, 20);
        lblUsuario.setFont(new Font("Arial", Font.BOLD, 13));
        lblUsuario.setForeground(new Color(212, 175, 55));
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(65, 203, 290, 30);
        txtUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        txtUsuario.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 1));
        add(txtUsuario);

        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setBounds(65, 243, 290, 20);
        lblPassword.setFont(new Font("Arial", Font.BOLD, 13));
        lblPassword.setForeground(new Color(212, 175, 55));
        add(lblPassword);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(65, 266, 290, 30);
        txtPassword.setFont(new Font("Arial", Font.PLAIN, 14));
        txtPassword.setBorder(BorderFactory.createLineBorder(new Color(212, 175, 55), 1));
        add(txtPassword);

        btnIngresar = new JButton("INGRESAR AL SISTEMA");
        btnIngresar.setBounds(65, 318, 290, 38);
        btnIngresar.setBackground(new Color(212, 175, 55));
        btnIngresar.setForeground(new Color(18, 18, 18));
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnIngresar);
    }
}

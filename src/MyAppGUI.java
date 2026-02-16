import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
//CREANDO MI APLICACION CON INTERFAZ GRÁFICA DE USUARIO (GUI)
public class MyAppGUI extends JFrame {
    private String nombre = "Mario";
    private String tipoDeCuenta = "Ahorros";
    private double saldo = 1500.75;

    private JLabel lblNombre;
    private JLabel lblTipoCuenta;
    private JLabel lblSaldo;
    private JButton btnConsultar;
    private JButton btnRetirar;
    private JButton btnDepositar;
    private JButton btnSalir;
    private JTextArea txtAreaMensajes;

    public MyAppGUI() {
        // Configuración de la ventana principal
        setTitle("Banco - Sistema de Gestión");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel superior con información de la cuenta
        JPanel panelInfo = new JPanel();
        panelInfo.setLayout(new GridLayout(4, 1, 5, 5));
        panelInfo.setBackground(new Color(41, 128, 185));
        panelInfo.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel lblTitulo = new JLabel("BIENVENIDO A TU CUENTA BANCARIA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setForeground(Color.WHITE);

        lblNombre = new JLabel("Cliente: " + nombre, SwingConstants.CENTER);
        lblNombre.setFont(new Font("Arial", Font.PLAIN, 14));
        lblNombre.setForeground(Color.WHITE);

        lblTipoCuenta = new JLabel("Tipo de cuenta: " + tipoDeCuenta, SwingConstants.CENTER);
        lblTipoCuenta.setFont(new Font("Arial", Font.PLAIN, 14));
        lblTipoCuenta.setForeground(Color.WHITE);

        lblSaldo = new JLabel("Saldo actual: $" + String.format("%.2f", saldo), SwingConstants.CENTER);
        lblSaldo.setFont(new Font("Arial", Font.BOLD, 16));
        lblSaldo.setForeground(new Color(46, 204, 113));

        panelInfo.add(lblTitulo);
        panelInfo.add(lblNombre);
        panelInfo.add(lblTipoCuenta);
        panelInfo.add(lblSaldo);

        // Panel central con botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(4, 1, 10, 10));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        btnConsultar = crearBoton("💰 Consultar Saldo", new Color(52, 152, 219));
        btnRetirar = crearBoton("💸 Retirar Dinero", new Color(231, 76, 60));
        btnDepositar = crearBoton("💵 Depositar Dinero", new Color(46, 204, 113));
        btnSalir = crearBoton("🚪 Salir", new Color(149, 165, 166));

        panelBotones.add(btnConsultar);
        panelBotones.add(btnRetirar);
        panelBotones.add(btnDepositar);
        panelBotones.add(btnSalir);

        // Panel inferior con área de mensajes
        JPanel panelMensajes = new JPanel();
        panelMensajes.setLayout(new BorderLayout());
        panelMensajes.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));

        JLabel lblMensajes = new JLabel("Mensajes:");
        lblMensajes.setFont(new Font("Arial", Font.BOLD, 12));

        txtAreaMensajes = new JTextArea(5, 30);
        txtAreaMensajes.setEditable(false);
        txtAreaMensajes.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtAreaMensajes.setBackground(new Color(236, 240, 241));
        JScrollPane scrollPane = new JScrollPane(txtAreaMensajes);

        panelMensajes.add(lblMensajes, BorderLayout.NORTH);
        panelMensajes.add(scrollPane, BorderLayout.CENTER);

        // Agregar paneles a la ventana
        add(panelInfo, BorderLayout.NORTH);
        add(panelBotones, BorderLayout.CENTER);
        add(panelMensajes, BorderLayout.SOUTH);

        // Eventos de los botones
        btnConsultar.addActionListener(e -> consultarSaldo());
        btnRetirar.addActionListener(e -> retirarDinero());
        btnDepositar.addActionListener(e -> depositarDinero());
        btnSalir.addActionListener(e -> salir());

        agregarMensaje("Sistema iniciado. Bienvenido " + nombre + "!");
    }

    private JButton crearBoton(String texto, Color color) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("Arial", Font.BOLD, 14));
        boton.setBackground(color);
        boton.setForeground(Color.WHITE);
        boton.setFocusPainted(false);
        boton.setBorderPainted(false);
        boton.setOpaque(true);
        boton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Efecto hover
        boton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                boton.setBackground(color.brighter());
            }
            public void mouseExited(MouseEvent e) {
                boton.setBackground(color);
            }
        });

        return boton;
    }

    private void consultarSaldo() {
        agregarMensaje("Saldo actual: $" + String.format("%.2f", saldo));
        JOptionPane.showMessageDialog(this,
                "Su saldo actual es: $" + String.format("%.2f", saldo),
                "Consulta de Saldo",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void retirarDinero() {
        String input = JOptionPane.showInputDialog(this,
                "¿Cuánto dinero desea retirar?",
                "Retiro de Dinero",
                JOptionPane.QUESTION_MESSAGE);

        if (input != null && !input.trim().isEmpty()) {
            try {
                double montoRetiro = Double.parseDouble(input);

                if (montoRetiro <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "El monto debe ser mayor a cero",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    agregarMensaje("Error: Monto inválido");
                } else if (montoRetiro > saldo) {
                    JOptionPane.showMessageDialog(this,
                            "Saldo insuficiente",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    agregarMensaje("Error: Saldo insuficiente para retirar $" + String.format("%.2f", montoRetiro));
                } else {
                    saldo -= montoRetiro;
                    actualizarSaldo();
                    JOptionPane.showMessageDialog(this,
                            "Retiro exitoso.\nNuevo saldo: $" + String.format("%.2f", saldo),
                            "Retiro Exitoso",
                            JOptionPane.INFORMATION_MESSAGE);
                    agregarMensaje("Retiro exitoso: $" + String.format("%.2f", montoRetiro) + " | Nuevo saldo: $" + String.format("%.2f", saldo));
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Por favor ingrese un número válido",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                agregarMensaje("Error: Formato de número inválido");
            }
        }
    }

    private void depositarDinero() {
        String input = JOptionPane.showInputDialog(this,
                "¿Cuánto dinero desea depositar?",
                "Depósito de Dinero",
                JOptionPane.QUESTION_MESSAGE);

        if (input != null && !input.trim().isEmpty()) {
            try {
                double valorDeposito = Double.parseDouble(input);

                if (valorDeposito <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "El monto debe ser mayor a cero",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                    agregarMensaje("Error: Monto inválido");
                } else {
                    saldo += valorDeposito;
                    actualizarSaldo();
                    JOptionPane.showMessageDialog(this,
                            "Depósito exitoso.\nNuevo saldo: $" + String.format("%.2f", saldo),
                            "Depósito Exitoso",
                            JOptionPane.INFORMATION_MESSAGE);
                    agregarMensaje("Depósito exitoso: $" + String.format("%.2f", valorDeposito) + " | Nuevo saldo: $" + String.format("%.2f", saldo));
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this,
                        "Por favor ingrese un número válido",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                agregarMensaje("Error: Formato de número inválido");
            }
        }
    }

    private void salir() {
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Está seguro que desea salir?",
                "Confirmar Salida",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (respuesta == JOptionPane.YES_OPTION) {
            agregarMensaje("Gracias por usar nuestros servicios. ¡Hasta luego!");
            JOptionPane.showMessageDialog(this,
                    "Gracias por usar nuestros servicios.\n¡Hasta luego!",
                    "Adiós",
                    JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        }
    }

    private void actualizarSaldo() {
        lblSaldo.setText("Saldo actual: $" + String.format("%.2f", saldo));
    }

    private void agregarMensaje(String mensaje) {
        txtAreaMensajes.append("• " + mensaje + "\n");
        txtAreaMensajes.setCaretPosition(txtAreaMensajes.getDocument().getLength());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MyAppGUI app = new MyAppGUI();
            app.setVisible(true);
        });
    }
}
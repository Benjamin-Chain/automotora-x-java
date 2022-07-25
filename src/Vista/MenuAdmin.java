package Vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;

public class MenuAdmin extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuAdmin frame = new MenuAdmin();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public MenuAdmin() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(MenuAdmin.class.getResource("/images/Favicon JAVA.png")));
		setTitle("MEN\u00DA DE ADMINISTRADOR");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setResizable(false);
		setBounds(100, 100, 650, 480);
		setLocationRelativeTo(null);
		setUndecorated(true);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(new Color(139, 0, 0));
		panel.setBounds(480, 42, 170, 438);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon(MenuAdmin.class.getResource("/images/logo 100x100.png")));
		lblLogo.setBounds(39, 10, 100, 100);
		panel.add(lblLogo);

		JLabel lbltxtLogo = new JLabel("AUTOMOTORA X");
		lbltxtLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lbltxtLogo.setForeground(Color.BLACK);
		lbltxtLogo.setFont(new Font("Roboto Black", Font.BOLD, 18));
		lbltxtLogo.setBounds(27, 122, 124, 22);
		panel.add(lbltxtLogo);

		JLabel lblAdminMenu = new JLabel("Admin Men\u00FA");
		lblAdminMenu.setForeground(Color.BLACK);
		lblAdminMenu.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblAdminMenu.setBounds(50, 156, 91, 17);
		panel.add(lblAdminMenu);

		JLabel lblIcon = new JLabel("");
		lblIcon.setIcon(new ImageIcon(MenuAdmin.class.getResource("/images/AdminIcon 100x120.png")));
		lblIcon.setBounds(26, 53, 100, 120);
		contentPane.add(lblIcon);

		JPanel panelMantenimiento = new JPanel();
		panelMantenimiento.setLayout(null);
		panelMantenimiento.setBackground(new Color(139, 0, 0));
		panelMantenimiento.setBounds(192, 222, 129, 38);
		contentPane.add(panelMantenimiento);

		JLabel lblMantenimiento = new JLabel("Mantenimiento");
		lblMantenimiento.setToolTipText("Ir al men� de mantenimiento");
		lblMantenimiento.setHorizontalAlignment(SwingConstants.CENTER);
		lblMantenimiento.setForeground(Color.WHITE);
		lblMantenimiento.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblMantenimiento.setBounds(0, 0, 129, 38);
		panelMantenimiento.add(lblMantenimiento);

		JPanel panelImagenes = new JPanel();
		panelImagenes.setLayout(null);
		panelImagenes.setBackground(new Color(139, 0, 0));
		panelImagenes.setBounds(192, 272, 129, 38);
		contentPane.add(panelImagenes);

		JLabel lblImagenes = new JLabel("Im\u00E1genes");
		lblImagenes.setToolTipText("Ir al men� de im�genes");
		lblImagenes.setHorizontalAlignment(SwingConstants.CENTER);
		lblImagenes.setForeground(Color.WHITE);
		lblImagenes.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblImagenes.setBounds(0, 0, 129, 38);
		panelImagenes.add(lblImagenes);

		JPanel panelDescripciones = new JPanel();
		panelDescripciones.setLayout(null);
		panelDescripciones.setBackground(new Color(139, 0, 0));
		panelDescripciones.setBounds(192, 321, 129, 38);
		contentPane.add(panelDescripciones);

		JLabel lblDescripciones = new JLabel("Descripciones");
		lblDescripciones.setToolTipText("Ir al men� de descripciones");
		lblDescripciones.setHorizontalAlignment(SwingConstants.CENTER);
		lblDescripciones.setForeground(Color.WHITE);
		lblDescripciones.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblDescripciones.setBounds(0, 0, 129, 38);
		panelDescripciones.add(lblDescripciones);

		JPanel panelSalir = new JPanel();
		panelSalir.setLayout(null);
		panelSalir.setBackground(new Color(139, 0, 0));
		panelSalir.setBounds(192, 371, 129, 38);
		contentPane.add(panelSalir);

		JLabel lblSalir = new JLabel("Salir");
		lblSalir.setToolTipText("Salir del perfil");
		lblSalir.setHorizontalAlignment(SwingConstants.CENTER);
		lblSalir.setForeground(Color.WHITE);
		lblSalir.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblSalir.setBounds(0, 0, 129, 38);
		panelSalir.add(lblSalir);

		JPanel panelProductos = new JPanel();
		panelProductos.setLayout(null);
		panelProductos.setBackground(new Color(139, 0, 0));
		panelProductos.setBounds(192, 174, 129, 38);
		contentPane.add(panelProductos);

		JLabel lblProductos = new JLabel("Productos");
		lblProductos.setToolTipText("Ir a ver los productos");
		lblProductos.setHorizontalAlignment(SwingConstants.CENTER);
		lblProductos.setForeground(Color.WHITE);
		lblProductos.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblProductos.setBounds(0, 0, 129, 38);
		panelProductos.add(lblProductos);

		JPanel panelMinimize = new JPanel();
		panelMinimize.setLayout(null);
		panelMinimize.setBackground(Color.WHITE);
		panelMinimize.setBounds(568, 0, 40, 40);
		contentPane.add(panelMinimize);

		JLabel lblMinimize = new JLabel("-");
		lblMinimize.setHorizontalAlignment(SwingConstants.CENTER);
		lblMinimize.setFont(new Font("Roboto Black", Font.PLAIN, 24));
		lblMinimize.setBorder(null);
		lblMinimize.setBounds(0, 0, 40, 40);
		panelMinimize.add(lblMinimize);

		JPanel panelExit = new JPanel();
		panelExit.setLayout(null);
		panelExit.setBackground(Color.WHITE);
		panelExit.setBounds(610, 0, 40, 40);
		contentPane.add(panelExit);

		JLabel lblExit = new JLabel("X");
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);
		lblExit.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblExit.setBorder(null);
		lblExit.setBounds(0, 0, 40, 40);
		panelExit.add(lblExit);
		
		JLabel lblTitle = new JLabel("MEN\u00DA DE ADMINISTRADOR");
		lblTitle.setForeground(Color.BLACK);
		lblTitle.setFont(new Font("Roboto Black", Font.PLAIN, 16));
		lblTitle.setBounds(26, 11, 216, 29);
		contentPane.add(lblTitle);

		// Eventos boton Mantenimiento

		lblMantenimiento.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelMantenimiento.setBackground(new Color(170, 0, 0));
				lblMantenimiento.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelMantenimiento.setBackground(new Color(139, 0, 0));
				lblMantenimiento.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				dispose();
				Mantenimiento ir = new Mantenimiento();
				ir.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelMantenimiento.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton Imagenes

		lblImagenes.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelImagenes.setBackground(new Color(170, 0, 0));
				lblImagenes.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelImagenes.setBackground(new Color(139, 0, 0));
				lblImagenes.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				dispose();
				Imagenes ir = new Imagenes();
				ir.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelImagenes.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton Descripciones

		lblDescripciones.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelDescripciones.setBackground(new Color(170, 0, 0));
				lblDescripciones.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelDescripciones.setBackground(new Color(139, 0, 0));
				lblDescripciones.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				dispose();
				Descripciones ir = new Descripciones();
				ir.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelDescripciones.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton Productos

		lblProductos.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelProductos.setBackground(new Color(170, 0, 0));
				lblProductos.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelProductos.setBackground(new Color(139, 0, 0));
				lblProductos.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				dispose();
				Productos ir = new Productos();
				ir.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelProductos.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton Salir

		lblSalir.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelSalir.setBackground(new Color(170, 0, 0));
				lblSalir.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelSalir.setBackground(new Color(139, 0, 0));
				lblSalir.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				dispose();
				Login ir = new Login();
				ir.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelSalir.setBackground(new Color(210, 0, 0));
			}
		});

		// Eventos exit

		lblExit.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelExit.setBackground(Color.red);
				lblExit.setForeground(Color.white);
			}

			public void mouseExited(MouseEvent e) {
				panelExit.setBackground(Color.white);
				lblExit.setForeground(Color.black);
			}

			public void mousePressed(MouseEvent e) {
				panelExit.setBackground(new Color(220, 0, 0));
			}

			public void mouseClicked(MouseEvent e) {
				int ask = JOptionPane.showConfirmDialog(null, "Seguro que desea salir?", "Salir?",
						JOptionPane.YES_NO_OPTION);

				if (ask == 0) {
					System.exit(0);
				}
			}

		});

		// Eventos minimize

		lblMinimize.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelMinimize.setBackground(Color.lightGray);
			}

			public void mouseExited(MouseEvent e) {
				panelMinimize.setBackground(Color.white);
			}

			public void mousePressed(MouseEvent e) {
				panelMinimize.setBackground(new Color(180, 180, 180));
			}

			public void mouseClicked(MouseEvent e) {
				setExtendedState(ICONIFIED);
			}

		});
	}
}
package Vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;

public class Imagenes extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Imagenes frame = new Imagenes();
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
	public Imagenes() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Imagenes.class.getResource("/images/Favicon JAVA.png")));
		setTitle("MODIFICADOR DE IM\u00C1GENES");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 606, 470);
		setUndecorated(true);
		setLocationRelativeTo(null);
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBackground(Color.WHITE);
		panel.setBounds(0, 0, 606, 470);
		contentPane.add(panel);
		panel.setLayout(null);

		JPanel panelLogo = new JPanel();
		panelLogo.setLayout(null);
		panelLogo.setBackground(new Color(139, 0, 0));
		panelLogo.setBounds(432, 43, 174, 427);
		panel.add(panelLogo);

		JLabel lbltxtLogo = new JLabel("AUTOMOTORA X");
		lbltxtLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lbltxtLogo.setForeground(Color.BLACK);
		lbltxtLogo.setFont(new Font("Roboto Black", Font.BOLD, 18));
		lbltxtLogo.setBounds(32, 159, 122, 22);
		panelLogo.add(lbltxtLogo);

		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon(Imagenes.class.getResource("/images/logo 100x100.png")));
		lblLogo.setBounds(44, 40, 100, 100);
		panelLogo.add(lblLogo);

		JLabel lbltxtAdmin = new JLabel("Admin Tools");
		lbltxtAdmin.setHorizontalAlignment(SwingConstants.CENTER);
		lbltxtAdmin.setForeground(Color.BLACK);
		lbltxtAdmin.setFont(new Font("Roboto", Font.BOLD, 14));
		lbltxtAdmin.setBounds(44, 192, 100, 40);
		panelLogo.add(lbltxtAdmin);

		JLabel lblNewLabel = new JLabel("Im\u00E1genes");
		lblNewLabel.setForeground(Color.BLACK);
		lblNewLabel.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblNewLabel.setBounds(67, 234, 54, 14);
		panelLogo.add(lblNewLabel);

		JLabel lblModificar = new JLabel("Modificar");
		lblModificar.setToolTipText("Modificar Imágenes");
		lblModificar.setHorizontalAlignment(SwingConstants.CENTER);
		lblModificar.setForeground(Color.WHITE);
		lblModificar.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblModificar.setBounds(0, 0, 98, 28);

		JPanel panelModificar = new JPanel();
		panelModificar.setLayout(null);
		panelModificar.setBackground(new Color(139, 0, 0));
		panelModificar.setBounds(25, 419, 98, 28);
		panel.add(panelModificar);
		panelModificar.add(lblModificar);

		JLabel lblEliminar = new JLabel("Eliminar");
		lblEliminar.setToolTipText("Eliminar Imágenes");
		lblEliminar.setHorizontalAlignment(SwingConstants.CENTER);
		lblEliminar.setForeground(Color.WHITE);
		lblEliminar.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblEliminar.setBounds(0, 0, 98, 28);

		JPanel panelEliminar = new JPanel();
		panelEliminar.setLayout(null);
		panelEliminar.setBackground(new Color(139, 0, 0));
		panelEliminar.setBounds(158, 419, 98, 28);
		panel.add(panelEliminar);
		panelEliminar.add(lblEliminar);

		JLabel lblVolver = new JLabel("Volver");
		lblVolver.setToolTipText("Volver");
		lblVolver.setHorizontalAlignment(SwingConstants.CENTER);
		lblVolver.setForeground(Color.WHITE);
		lblVolver.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblVolver.setBounds(0, 0, 98, 28);

		JPanel panelVolver = new JPanel();
		panelVolver.setLayout(null);
		panelVolver.setVisible(false);
		panelVolver.setBackground(new Color(139, 0, 0));
		panelVolver.setBounds(288, 419, 98, 28);
		panel.add(panelVolver);
		panelVolver.add(lblVolver);

		JLabel lblAdminIcon = new JLabel("");
		lblAdminIcon.setIcon(new ImageIcon(Imagenes.class.getResource("/images/Admin icon 80x95px.png")));
		lblAdminIcon.setBounds(25, 50, 80, 95);
		panel.add(lblAdminIcon);

		JPanel panelMinimize = new JPanel();
		panelMinimize.setLayout(null);
		panelMinimize.setBackground(Color.WHITE);
		panelMinimize.setBounds(524, 0, 40, 40);
		panel.add(panelMinimize);

		JLabel lblMinimize = new JLabel("-");
		lblMinimize.setHorizontalAlignment(SwingConstants.CENTER);
		lblMinimize.setFont(new Font("Roboto Black", Font.PLAIN, 24));
		lblMinimize.setBorder(null);
		lblMinimize.setBounds(0, 0, 40, 40);
		panelMinimize.add(lblMinimize);

		JPanel panelExit = new JPanel();
		panelExit.setLayout(null);
		panelExit.setBackground(Color.WHITE);
		panelExit.setBounds(566, 0, 40, 40);
		panel.add(panelExit);

		JLabel lblExit = new JLabel("X");
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);
		lblExit.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblExit.setBorder(null);
		lblExit.setBounds(0, 0, 40, 40);
		panelExit.add(lblExit);

		JPanel panelVolverMenu = new JPanel();
		panelVolverMenu.setBounds(288, 380, 98, 28);
		panel.add(panelVolverMenu);
		panelVolverMenu.setLayout(null);
		panelVolverMenu.setBackground(new Color(139, 0, 0));

		JLabel lblVolverMenu = new JLabel("Volver al men\u00FA");
		lblVolverMenu.setToolTipText("Volver al menú de Administrador");
		lblVolverMenu.setHorizontalAlignment(SwingConstants.CENTER);
		lblVolverMenu.setForeground(Color.WHITE);
		lblVolverMenu.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblVolverMenu.setBounds(0, 0, 98, 28);
		panelVolverMenu.add(lblVolverMenu);
		
		JLabel lblTitle = new JLabel("MODIFICADOR DE IM\u00C1GENES");
		lblTitle.setForeground(Color.BLACK);
		lblTitle.setFont(new Font("Roboto Black", Font.PLAIN, 16));
		lblTitle.setBounds(25, 13, 222, 25);
		panel.add(lblTitle);

		// Eventos Boton Volver al menú de Administrador

		lblVolverMenu.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				lblVolverMenu.setForeground(Color.black);
				panelVolverMenu.setBackground(new Color(170, 0, 0));
			}

			public void mouseExited(MouseEvent e) {
				lblVolverMenu.setForeground(Color.white);
				panelVolverMenu.setBackground(new Color(139, 0, 0));
			}

			public void mouseClicked(MouseEvent e) {

				if (panelModificar.isVisible() && panelEliminar.isVisible() || (panelModificar.isVisible())
						|| (panelEliminar.isVisible())) {
					dispose();
					MenuAdmin ir = new MenuAdmin();
					ir.setVisible(true);
				}
			}

			public void mousePressed(MouseEvent e) {
				panelVolverMenu.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton modificar

		lblModificar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelModificar.setBackground(new Color(170, 0, 0));
				lblModificar.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelModificar.setBackground(new Color(139, 0, 0));
				lblModificar.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				panelEliminar.setVisible(false);
				panelVolver.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelModificar.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos Boton Volver

		lblVolver.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelVolver.setBackground(new Color(170, 0, 0));
				lblVolver.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelVolver.setBackground(new Color(139, 0, 0));
				lblVolver.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {

				if (panelEliminar.isVisible() == true) {
					panelModificar.setVisible(true);
				}

				if (panelModificar.isVisible() == true) {
					panelEliminar.setVisible(true);
				}

				if (panelEliminar.isVisible() && panelModificar.isVisible()) {
					panelVolver.setVisible(false);
				}

			}

			public void mousePressed(MouseEvent e) {
				panelVolver.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton Eliminar

		lblEliminar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelEliminar.setBackground(new Color(170, 0, 0));
				lblEliminar.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelEliminar.setBackground(new Color(139, 0, 0));
				lblEliminar.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				panelModificar.setVisible(false);
				panelVolver.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelEliminar.setBackground(new Color(210, 0, 0));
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

package Vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class Descripciones extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Descripciones frame = new Descripciones();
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
	public Descripciones() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Descripciones.class.getResource("/images/Favicon JAVA.png")));
		setTitle("MODIFICADOR DE DESCRIPCIONES");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 606, 470);
		setLocationRelativeTo(null);
		setUndecorated(true);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panelLogo = new JPanel();
		panelLogo.setLayout(null);
		panelLogo.setBackground(new Color(139, 0, 0));
		panelLogo.setBounds(432, 47, 174, 423);
		contentPane.add(panelLogo);

		JLabel lbltxtLogo = new JLabel("AUTOMOTORA X");
		lbltxtLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lbltxtLogo.setForeground(Color.BLACK);
		lbltxtLogo.setFont(new Font("Roboto Black", Font.BOLD, 18));
		lbltxtLogo.setBounds(32, 159, 122, 22);
		panelLogo.add(lbltxtLogo);

		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon(Descripciones.class.getResource("/images/logo 100x100.png")));
		lblLogo.setBounds(44, 40, 100, 100);
		panelLogo.add(lblLogo);

		JLabel lbltxtAdmin = new JLabel("Admin Tools");
		lbltxtAdmin.setHorizontalAlignment(SwingConstants.CENTER);
		lbltxtAdmin.setForeground(Color.BLACK);
		lbltxtAdmin.setFont(new Font("Roboto", Font.BOLD, 14));
		lbltxtAdmin.setBounds(44, 192, 100, 40);
		panelLogo.add(lbltxtAdmin);

		JPanel panelEliminar = new JPanel();
		panelEliminar.setLayout(null);
		panelEliminar.setBackground(new Color(139, 0, 0));
		panelEliminar.setBounds(170, 416, 98, 28);
		contentPane.add(panelEliminar);

		JPanel panelModificar = new JPanel();
		panelModificar.setLayout(null);
		panelModificar.setBackground(new Color(139, 0, 0));
		panelModificar.setBounds(37, 416, 98, 28);
		contentPane.add(panelModificar);

		JLabel lblModificar = new JLabel("Modificar");
		lblModificar.setToolTipText("Modificar Descripciones");
		lblModificar.setHorizontalAlignment(SwingConstants.CENTER);
		lblModificar.setForeground(Color.WHITE);
		lblModificar.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblModificar.setBounds(0, 0, 98, 28);
		panelModificar.add(lblModificar);

		JLabel lblEliminar = new JLabel("Eliminar");
		lblEliminar.setToolTipText("Eliminar Descripciones");
		lblEliminar.setHorizontalAlignment(SwingConstants.CENTER);
		lblEliminar.setForeground(Color.WHITE);
		lblEliminar.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblEliminar.setBounds(0, 0, 98, 28);
		panelEliminar.add(lblEliminar);

		JPanel panelVolver = new JPanel();
		panelVolver.setLayout(null);
		panelVolver.setVisible(false);
		panelVolver.setBackground(new Color(139, 0, 0));
		panelVolver.setBounds(300, 416, 98, 28);
		contentPane.add(panelVolver);

		JLabel lblVolver = new JLabel("Volver");
		lblVolver.setToolTipText("Volver");
		lblVolver.setHorizontalAlignment(SwingConstants.CENTER);
		lblVolver.setForeground(Color.WHITE);
		lblVolver.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblVolver.setBounds(0, 0, 98, 28);
		panelVolver.add(lblVolver);

		JLabel lblIconAdmin = new JLabel("");
		lblIconAdmin.setIcon(new ImageIcon(Descripciones.class.getResource("/images/Admin icon 80x95px.png")));
		lblIconAdmin.setBounds(37, 47, 80, 95);
		contentPane.add(lblIconAdmin);

		JPanel panelVolverMenu = new JPanel();
		panelVolverMenu.setLayout(null);
		panelVolverMenu.setBackground(new Color(139, 0, 0));
		panelVolverMenu.setBounds(300, 377, 98, 28);
		contentPane.add(panelVolverMenu);

		JLabel lblVolverMenu = new JLabel("Volver al men\u00FA");
		lblVolverMenu.setToolTipText("Volver al men\u00FA");
		lblVolverMenu.setHorizontalAlignment(SwingConstants.CENTER);
		lblVolverMenu.setForeground(Color.WHITE);
		lblVolverMenu.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblVolverMenu.setBounds(0, 0, 98, 28);
		panelVolverMenu.add(lblVolverMenu);

		JPanel panelMinimize = new JPanel();
		panelMinimize.setLayout(null);
		panelMinimize.setBackground(Color.WHITE);
		panelMinimize.setBounds(524, 0, 40, 40);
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
		panelExit.setBounds(566, 0, 40, 40);
		contentPane.add(panelExit);

		JLabel lblExit = new JLabel("X");
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);
		lblExit.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblExit.setBorder(null);
		lblExit.setBounds(0, 0, 40, 40);
		panelExit.add(lblExit);
		
		JLabel lblTitle = new JLabel("MODIFICADOR DE DESCRIPCIONES");
		lblTitle.setForeground(Color.BLACK);
		lblTitle.setFont(new Font("Roboto Black", Font.PLAIN, 16));
		lblTitle.setBounds(37, 11, 264, 25);
		contentPane.add(lblTitle);

		// Eventos boton Volver al menu del admin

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

		// Eventos boton Modificar

		lblModificar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				lblModificar.setForeground(Color.black);
				panelModificar.setBackground(new Color(170, 0, 0));
			}

			public void mouseExited(MouseEvent e) {
				lblModificar.setForeground(Color.white);
				panelModificar.setBackground(new Color(139, 0, 0));
			}

			public void mouseClicked(MouseEvent e) {
				panelEliminar.setVisible(false);
				panelVolver.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelModificar.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton Volver

		lblVolver.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				lblVolver.setForeground(Color.black);
				panelVolver.setBackground(new Color(170, 0, 0));
			}

			public void mouseExited(MouseEvent e) {
				lblVolver.setForeground(Color.white);
				panelVolver.setBackground(new Color(139, 0, 0));
			}

			public void mouseClicked(MouseEvent e) {

				if (panelModificar.isVisible()) {
					panelEliminar.setVisible(true);
				}

				if (panelEliminar.isVisible()) {
					panelModificar.setVisible(true);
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
				lblEliminar.setForeground(Color.black);
				panelEliminar.setBackground(new Color(170, 0, 0));
			}

			public void mouseExited(MouseEvent e) {
				lblEliminar.setForeground(Color.white);
				panelEliminar.setBackground(new Color(139, 0, 0));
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

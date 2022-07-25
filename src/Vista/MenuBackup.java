package Vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;

public class MenuBackup extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					MenuBackup frame = new MenuBackup();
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
	public MenuBackup() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 480);
		setResizable(false);
		setUndecorated(true);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(new Color(139, 0, 0));
		panel.setBounds(480, 42, 170, 438);
		contentPane.add(panel);

		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon(MenuBackup.class.getResource("/images/logo 100x100.png")));
		lblLogo.setBounds(39, 10, 100, 100);
		panel.add(lblLogo);

		JLabel lbltxtLogo = new JLabel("AUTOMOTORA X");
		lbltxtLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lbltxtLogo.setForeground(Color.BLACK);
		lbltxtLogo.setFont(new Font("Roboto Black", Font.BOLD, 18));
		lbltxtLogo.setBounds(27, 122, 124, 22);
		panel.add(lbltxtLogo);

		JLabel lblBackupMen = new JLabel("Backup Men\u00FA");
		lblBackupMen.setHorizontalAlignment(SwingConstants.CENTER);
		lblBackupMen.setForeground(Color.BLACK);
		lblBackupMen.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblBackupMen.setBounds(39, 160, 100, 17);
		panel.add(lblBackupMen);

		JPanel panelImagenes = new JPanel();
		panelImagenes.setLayout(null);
		panelImagenes.setBackground(new Color(139, 0, 0));
		panelImagenes.setBounds(187, 229, 129, 38);
		contentPane.add(panelImagenes);

		JLabel lblImagenes = new JLabel("Im\u00E1genes");
		lblImagenes.setToolTipText("Ir al men\u00C3\u00BA de im\u00C3\u00A1genes");
		lblImagenes.setHorizontalAlignment(SwingConstants.CENTER);
		lblImagenes.setForeground(Color.WHITE);
		lblImagenes.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblImagenes.setBounds(0, 0, 129, 38);
		panelImagenes.add(lblImagenes);

		JPanel panelDescripciones = new JPanel();
		panelDescripciones.setLayout(null);
		panelDescripciones.setBackground(new Color(139, 0, 0));
		panelDescripciones.setBounds(187, 278, 129, 38);
		contentPane.add(panelDescripciones);

		JLabel lblDescripciones = new JLabel("Descripciones");
		lblDescripciones.setToolTipText("Ir al men\u00C3\u00BA de descripciones");
		lblDescripciones.setHorizontalAlignment(SwingConstants.CENTER);
		lblDescripciones.setForeground(Color.WHITE);
		lblDescripciones.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblDescripciones.setBounds(0, 0, 129, 38);
		panelDescripciones.add(lblDescripciones);

		JPanel panelSalir = new JPanel();
		panelSalir.setLayout(null);
		panelSalir.setBackground(new Color(139, 0, 0));
		panelSalir.setBounds(187, 328, 129, 38);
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
		panelProductos.setBounds(187, 180, 129, 38);
		contentPane.add(panelProductos);

		JLabel lblProductos = new JLabel("Productos");
		lblProductos.setToolTipText("Ir a ver los productos");
		lblProductos.setHorizontalAlignment(SwingConstants.CENTER);
		lblProductos.setForeground(Color.WHITE);
		lblProductos.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblProductos.setBounds(0, 0, 129, 38);
		panelProductos.add(lblProductos);

		JLabel lblIcon = new JLabel("");
		lblIcon.setBounds(24, 50, 100, 120);
		contentPane.add(lblIcon);
		lblIcon.setBackground(Color.WHITE);
		lblIcon.setIcon(new ImageIcon(MenuBackup.class.getResource("/images/AdminIcon 100x120.png")));

		JPanel panelMinimize = new JPanel();
		panelMinimize.setLayout(null);
		panelMinimize.setBackground(Color.WHITE);
		panelMinimize.setBounds(570, 0, 40, 40);
		contentPane.add(panelMinimize);

		JLabel lblMinimize = new JLabel("-");
		lblMinimize.setBounds(0, 0, 40, 40);
		panelMinimize.add(lblMinimize);
		lblMinimize.setHorizontalAlignment(SwingConstants.CENTER);
		lblMinimize.setFont(new Font("Roboto Black", Font.PLAIN, 22));
		lblMinimize.setBorder(null);

		JPanel panelExit = new JPanel();
		panelExit.setBounds(610, 0, 40, 40);
		contentPane.add(panelExit);
		panelExit.setLayout(null);
		panelExit.setBackground(Color.WHITE);

		JLabel lblExit = new JLabel("X");
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);
		lblExit.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblExit.setBorder(null);
		lblExit.setBounds(0, 0, 40, 40);
		panelExit.add(lblExit);
		
		JLabel lblTitle = new JLabel("MEN\u00DA DE BACKUP");
		lblTitle.setForeground(Color.BLACK);
		lblTitle.setFont(new Font("Roboto Black", Font.PLAIN, 16));
		lblTitle.setBounds(24, 14, 142, 26);
		contentPane.add(lblTitle);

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

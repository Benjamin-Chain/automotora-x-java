package Vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;

public class Productos extends JFrame {

	private JPanel contentPane;
	boolean a = false;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Productos frame = new Productos();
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
	public Productos() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Productos.class.getResource("/images/Favicon JAVA.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 820, 615);
		setLocationRelativeTo(null);
		setUndecorated(true);
		setResizable(false);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panelLogo = new JPanel();
		panelLogo.setLayout(null);
		panelLogo.setBackground(new Color(139, 0, 0));
		panelLogo.setBounds(643, 45, 177, 563);
		contentPane.add(panelLogo);

		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon(Productos.class.getResource("/images/logo_120x120.png")));
		lblLogo.setBounds(32, 32, 120, 120);
		panelLogo.add(lblLogo);

		JLabel lbltxtLogo = new JLabel("AUTOMOTORA X");
		lbltxtLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lbltxtLogo.setForeground(Color.BLACK);
		lbltxtLogo.setFont(new Font("Roboto Black", Font.PLAIN, 22));
		lbltxtLogo.setBounds(30, 167, 122, 22);
		panelLogo.add(lbltxtLogo);

		JLabel lblSubtitulo = new JLabel("Productos");
		lblSubtitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblSubtitulo.setFont(new Font("Roboto Black", Font.PLAIN, 18));
		lblSubtitulo.setForeground(Color.BLACK);
		lblSubtitulo.setBounds(51, 201, 83, 15);
		panelLogo.add(lblSubtitulo);

		JPanel panelProductos = new JPanel();
		panelProductos.setBackground(new Color(139, 0, 0));
		panelProductos.setBounds(29, 57, 588, 539);
		contentPane.add(panelProductos);
		panelProductos.setLayout(null);

		JPanel panelCarrito = new JPanel();
		panelCarrito.setBackground(Color.WHITE);
		panelCarrito.setBounds(12, 221, 183, 254);
		panelProductos.add(panelCarrito);
		panelCarrito.setLayout(null);

		JPanel panelCancelar = new JPanel();
		panelCancelar.setBounds(103, 216, 68, 26);
		panelCarrito.add(panelCancelar);
		panelCancelar.setBorder(new LineBorder(new Color(0, 0, 0)));
		panelCancelar.setBackground(new Color(139, 0, 0));
		panelCancelar.setLayout(null);

		JLabel lblCancelar = new JLabel("Cancelar");
		lblCancelar.setHorizontalAlignment(SwingConstants.CENTER);
		lblCancelar.setForeground(Color.BLACK);
		lblCancelar.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblCancelar.setBounds(0, 0, 68, 26);
		panelCancelar.add(lblCancelar);
		panelCancelar.setVisible(false);

		JPanel panelAceptar = new JPanel();
		panelAceptar.setBounds(12, 216, 68, 26);
		panelCarrito.add(panelAceptar);
		panelAceptar.setBorder(new LineBorder(new Color(0, 0, 0)));
		panelAceptar.setBackground(new Color(139, 0, 0));
		panelAceptar.setLayout(null);

		JLabel lblAceptar = new JLabel("Aceptar");
		lblAceptar.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblAceptar.setForeground(Color.BLACK);
		lblAceptar.setHorizontalAlignment(SwingConstants.CENTER);
		lblAceptar.setBounds(0, 0, 68, 26);
		panelAceptar.add(lblAceptar);

		JLabel lblPanel = new JLabel("Producto tal");
		lblPanel.setBounds(0, 0, 183, 254);
		panelCarrito.add(lblPanel);
		lblPanel.setBackground(Color.WHITE);
		lblPanel.setVerticalAlignment(SwingConstants.TOP);
		lblPanel.setHorizontalAlignment(SwingConstants.LEFT);
		lblPanel.setForeground(Color.BLACK);
		lblPanel.setVisible(false);
		panelAceptar.setVisible(false);
		panelCarrito.setVisible(false);

		JPanel panelVolver = new JPanel();
		panelVolver.setLayout(null);
		panelVolver.setBackground(Color.BLACK);
		panelVolver.setBounds(390, 493, 131, 34);
		panelProductos.add(panelVolver);

		JLabel lblVolver = new JLabel("VOLVER");
		lblVolver.setToolTipText("Volver al men\u00FA de Usuario");
		lblVolver.setBackground(Color.WHITE);
		lblVolver.setHorizontalAlignment(SwingConstants.CENTER);
		lblVolver.setForeground(Color.WHITE);
		lblVolver.setFont(new Font("Roboto Black", Font.BOLD, 15));
		lblVolver.setBounds(0, 0, 131, 34);
		panelVolver.add(lblVolver);

		JLabel lblCarrito = new JLabel("");
		lblCarrito.setToolTipText("Carrito de compras");
		lblCarrito.setIcon(new ImageIcon(Productos.class.getResource("/images/Carrito de compras.png")));
		lblCarrito.setBounds(22, 487, 40, 40);
		panelProductos.add(lblCarrito);

		JPanel Producto1 = new JPanel();
		Producto1.setBounds(71, 39, 200, 180);
		panelProductos.add(Producto1);
		Producto1.setLayout(null);

		JLabel lblImagen1 = new JLabel("");
		lblImagen1.setIcon(new ImageIcon(Productos.class.getResource("/images/Producto.png")));
		lblImagen1.setBounds(0, 0, 200, 180);
		Producto1.add(lblImagen1);

		JPanel Producto2 = new JPanel();
		Producto2.setBounds(321, 39, 200, 180);
		panelProductos.add(Producto2);
		Producto2.setLayout(null);

		JLabel lblImagen2 = new JLabel("");
		lblImagen2.setIcon(new ImageIcon(Productos.class.getResource("/images/Producto.png")));
		lblImagen2.setBounds(0, 0, 200, 180);
		Producto2.add(lblImagen2);

		JPanel Producto3 = new JPanel();
		Producto3.setBounds(71, 273, 200, 180);
		panelProductos.add(Producto3);
		Producto3.setLayout(null);

		JLabel lblImagen3 = new JLabel("");
		lblImagen3.setIcon(new ImageIcon(Productos.class.getResource("/images/Producto.png")));
		lblImagen3.setBounds(0, 0, 200, 190);
		Producto3.add(lblImagen3);

		JPanel Producto4 = new JPanel();
		Producto4.setBounds(321, 273, 200, 180);
		panelProductos.add(Producto4);
		Producto4.setLayout(null);

		JLabel lblImagen4 = new JLabel("");
		lblImagen4.setIcon(new ImageIcon(Productos.class.getResource("/images/Producto.png")));
		lblImagen4.setBounds(0, 0, 200, 180);
		Producto4.add(lblImagen4);

		JLabel lblCarritoDis = new JLabel("");
		lblCarritoDis.setIcon(new ImageIcon(Productos.class.getResource("/images/Carrito de compras.png")));
		lblCarritoDis.setToolTipText("Carrito de compras");
		lblCarritoDis.setBounds(22, 487, 40, 40);
		panelProductos.add(lblCarritoDis);

		JPanel panelMinimize = new JPanel();
		panelMinimize.setLayout(null);
		panelMinimize.setBackground(Color.WHITE);
		panelMinimize.setBounds(738, 0, 40, 40);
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
		panelExit.setBounds(780, 0, 40, 40);
		contentPane.add(panelExit);

		JLabel lblExit = new JLabel("X");
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);
		lblExit.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblExit.setBorder(null);
		lblExit.setBounds(0, 0, 40, 40);
		panelExit.add(lblExit);
		
		JLabel lblTitle = new JLabel("PRODUCTOS");
		lblTitle.setForeground(Color.BLACK);
		lblTitle.setFont(new Font("Roboto Black", Font.PLAIN, 16));
		lblTitle.setBounds(29, 14, 101, 24);
		contentPane.add(lblTitle);
		lblCarritoDis.setVisible(false);

		// Eventos boton Volver al men� de Usuario

		lblVolver.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelVolver.setBackground(Color.white);
				lblVolver.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelVolver.setBackground(Color.black);
				lblVolver.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				dispose();
				
				MenuAdmin ir = new MenuAdmin();
				ir.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelVolver.setBackground(new Color(180, 180, 180));
				lblVolver.setForeground(Color.black);
			}

		});

		// Eventos imagen Producto1

		lblImagen1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				dispose();
				Producto1 mostrar = new Producto1();
				mostrar.setVisible(true);
			}

			public void mouseEntered(MouseEvent e) {
				if (lblImagen1.getIcon() == null) {
					lblImagen1
							.setIcon(new ImageIcon(Productos.class.getResource("/images/Producto no disponible.png")));
				} else {
					lblImagen1.setCursor(new Cursor(Cursor.HAND_CURSOR));
				}

			}
		});

		// Eventos imagen Producto2

		lblImagen2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (lblImagen2.getIcon() == null) {

				} else {
					dispose();
					Producto2 mostrar = new Producto2();
					mostrar.setVisible(true);
				}

			}

			public void mouseEntered(MouseEvent e) {
				if (lblImagen2.getIcon() == null) {
					lblImagen2
							.setIcon(new ImageIcon(Productos.class.getResource("/images/Producto no disponible.png")));
				} else {
					lblImagen2.setCursor(new Cursor(Cursor.HAND_CURSOR));
				}

			}
		});

		// Eventos imagen Producto3

		lblImagen3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (lblImagen3.getIcon() == null) {

				} else {
					dispose();
					Producto3 mostrar = new Producto3();
					mostrar.setVisible(true);
				}

			}

			public void mouseEntered(MouseEvent e) {
				if (lblImagen3.getIcon() == null) {
					lblImagen3
							.setIcon(new ImageIcon(Productos.class.getResource("/images/Producto no disponible.png")));
				} else {
					lblImagen3.setCursor(new Cursor(Cursor.HAND_CURSOR));
				}

			}
		});

		// Eventos imagen Producto4

		lblImagen4.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (lblImagen4.getIcon() == null) {

				} else {
					dispose();
					Producto4 mostrar = new Producto4();
					mostrar.setVisible(true);
				}

			}

			public void mouseEntered(MouseEvent e) {
				if (lblImagen4.getIcon() == null) {
					lblImagen4
							.setIcon(new ImageIcon(Productos.class.getResource("/images/Producto no disponible.png")));
				} else {
					lblImagen4.setCursor(new Cursor(Cursor.HAND_CURSOR));
				}

			}
		});

		// Eventos boton Carrito

		lblCarrito.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				panelCarrito.setVisible(true);
				panelAceptar.setVisible(true);
				panelCancelar.setVisible(true);
				lblPanel.setVisible(true);
				lblCarrito.setVisible(false);
				lblCarritoDis.setVisible(true);
			}

		});

		// Eventos boton Carrito disapear

		lblCarritoDis.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				panelCarrito.setVisible(false);
				lblCarrito.setVisible(true);
				lblCarritoDis.setVisible(false);
			}

		});

		// Eventos boton Carrito Aceptar

		lblAceptar.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				panelCarrito.setVisible(false);
			}

			public void mousePressed(MouseEvent e) {
				panelAceptar.setBackground(new Color(210, 7, 7));
			}

			public void mouseEntered(MouseEvent e) {
				panelAceptar.setBackground(new Color(180, 0, 0));
			}

			public void mouseExited(MouseEvent e) {
				panelAceptar.setBackground(new Color(139, 0, 0));
			}

		});

		// Eventos boton Carrito Cancelar

		lblCancelar.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				panelCarrito.setVisible(false);
			}

			public void mousePressed(MouseEvent e) {
				panelCancelar.setBackground(new Color(210, 7, 7));
			}

			public void mouseEntered(MouseEvent e) {
				panelCancelar.setBackground(new Color(180, 0, 0));
			}

			public void mouseExited(MouseEvent e) {
				panelCancelar.setBackground(new Color(139, 0, 0));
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

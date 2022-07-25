package Vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;

public class Producto1 extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Producto1 frame = new Producto1();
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
	public Producto1() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Producto1.class.getResource("/images/Favicon JAVA.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 830, 490);
		setResizable(false);
		setUndecorated(true);
		setLocationRelativeTo(null);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panelBordes = new JPanel();
		panelBordes.setBackground(new Color(88, 7, 7));
		panelBordes.setBounds(16, 52, 620, 412);
		contentPane.add(panelBordes);
		panelBordes.setLayout(null);

		JLabel lblImagen = new JLabel("");
		lblImagen.setBounds(12, 12, 600, 390);
		panelBordes.add(lblImagen);
		lblImagen.setIcon(new ImageIcon(Producto1.class.getResource("/images/Producto1.png")));

		JPanel panelMinimize = new JPanel();
		panelMinimize.setLayout(null);
		panelMinimize.setBackground(Color.WHITE);
		panelMinimize.setBounds(748, 0, 40, 40);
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
		panelExit.setBounds(790, 0, 40, 40);
		contentPane.add(panelExit);

		JLabel lblExit = new JLabel("X");
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);
		lblExit.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblExit.setBorder(null);
		lblExit.setBounds(0, 0, 40, 40);
		panelExit.add(lblExit);

		JPanel panelRed = new JPanel();
		panelRed.setLayout(null);
		panelRed.setBackground(new Color(139, 0, 0));
		panelRed.setBounds(667, 52, 153, 412);
		contentPane.add(panelRed);

		JLabel lblCaracteristicas = new JLabel("Caracteristicas");
		lblCaracteristicas.setForeground(Color.WHITE);
		lblCaracteristicas.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblCaracteristicas.setBounds(30, 34, 94, 15);
		panelRed.add(lblCaracteristicas);

		JPanel panelAlquilar = new JPanel();
		panelAlquilar.setLayout(null);
		panelAlquilar.setBorder(null);
		panelAlquilar.setBackground(new Color(88, 7, 7));
		panelAlquilar.setBounds(10, 344, 133, 26);
		panelRed.add(panelAlquilar);

		JLabel lblAlquilar = new JLabel("Alquilar");
		lblAlquilar.setHorizontalAlignment(SwingConstants.CENTER);
		lblAlquilar.setForeground(Color.WHITE);
		lblAlquilar.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblAlquilar.setBounds(0, 0, 137, 26);
		panelAlquilar.add(lblAlquilar);

		JPanel panelVolver = new JPanel();
		panelVolver.setLayout(null);
		panelVolver.setBackground(new Color(88, 7, 7));
		panelVolver.setBounds(10, 374, 133, 26);
		panelRed.add(panelVolver);

		JLabel lblVolver = new JLabel("Volver");
		lblVolver.setHorizontalAlignment(SwingConstants.CENTER);
		lblVolver.setForeground(Color.WHITE);
		lblVolver.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblVolver.setBounds(0, 0, 133, 26);
		panelVolver.add(lblVolver);

		JPanel panelTexto = new JPanel();
		panelTexto.setLayout(null);
		panelTexto.setBackground(Color.WHITE);
		panelTexto.setBounds(10, 61, 133, 272);
		panelRed.add(panelTexto);
		
		JLabel lblTitle = new JLabel("PRODUCTO");
		lblTitle.setForeground(Color.BLACK);
		lblTitle.setFont(new Font("Roboto Black", Font.PLAIN, 16));
		lblTitle.setBounds(16, 11, 115, 30);
		contentPane.add(lblTitle);

		// Eventos boton Volver

		lblVolver.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				panelVolver.setBackground(new Color(150, 7, 7));
				lblVolver.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				lblVolver.setForeground(Color.WHITE);
				panelVolver.setBackground(new Color(88, 7, 7));
			}

			public void mousePressed(MouseEvent e) {
				panelVolver.setBackground(new Color(180, 7, 7));
			}

			public void mouseClicked(MouseEvent e) {
				dispose();
				Productos ir = new Productos();
				ir.setVisible(true);
			}
		});

		// Eventos boton Alquilar

		lblAlquilar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelAlquilar.setBackground(new Color(150, 7, 7));
				lblAlquilar.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelAlquilar.setBackground(new Color(88, 7, 7));
				lblAlquilar.setForeground(Color.white);
			}

			public void mousePressed(MouseEvent e) {
				panelAlquilar.setBackground(new Color(180, 7, 7));
			}

			public void mouseClicked(MouseEvent e) {
				dispose();
				JOptionPane.showMessageDialog(null, "Se agrego al carrito de compras!",
						"Agregado al carrito de compras", JOptionPane.INFORMATION_MESSAGE);
				Productos ir = new Productos();
				ir.setVisible(true);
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

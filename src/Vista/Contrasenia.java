package Vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import Modelo.Admin;

public class Contrasenia extends JFrame {

	private JPanel contentPane;
	private JPasswordField passwordField;
	private static Admin priv;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Contrasenia frame = new Contrasenia(priv);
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
	
	public Contrasenia(Admin priv) {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Contrasenia.class.getResource("/images/Favicon JAVA.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 360, 230);
		setLocationRelativeTo(null);
		setUndecorated(true);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new LineBorder(new Color(0, 0, 0)));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblContrasenia = new JLabel("CONTRASE\u00D1A");
		lblContrasenia .setForeground(Color.BLACK);
		lblContrasenia .setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblContrasenia .setBounds(28, 11, 99, 25);
		contentPane.add(lblContrasenia);

		JPanel panelExit = new JPanel();
		panelExit.setLayout(null);
		panelExit.setBackground(Color.WHITE);
		panelExit.setBounds(320, 1, 39, 39);
		contentPane.add(panelExit);

		JLabel lblExit = new JLabel("X");
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);
		lblExit.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblExit.setBorder(null);
		lblExit.setBounds(0, 0, 40, 40);
		panelExit.add(lblExit);

		JPanel panelContrasenia = new JPanel();
		panelContrasenia.setBackground(new Color(180, 0, 0));
		panelContrasenia.setBounds(1, 40, 358, 190);
		contentPane.add(panelContrasenia);
		panelContrasenia .setLayout(null);

		JSeparator separator = new JSeparator();
		separator.setForeground(Color.BLACK);
		separator.setBackground(Color.BLACK);
		separator.setBounds(26, 98, 135, 2);
		panelContrasenia.add(separator);

		JLabel lblPassword = new JLabel("Ingrese su contrase\u00F1a");
		lblPassword.setBounds(26, 43, 145, 25);
		panelContrasenia.add(lblPassword);
		lblPassword.setForeground(Color.BLACK);
		lblPassword.setFont(new Font("Roboto Black", Font.PLAIN, 14));

		passwordField = new JPasswordField();
		passwordField.setFocusable(true);
		passwordField.setToolTipText("Ingrese la contrase\u00F1a");
		passwordField.setEchoChar('*');
		passwordField.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		passwordField.setBackground(new Color(180, 0, 0));
		passwordField.setForeground(Color.white);
		passwordField.setBounds(26, 76, 135, 20);
		passwordField.setBorder(null);
		passwordField.setText("********");
		panelContrasenia.add(passwordField);

		JPanel panelCancelar = new JPanel();
		panelCancelar.setBackground(new Color(139, 0, 0));
		panelCancelar.setBounds(26, 142, 135, 31);
		panelContrasenia.add(panelCancelar);
		panelCancelar.setLayout(null);

		JLabel lblCancelar = new JLabel("Cancelar");
		lblCancelar.setBackground(Color.RED);
		lblCancelar.setHorizontalAlignment(SwingConstants.CENTER);
		lblCancelar.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblCancelar.setForeground(Color.WHITE);
		lblCancelar.setBounds(0, 0, 135, 31);
		panelCancelar.add(lblCancelar);

		JPanel panelConfirmar = new JPanel();
		panelConfirmar.setBackground(new Color(139, 0, 0));
		panelConfirmar.setBounds(213, 142, 135, 31);
		panelContrasenia.add(panelConfirmar);
		panelConfirmar.setLayout(null);

		JLabel lblConfirmar = new JLabel("Confirmar");
		lblConfirmar.setHorizontalAlignment(SwingConstants.CENTER);
		lblConfirmar.setForeground(Color.WHITE);
		lblConfirmar.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lblConfirmar.setBackground(Color.RED);
		lblConfirmar.setBounds(0, 0, 135, 31);
		panelConfirmar.add(lblConfirmar);

		JLabel lblIcon = new JLabel("");
		lblIcon.setIcon(new ImageIcon(Contrasenia.class.getResource("/images/logo 100x100.png")));
		lblIcon.setBounds(242, 21, 106, 100);
		panelContrasenia.add(lblIcon);

		JLabel lblAbierto = new JLabel("");
		lblAbierto.setVisible(false);
		lblAbierto.setBackground(Color.BLACK);
		lblAbierto.setIcon(new ImageIcon(Contrasenia.class.getResource("/images/OjoAbierto.png")));
		lblAbierto.setBounds(169, 60, 40, 40);
		panelContrasenia.add(lblAbierto);

		JLabel lblCerrado = new JLabel("");
		lblCerrado.setBackground(Color.BLACK);
		lblCerrado.setIcon(new ImageIcon(Contrasenia.class.getResource("/images/OjoCerrado.png")));
		lblCerrado.setBounds(169, 60, 40, 40);
		panelContrasenia.add(lblCerrado);

		JPanel panelMinimize = new JPanel();
		panelMinimize.setLayout(null);
		panelMinimize.setBackground(Color.WHITE);
		panelMinimize.setBounds(280, 1, 40, 39);
		contentPane.add(panelMinimize);

		JLabel lblMinimize = new JLabel("-");
		lblMinimize.setHorizontalAlignment(SwingConstants.CENTER);
		lblMinimize.setFont(new Font("Roboto Black", Font.PLAIN, 24));
		lblMinimize.setBorder(null);
		lblMinimize.setBounds(0, 0, 40, 40);
		panelMinimize.add(lblMinimize);

		// Eventos boton Cancelar

		lblCancelar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelCancelar.setBackground(new Color(145, 0, 0));
			}

			public void mouseExited(MouseEvent e) {
				panelCancelar.setBackground(new Color(139, 0, 0));
				lblCancelar.setForeground(Color.white);
			}

			public void mousePressed(MouseEvent e) {
				lblCancelar.setForeground(Color.LIGHT_GRAY);
				panelCancelar.setBackground(new Color(125, 0, 0));
			}

			public void mouseClicked(MouseEvent e) {
				dispose();
				Login ir = new Login();
				ir.setVisible(true);
			}

		});

		// Eventos boton Confirmar

		lblConfirmar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelConfirmar.setBackground(new Color(145, 0, 0));
			}

			public void mouseExited(MouseEvent e) {
				panelConfirmar.setBackground(new Color(139, 0, 0));
				lblConfirmar.setForeground(Color.white);
			}

			public void mousePressed(MouseEvent e) {
				lblConfirmar.setForeground(Color.LIGHT_GRAY);
				panelConfirmar.setBackground(new Color(125, 0, 0));
			}

			public void mouseClicked(MouseEvent e) {

				if (String.valueOf(passwordField.getPassword()).equals("1234")
						&& priv.getNombrePredeterminado().equalsIgnoreCase("Admin")) {
					dispose();
					MenuAdmin ir = new MenuAdmin();
					ir.setVisible(true);
				} else if (String.valueOf(passwordField.getPassword()).equals("5678")
						&& priv.getNombrePredeterminado().equalsIgnoreCase("Backup")) {
					dispose();
					MenuBackup ir = new MenuBackup();
					ir.setVisible(true);
				} else {
					JOptionPane.showMessageDialog(null, "Contrase\u00F1a Incorrecta", "Incorrecto",
							JOptionPane.ERROR_MESSAGE);
				}
				
				if(priv.getNombrePredeterminado()==null) {
					JOptionPane.showMessageDialog(null, "Vacio");
				}

			}
		});

		// Eventos contrase\u00F1a

		if (passwordField.isFocusable()) {
			passwordField.setText("");
			passwordField.setFocusable(true);
		}

		passwordField.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				if (String.valueOf(passwordField.getPassword()).equals("********")) {
					passwordField.setText("");
				}

			}

			public void mouseExited(MouseEvent e) {
				if (String.valueOf(passwordField.getPassword()).equals("")) {
					passwordField.setText("********");
					passwordField.setFocusable(false);
				}
			}

			public void mouseClicked(MouseEvent e) {
				passwordField.setFocusable(true);
			}

		});

		lblCerrado.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				lblCerrado.setVisible(false);
				lblAbierto.setVisible(true);

				passwordField.setEchoChar((char) 0);
			}

		});

		lblAbierto.addMouseListener(new MouseAdapter() {

			public void mouseClicked(MouseEvent e) {
				lblCerrado.setVisible(true);
				lblAbierto.setVisible(false);

				passwordField.setEchoChar('*');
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

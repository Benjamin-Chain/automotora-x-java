package Vista;

import java.awt.*;
import java.util.regex.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import Controlador.ClienteC;
import Modelo.Cliente;
import Modelo.Admin;
import Vista.Mantenimiento;

public class Login extends JFrame {

	private JPanel contentPane;
	private static JTextField txtUC;
	private JTextField txtNombre;
	private JTextField txtEmail;
	private JTextField txtApellido;
	private JTextField txtTC;
	private Admin priv;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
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
	public Login() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Login.class.getResource("/images/Favicon JAVA.png")));
		setTitle("Login");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 450);
		setResizable(false);
		setLocationRelativeTo(null);
		setUndecorated(true);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panelLogo = new JPanel();
		panelLogo.setBounds(0, 0, 172, 450);
		panelLogo.setBackground(new Color(139, 0, 0));
		contentPane.add(panelLogo);
		panelLogo.setLayout(null);

		JLabel lblIcon = new JLabel("");
		lblIcon.setBounds(38, 11, 100, 100);
		panelLogo.add(lblIcon);
		lblIcon.setIcon(new ImageIcon(Login.class.getResource("/images/logo.png")));

		JLabel lblLogin = new JLabel("Registro de usuarios");
		lblLogin.setForeground(Color.BLACK);
		lblLogin.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogin.setFont(new Font("Roboto Black", Font.BOLD, 16));
		lblLogin.setBounds(5, 144, 164, 23);
		panelLogo.add(lblLogin);

		JPanel panelContenido = new JPanel();
		panelContenido.setBackground(Color.WHITE);
		panelContenido.setBounds(170, 0, 480, 450);
		contentPane.add(panelContenido);
		panelContenido.setLayout(null);

		JLabel lblNombreApellido = new JLabel("Ingrese el nombre y apellido del cliente");
		lblNombreApellido.setBounds(52, 123, 284, 27);
		panelContenido.add(lblNombreApellido);
		lblNombreApellido.setHorizontalAlignment(SwingConstants.CENTER);
		lblNombreApellido.setForeground(Color.BLACK);
		lblNombreApellido.setFont(new Font("Roboto Black", Font.PLAIN, 16));

		JLabel lblEmail = new JLabel("Ingrese el email del cliente");
		lblEmail.setBounds(52, 227, 200, 27);
		panelContenido.add(lblEmail);
		lblEmail.setForeground(Color.BLACK);
		lblEmail.setFont(new Font("Roboto Black", Font.PLAIN, 16));

		JLabel lblUC = new JLabel("Ingrese su Usuario/C\u00E9dula");
		lblUC.setBounds(52, 49, 193, 27);
		panelContenido.add(lblUC);
		lblUC.setForeground(Color.BLACK);
		lblUC.setFont(new Font("Roboto Black", Font.PLAIN, 16));

		JSeparator separator1 = new JSeparator();
		separator1.setForeground(Color.BLACK);
		separator1.setBackground(new Color(139, 0, 0));
		separator1.setBounds(52, 107, 300, 5);
		panelContenido.add(separator1);

		JSeparator separator2 = new JSeparator();
		separator2.setForeground(Color.BLACK);
		separator2.setBackground(new Color(139, 0, 0));
		separator2.setBounds(52, 173, 300, 5);
		panelContenido.add(separator2);

		txtUC = new JTextField();
		txtUC.setBounds(52, 87, 300, 20);
		panelContenido.add(txtUC);
		txtUC.setHorizontalAlignment(SwingConstants.LEFT);
		txtUC.setToolTipText("Ingrese su Usuario o C\u00E9dula");
		txtUC.setForeground(Color.LIGHT_GRAY);
		txtUC.setBorder(null);
		txtUC.setText("C\u00E9dula o Usuario");
		txtUC.setFont(new Font("Roboto Medium", Font.PLAIN, 14));
		txtUC.setColumns(10);
		txtUC.setFocusable(false);

		txtApellido = new JTextField();
		txtApellido.setBounds(52, 190, 300, 20);
		panelContenido.add(txtApellido);
		txtApellido.setToolTipText("Ingrese el apellido del cliente");
		txtApellido.setText("Apellido");
		txtApellido.setHorizontalAlignment(SwingConstants.LEFT);
		txtApellido.setForeground(Color.LIGHT_GRAY);
		txtApellido.setFont(new Font("Roboto Medium", Font.PLAIN, 14));
		txtApellido.setFocusable(false);
		txtApellido.setColumns(10);
		txtApellido.setBorder(null);

		JSeparator separator3 = new JSeparator();
		separator3.setForeground(Color.BLACK);
		separator3.setBackground(new Color(139, 0, 0));
		separator3.setBounds(52, 210, 300, 5);
		panelContenido.add(separator3);

		txtEmail = new JTextField();
		txtEmail.setBounds(52, 255, 300, 20);
		panelContenido.add(txtEmail);
		txtEmail.setText("Email");
		txtEmail.setToolTipText("Ingrese el email");
		txtEmail.setHorizontalAlignment(SwingConstants.LEFT);
		txtEmail.setForeground(Color.LIGHT_GRAY);
		txtEmail.setFont(new Font("Roboto Medium", Font.PLAIN, 14));
		txtEmail.setFocusable(false);
		txtEmail.setColumns(10);
		txtEmail.setBorder(null);

		txtNombre = new JTextField();
		txtNombre.setBounds(52, 153, 300, 20);
		panelContenido.add(txtNombre);
		txtNombre.setToolTipText("Ingrese el nombre del cliente");
		txtNombre.setText("Nombre");
		txtNombre.setHorizontalAlignment(SwingConstants.LEFT);
		txtNombre.setForeground(Color.LIGHT_GRAY);
		txtNombre.setFont(new Font("Roboto Medium", Font.PLAIN, 14));
		txtNombre.setFocusable(false);
		txtNombre.setColumns(10);
		txtNombre.setBorder(null);

		JSeparator separator4 = new JSeparator();
		separator4.setForeground(Color.BLACK);
		separator4.setBackground(new Color(139, 0, 0));
		separator4.setBounds(52, 276, 300, 5);
		panelContenido.add(separator4);

		JPanel panelRegistrar = new JPanel();
		panelRegistrar.setBounds(215, 385, 121, 31);
		panelContenido.add(panelRegistrar);
		panelRegistrar.setLayout(null);
		panelRegistrar.setBackground(new Color(139, 7, 7));

		JLabel lblRegistrar = new JLabel("Registrar");
		lblRegistrar.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegistrar.setForeground(Color.BLACK);
		lblRegistrar.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblRegistrar.setBounds(0, 0, 121, 31);
		panelRegistrar.add(lblRegistrar);

		JPanel panelConfirmar = new JPanel();
		panelConfirmar.setBounds(52, 385, 121, 31);
		panelContenido.add(panelConfirmar);
		panelConfirmar.setBackground(new Color(139, 7, 7));
		panelConfirmar.setLayout(null);

		JLabel lblConfirmar = new JLabel("Confirmar");
		lblConfirmar.setForeground(Color.BLACK);
		lblConfirmar.setHorizontalAlignment(SwingConstants.CENTER);
		lblConfirmar.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblConfirmar.setBounds(0, 0, 121, 31);
		panelConfirmar.add(lblConfirmar);

		JPanel panelExit = new JPanel();
		panelExit.setBackground(Color.WHITE);
		panelExit.setBounds(440, 0, 40, 40);
		panelContenido.add(panelExit);
		panelExit.setLayout(null);

		JLabel lblExit = new JLabel("X");
		lblExit.setBorder(null);
		lblExit.setBounds(0, 0, 40, 40);
		panelExit.add(lblExit);
		lblExit.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);

		JPanel panelMinimize = new JPanel();
		panelMinimize.setLayout(null);
		panelMinimize.setBackground(Color.WHITE);
		panelMinimize.setBounds(400, 0, 40, 40);
		panelContenido.add(panelMinimize);

		JLabel lblMinimize = new JLabel("-");
		lblMinimize.setHorizontalAlignment(SwingConstants.CENTER);
		lblMinimize.setFont(new Font("Roboto Black", Font.PLAIN, 24));
		lblMinimize.setBorder(null);
		lblMinimize.setBounds(0, 0, 40, 40);
		panelMinimize.add(lblMinimize);

		JLabel lblTC = new JLabel("Ingrese el tel\u00E9fono o celular (OPCIONAL)");
		lblTC.setForeground(Color.BLACK);
		lblTC.setFont(new Font("Roboto Black", Font.PLAIN, 16));
		lblTC.setBounds(52, 294, 300, 27);
		panelContenido.add(lblTC);

		txtTC = new JTextField();
		txtTC.setToolTipText("Ingrese el tel\u00E9fono o celular");
		txtTC.setText("Tel\u00E9fono o Celular");
		txtTC.setHorizontalAlignment(SwingConstants.LEFT);
		txtTC.setForeground(Color.LIGHT_GRAY);
		txtTC.setFont(new Font("Roboto Medium", Font.PLAIN, 14));
		txtTC.setFocusable(false);
		txtTC.setColumns(10);
		txtTC.setBorder(null);
		txtTC.setBounds(52, 322, 284, 20);
		panelContenido.add(txtTC);

		JSeparator separator4_1 = new JSeparator();
		separator4_1.setForeground(Color.BLACK);
		separator4_1.setBackground(new Color(139, 0, 0));
		separator4_1.setBounds(52, 343, 300, 5);
		panelContenido.add(separator4_1);

		// Eventos boton Confirmar

		lblConfirmar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelConfirmar.setBackground(new Color(180, 0, 0));
				lblConfirmar.setForeground(Color.white);
			}

			public void mouseExited(MouseEvent e) {
				panelConfirmar.setBackground(new Color(139, 7, 7));
				lblConfirmar.setForeground(Color.black);
			}

			public void mousePressed(MouseEvent e) {
				panelConfirmar.setBackground(new Color(210, 0, 0));
			}

			public void mouseClicked(MouseEvent e) {

				// Validacion
				if ((txtUC.getText().length() > 8) || txtUC.getText().length() < 8) {

					if (txtUC.getText().equalsIgnoreCase("admin") || txtUC.getText().equalsIgnoreCase("backup")) {
						priv = new Admin(txtUC.getText());
						JOptionPane.showMessageDialog(null, "Usuario Valido", "Usuario valido",
								JOptionPane.INFORMATION_MESSAGE);
					} else {
						JOptionPane.showMessageDialog(null, "Usuario invalido", "Usuario invalido",
								JOptionPane.ERROR_MESSAGE);
					}

				}

				if (txtUC.getText().equalsIgnoreCase("Admin") || txtUC.getText().equalsIgnoreCase("Backup")) {
					dispose();
					Contrasenia ir = new Contrasenia(priv);
					ir.setVisible(true);

				}

			}

		});

		// Eventos boton Registrar

		lblRegistrar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				lblRegistrar.setForeground(Color.white);
				panelRegistrar.setBackground(new Color(180, 0, 0));
			}

			public void mouseExited(MouseEvent e) {
				lblRegistrar.setForeground(Color.black);
				panelRegistrar.setBackground(new Color(139, 7, 7));
			}

			public void mousePressed(MouseEvent e) {
				panelRegistrar.setBackground(new Color(210, 0, 0));

				// Validación de vacios Cédula o Usuario

				if (txtUC.getText().length() == 8 && !txtUC.getText().equals("C\u00E9dula o Usuario")) {

					// Validación de vacios y longitud Nombre

					if (!txtNombre.getText().equals("") && txtNombre.getText().length() >= 2
							&& !txtNombre.getText().equals("Nombre")) {

						// Validación de vacios y longitud Apellido

						if (!txtApellido.getText().equals("") && txtApellido.getText().length() >= 2
								&& !txtApellido.getText().equals("Apellido")) {

							// Validación de vacios y longitud Email

							if (!(txtEmail.getText().equals("")) && txtEmail.getText().length() >= 10) {
								// Patron para validar el email
								Pattern patron = Pattern.compile("^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@"
										+ "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$");

								Matcher validacion = patron.matcher(txtEmail.getText());

								if (validacion.find() == true) {

									ClienteC consu = new ClienteC();
									Mantenimiento subir = new Mantenimiento();

									if (consu.Buscar(Integer.parseInt(txtUC.getText())) == false) {

										// El teléfono es opcional: si no tiene 8 o 9 dígitos se guarda 0.
										int telefono = 0;
										if (txtTC.getText().matches("\\d{8,9}")) {
											telefono = Integer.parseInt(txtTC.getText());
										}

										boolean registrado = consu.Registrar(Integer.parseInt(txtUC.getText()), txtNombre.getText(),
												txtApellido.getText(), txtEmail.getText(), telefono);

										if (registrado) {
											JOptionPane.showMessageDialog(null, "Se registro correctamente",
													"Agregando a la base de datos", JOptionPane.INFORMATION_MESSAGE);
										} else {
											JOptionPane.showMessageDialog(null, "No se pudo guardar en la base de datos",
													"Intente de nuevo", JOptionPane.ERROR_MESSAGE);
										}

									} else {

										setVisible(true);
										JOptionPane.showMessageDialog(null, "Se registro anteriormente",
												"Intente de nuevo", JOptionPane.ERROR_MESSAGE);

									}

								} else {
									JOptionPane.showMessageDialog(null, "Ha ocurrido un error", "Intente de nuevo",
											JOptionPane.ERROR_MESSAGE);
								}

							} else {
								JOptionPane.showMessageDialog(null, "Ingrese email valido",
										"Error al ingresar el email", JOptionPane.ERROR_MESSAGE);
							}

						} else {
							JOptionPane.showMessageDialog(null, "Ingrese un apellido valido",
									"Error al ingresar un apellido", JOptionPane.ERROR_MESSAGE);
						}

					} else {
						JOptionPane.showMessageDialog(null, "Ingrese un nombre valido", "Error al ingresar un nombre",
								JOptionPane.ERROR_MESSAGE);
					}

				} else {
					JOptionPane.showMessageDialog(null, "Ingrese una c\u00E9dula valida",
							"Error al ingresar c\u00E9dula", JOptionPane.ERROR_MESSAGE);
				}
			}

		});

		// Eventos de Usuario

		txtUC.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				txtUC.setFocusable(true);
			}

			public void mousePressed(MouseEvent e) {

				if (txtUC.getText().equals("C\u00E9dula o Usuario")) {
					txtUC.setText("");
					txtUC.setForeground(Color.black);
				}

				if (txtNombre.getText().equals("")) {
					txtNombre.setText("Nombre");
					txtNombre.setForeground(Color.lightGray);
				}

				if (txtApellido.getText().equals("")) {
					txtApellido.setText("Apellido");
					txtApellido.setForeground(Color.lightGray);
				}

				if (txtEmail.getText().equals("")) {
					txtEmail.setText("Email");
					txtEmail.setForeground(Color.lightGray);
				}

				if (txtTC.getText().equals("")) {
					txtTC.setText("Tel\u00E9fono o Celular");
					txtTC.setForeground(Color.lightGray);
				}

			}

		});

		// Evento enter txtUC
		txtUC.addKeyListener(new KeyAdapter() {
			public void keyReleased(KeyEvent e) {

				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					txtNombre.requestFocus();
					if (txtNombre.getText().equals("Nombre")) {
						txtNombre.setText("");
						txtNombre.setForeground(Color.black);
					}

				}

			}
		});

		// Eventos de Nombre

		txtNombre.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				txtNombre.setFocusable(true);
			}

			public void mousePressed(MouseEvent e) {

				if (txtUC.getText().equals("")) {
					txtUC.setText("C\u00E9dula o Usuario");
					txtUC.setForeground(Color.lightGray);
				}

				if (txtNombre.getText().equals("Nombre") || txtNombre.isRequestFocusEnabled()) {
					txtNombre.setText("");
					txtNombre.setForeground(Color.black);
				}

				if (txtApellido.getText().equals("")) {
					txtApellido.setText("Apellido");
					txtApellido.setForeground(Color.lightGray);
				}

				if (txtEmail.getText().equals("")) {
					txtEmail.setText("Email");
					txtEmail.setForeground(Color.lightGray);
				}

				if (txtTC.getText().equals("")) {
					txtTC.setText("Tel\u00E9fono o Celular");
					txtTC.setForeground(Color.lightGray);
				}

			}

		});

		txtNombre.addKeyListener(new KeyAdapter() {

			public void keyReleased(KeyEvent e) {

				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					txtApellido.requestFocus();
					if (txtApellido.getText().equals("Apellido")) {
						txtApellido.setText("");
						txtApellido.setForeground(Color.black);
					}

				}
			}

		});

		// Eventos de Apellido

		txtApellido.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				txtApellido.setFocusable(true);
			}

			public void mousePressed(MouseEvent e) {

				if (txtUC.getText().equals("")) {
					txtUC.setText("C\u00E9dula o Usuario");
					txtUC.setForeground(Color.lightGray);
				}

				if (txtNombre.getText().equals("")) {
					txtNombre.setText("Nombre");
					txtNombre.setForeground(Color.lightGray);
				}

				if (txtApellido.getText().equals("Apellido")) {
					txtApellido.setText("");
					txtApellido.setForeground(Color.black);
				}

				if (txtEmail.getText().equals("")) {
					txtEmail.setText("Email");
					txtEmail.setForeground(Color.lightGray);
				}

				if (txtTC.getText().equals("")) {
					txtTC.setText("Tel\u00E9fono o Celular");
					txtTC.setForeground(Color.lightGray);
				}

			}

		});

		txtApellido.addKeyListener(new KeyAdapter() {

			public void keyReleased(KeyEvent e) {

				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					//
					txtEmail.requestFocus();
					if (txtEmail.getText().equals("Email") || txtEmail.getText().equals("")) {
						txtEmail.setText("");
						txtEmail.setForeground(Color.black);
					}
					//
					
					if (txtUC.getText().equals("")) {
						txtUC.setText("C\u00E9dula o Usuario");
						txtUC.setForeground(Color.lightGray);
					}

					if (txtNombre.getText().equals("")) {
						txtNombre.setText("Nombre");
						txtNombre.setForeground(Color.lightGray);
					}

					if (txtApellido.getText().equals("Apellido")) {
						txtApellido.setText("");
						txtApellido.setForeground(Color.black);
					}

					if (txtTC.getText().equals("")) {
						txtTC.setText("Tel\u00E9fono o Celular");
						txtTC.setForeground(Color.lightGray);
					}

				}
			}

		});

		// Eventos de Email

		txtEmail.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				txtEmail.setFocusable(true);
			}

			public void mousePressed(MouseEvent e) {

				if (txtUC.getText().equals("")) {
					txtUC.setText("C\u00E9dula o Usuario");
					txtUC.setForeground(Color.lightGray);
				}

				if (txtNombre.getText().equals("")) {
					txtNombre.setText("Nombre");
					txtNombre.setForeground(Color.lightGray);
				}

				if (txtApellido.getText().equals("")) {
					txtApellido.setText("Apellido");
					txtApellido.setForeground(Color.lightGray);
				}

				if (txtEmail.getText().equals("Email")) {
					txtEmail.setText("");
					txtEmail.setForeground(Color.black);
				}

				if (txtTC.getText().equals("")) {
					txtTC.setText("Tel\u00E9fono o Celular");
					txtTC.setForeground(Color.lightGray);
				}

			}

		});

		txtEmail.addKeyListener(new KeyAdapter() {

			public void keyReleased(KeyEvent e) {

				if (e.getKeyCode() == KeyEvent.VK_ENTER) {
					txtTC.requestFocus();
					if (txtTC.getText().equals("Tel\u00E9fono o Celular")) {
						txtTC.setText("");
						txtTC.setForeground(Color.black);
					}

				}
			}

		});

		// Eventos de Tel�fono o Celular

		txtTC.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				txtTC.setFocusable(true);
			}

			public void mousePressed(MouseEvent e) {

				if (txtTC.getText().equals("Tel\u00E9fono o Celular")) {
					txtTC.setText("");
					txtTC.setForeground(Color.black);
				}

				if (txtNombre.getText().equals("")) {
					txtNombre.setText("Nombre");
					txtNombre.setForeground(Color.lightGray);
				}

				if (txtApellido.getText().equals("")) {
					txtApellido.setText("Apellido");
					txtApellido.setForeground(Color.lightGray);
				}

				if (txtEmail.getText().equals("")) {
					txtEmail.setText("Email");
					txtEmail.setForeground(Color.lightGray);
				}

				if (txtUC.getText().equals("")) {
					txtUC.setText("C\u00E9dula o Usuario");
					txtUC.setForeground(Color.lightGray);
				}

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

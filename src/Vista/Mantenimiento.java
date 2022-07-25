package Vista;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;

public class Mantenimiento extends JFrame {

	private JPanel contentPane;
	private JTable tableClientes;
	private JTable tableAlquileres;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Mantenimiento frame = new Mantenimiento();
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
	public Mantenimiento() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(Mantenimiento.class.getResource("/images/Favicon JAVA.png")));
		setTitle("REGISTROS");
		setResizable(false);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 750, 500);
		setLocationRelativeTo(null);
		setUndecorated(true);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panelBuscar = new JPanel();
		panelBuscar.setLayout(null);
		panelBuscar.setBackground(new Color(139, 0, 0));
		panelBuscar.setBounds(297, 404, 98, 28);
		contentPane.add(panelBuscar);
		
		JLabel lblBuscar = new JLabel("Buscar");
		lblBuscar.setToolTipText("Busca un usuario en la base de datos");
		lblBuscar.setHorizontalAlignment(SwingConstants.CENTER);
		lblBuscar.setForeground(Color.WHITE);
		lblBuscar.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblBuscar.setBounds(0, 0, 98, 28);
		panelBuscar.add(lblBuscar);

		JPanel panelLogo = new JPanel();
		panelLogo.setLayout(null);
		panelLogo.setBackground(new Color(139, 0, 0));
		panelLogo.setBounds(562, 40, 188, 470);
		contentPane.add(panelLogo);

		JLabel lbltxtLogo = new JLabel("AUTOMOTORA X");
		lbltxtLogo.setHorizontalAlignment(SwingConstants.CENTER);
		lbltxtLogo.setForeground(Color.BLACK);
		lbltxtLogo.setFont(new Font("Roboto Black", Font.PLAIN, 18));
		lbltxtLogo.setBounds(27, 140, 122, 22);
		panelLogo.add(lbltxtLogo);

		JLabel lblLogo = new JLabel("");
		lblLogo.setIcon(new ImageIcon(Mantenimiento.class.getResource("/images/logo 100x100.png")));
		lblLogo.setBounds(39, 21, 100, 100);
		panelLogo.add(lblLogo);

		JLabel lbltxtAdmin = new JLabel("Admin Tools");
		lbltxtAdmin.setForeground(Color.BLACK);
		lbltxtAdmin.setHorizontalAlignment(SwingConstants.CENTER);
		lbltxtAdmin.setFont(new Font("Roboto Black", Font.PLAIN, 14));
		lbltxtAdmin.setBounds(39, 173, 100, 40);
		panelLogo.add(lbltxtAdmin);

		JLabel lblMantenimiento = new JLabel("Mantenimiento");
		lblMantenimiento.setForeground(Color.BLACK);
		lblMantenimiento.setFont(new Font("Roboto Black", Font.PLAIN, 11));
		lblMantenimiento.setBounds(53, 210, 81, 40);
		panelLogo.add(lblMantenimiento);

		JLabel lblGuardar = new JLabel("Guardar");
		lblGuardar.setToolTipText("Guardar los datos");
		lblGuardar.setForeground(Color.WHITE);
		lblGuardar.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblGuardar.setHorizontalAlignment(SwingConstants.CENTER);
		lblGuardar.setBounds(0, 0, 98, 28);

		JPanel panelGuardar = new JPanel();
		panelGuardar.setBounds(432, 404, 98, 28);
		panelGuardar.setBackground(new Color(139, 0, 0));
		contentPane.add(panelGuardar);
		panelGuardar.setLayout(null);
		panelGuardar.add(lblGuardar);

		JLabel lblModificar = new JLabel("Modificar");
		lblModificar.setToolTipText("Modificar datos");
		lblModificar.setForeground(Color.WHITE);
		lblModificar.setHorizontalAlignment(SwingConstants.CENTER);
		lblModificar.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblModificar.setBounds(0, 0, 98, 28);

		JPanel panelModificar = new JPanel();
		panelModificar.setBounds(165, 445, 98, 28);
		panelModificar.setBackground(new Color(139, 0, 0));
		contentPane.add(panelModificar);
		panelModificar.setLayout(null);
		panelModificar.add(lblModificar);

		JLabel lblEliminar = new JLabel("Eliminar");
		lblEliminar.setToolTipText("Eliminar datos");
		lblEliminar.setForeground(Color.WHITE);
		lblEliminar.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblEliminar.setHorizontalAlignment(SwingConstants.CENTER);
		lblEliminar.setBounds(0, 0, 98, 28);

		JPanel panelEliminar = new JPanel();
		panelEliminar.setBounds(297, 445, 98, 28);
		panelEliminar.setBackground(new Color(139, 0, 0));
		contentPane.add(panelEliminar);
		panelEliminar.setLayout(null);
		panelEliminar.add(lblEliminar);

		JLabel lblActualizar = new JLabel("Actualizar");
		lblActualizar.setToolTipText("Actualizar la tabla");
		lblActualizar.setForeground(Color.WHITE);
		lblActualizar.setHorizontalAlignment(SwingConstants.CENTER);
		lblActualizar.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblActualizar.setBounds(0, 0, 98, 28);

		JPanel panelActualizar = new JPanel();
		panelActualizar.setBounds(432, 445, 98, 28);
		panelActualizar.setBackground(new Color(139, 0, 0));
		contentPane.add(panelActualizar);
		panelActualizar.setLayout(null);
		panelActualizar.add(lblActualizar);

		JLabel lblVolverMenu = new JLabel("Volver al men\u00FA");
		lblVolverMenu.setToolTipText("Volver al men\u00FA de Administrador");
		lblVolverMenu.setForeground(Color.WHITE);
		lblVolverMenu.setHorizontalAlignment(SwingConstants.CENTER);
		lblVolverMenu.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblVolverMenu.setBounds(0, 0, 98, 28);

		JPanel panelVolverMenu = new JPanel();
		panelVolverMenu.setLayout(null);
		panelVolverMenu.setBackground(new Color(139, 0, 0));
		panelVolverMenu.setBounds(32, 445, 98, 28);
		contentPane.add(panelVolverMenu);
		panelVolverMenu.add(lblVolverMenu);

		JLabel lblClientes = new JLabel("Clientes");
		lblClientes.setToolTipText("Abrir la tabla de clientes");
		lblClientes.setHorizontalAlignment(SwingConstants.CENTER);
		lblClientes.setForeground(Color.WHITE);
		lblClientes.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblClientes.setBounds(0, 0, 98, 28);

		JPanel panelClientes = new JPanel();
		panelClientes.setLayout(null);
		panelClientes.setBackground(new Color(139, 0, 0));
		panelClientes.setBounds(165, 85, 98, 28);
		contentPane.add(panelClientes);
		panelClientes.add(lblClientes);

		JPanel panelAlquileres = new JPanel();
		panelAlquileres.setLayout(null);
		panelAlquileres.setBackground(new Color(139, 0, 0));
		panelAlquileres.setBounds(297, 85, 98, 28);
		contentPane.add(panelAlquileres);

		JLabel lblAlquileres = new JLabel("Alquileres");
		lblAlquileres.setToolTipText("Abrir la tabla de alquileres");
		lblAlquileres.setHorizontalAlignment(SwingConstants.CENTER);
		lblAlquileres.setForeground(Color.WHITE);
		lblAlquileres.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblAlquileres.setBounds(0, 0, 98, 28);
		panelAlquileres.add(lblAlquileres);

		JPanel panelVolverRegistros = new JPanel();
		panelVolverRegistros.setVisible(false);
		panelVolverRegistros.setLayout(null);
		panelVolverRegistros.setBackground(new Color(139, 0, 0));
		panelVolverRegistros.setBounds(432, 85, 98, 28);
		contentPane.add(panelVolverRegistros);

		JLabel lblVolverRegistros = new JLabel("Volver");
		lblVolverRegistros.setToolTipText("Volver");
		lblVolverRegistros.setHorizontalAlignment(SwingConstants.CENTER);
		lblVolverRegistros.setForeground(Color.WHITE);
		lblVolverRegistros.setFont(new Font("Roboto Black", Font.PLAIN, 13));
		lblVolverRegistros.setBounds(0, 0, 98, 28);
		panelVolverRegistros.add(lblVolverRegistros);

		JPanel table = new JPanel();
		table.setBounds(111, 133, 406, 260);
		contentPane.add(table);
		table.setLayout(null);
		
		tableClientes = new JTable();
		tableClientes.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"CI", "Nombre", "Apellido", "Email"
			}
		));
		tableClientes.setBackground(new Color(240,240,240));
		tableClientes.setBounds(0, 25, 406, 235);
		tableClientes.setVisible(false);
		table.add(tableClientes);
		
		tableAlquileres = new JTable();
		tableAlquileres.setBackground(SystemColor.menu);
		tableAlquileres.setBounds(0, 25, 406, 235);
		tableAlquileres.setVisible(false);
		table.add(tableAlquileres);
		
		JLabel lblAlquileresM = new JLabel("Matricula         Modelo           Marca         Color         A\u00F1o          Costo      Estado");
		lblAlquileresM.setFont(new Font("Roboto Black", Font.PLAIN, 11));
		lblAlquileresM.setBounds(0, 0, 406, 20);
		lblAlquileresM.setVisible(false);
		table.add(lblAlquileresM);
		
		JLabel lblClientesM = new JLabel("CI                         Nombre                         Apellido                      Email");
		lblClientesM.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblClientesM.setBounds(0, 0, 406, 14);
		lblClientesM.setVisible(false);
		table.add(lblClientesM);

		JLabel lblAdminIcon = new JLabel("");
		lblAdminIcon.setIcon(new ImageIcon(Mantenimiento.class.getResource("/images/Admin icon 80x95px.png")));
		lblAdminIcon.setBounds(21, 61, 80, 95);
		contentPane.add(lblAdminIcon);

		JPanel panelMinimize = new JPanel();
		panelMinimize.setLayout(null);
		panelMinimize.setBackground(Color.WHITE);
		panelMinimize.setBounds(668, 0, 40, 40);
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
		panelExit.setBounds(710, 0, 40, 40);
		contentPane.add(panelExit);

		JLabel lblExit = new JLabel("X");
		lblExit.setHorizontalAlignment(SwingConstants.CENTER);
		lblExit.setFont(new Font("Roboto Black", Font.PLAIN, 12));
		lblExit.setBorder(null);
		lblExit.setBounds(0, 0, 40, 40);
		panelExit.add(lblExit);
		
		JLabel lblTitle = new JLabel("MANTENIMIENTO");
		lblTitle.setForeground(Color.BLACK);
		lblTitle.setHorizontalAlignment(SwingConstants.LEFT);
		lblTitle.setFont(new Font("Roboto Black", Font.PLAIN, 16));
		lblTitle.setBounds(48, 8, 172, 28);
		contentPane.add(lblTitle);

		// Eventos boton Volver

		lblVolverMenu.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelVolverMenu.setBackground(new Color(170, 0, 0));
				lblVolverMenu.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelVolverMenu.setBackground(new Color(139, 0, 0));
				lblVolverMenu.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				MenuAdmin ir = new MenuAdmin();
				dispose();
				ir.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelVolverMenu.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton Volver Registros

		lblVolverRegistros.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelVolverRegistros.setBackground(new Color(170, 0, 0));
				lblVolverRegistros.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelVolverRegistros.setBackground(new Color(139, 0, 0));
				lblVolverRegistros.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				panelVolverRegistros.setVisible(false);
				panelAlquileres.setVisible(true);
				panelClientes.setVisible(true);
				
				if(lblClientesM.isVisible()) {
					lblClientesM.setVisible(false);
					tableClientes.setVisible(false);
				}
				
				if(lblAlquileres.isVisible()) {
					lblAlquileresM.setVisible(false);
					tableAlquileres.setVisible(false);
				}
			}

			public void mousePressed(MouseEvent e) {
				panelVolverRegistros.setBackground(new Color(210, 0, 0));
			}

		});

		// Evento boton Alquileres

		lblAlquileres.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelAlquileres.setBackground(new Color(170, 0, 0));
				lblAlquileres.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelAlquileres.setBackground(new Color(139, 0, 0));
				lblAlquileres.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				panelClientes.setVisible(false);
				panelVolverRegistros.setVisible(true);
				lblAlquileresM.setVisible(true);
				tableAlquileres.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelAlquileres.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton tabla de Usuarios

		lblClientes.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelClientes.setBackground(new Color(170, 0, 0));
				lblClientes.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelClientes.setBackground(new Color(139, 0, 0));
				lblClientes.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {
				panelAlquileres.setVisible(false);
				panelVolverRegistros.setVisible(true);
				lblClientesM.setVisible(true);
				tableClientes.setVisible(true);
			}

			public void mousePressed(MouseEvent e) {
				panelClientes.setBackground(new Color(210, 0, 0));
			}

		});

		// Eventos boton Modificar datos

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
			}

		});

		// Eventos boton Guardar datos

		lblGuardar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseEntered(MouseEvent e) {
				panelGuardar.setBackground(new Color(170, 0, 0));
				lblGuardar.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelGuardar.setBackground(new Color(139, 0, 0));
				lblGuardar.setForeground(Color.white);
			}
			
			public void mouseClicked(MouseEvent e) {
				dispose();
				GuardarForm ir = new GuardarForm();
				ir.setVisible(true);
			}
		});

		// Eventos boton Eliminar datos

		lblEliminar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelEliminar.setBackground(new Color(170, 0, 0));
				lblEliminar.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelEliminar.setBackground(new Color(139, 0, 0));
				lblEliminar.setForeground(Color.white);
			}

		});

		// Eventos boton Actualizar tabla de datos

		lblActualizar.addMouseListener(new MouseAdapter() {

			public void mouseEntered(MouseEvent e) {
				panelActualizar.setBackground(new Color(170, 0, 0));
				lblActualizar.setForeground(Color.black);
			}

			public void mouseExited(MouseEvent e) {
				panelActualizar.setBackground(new Color(139, 0, 0));
				lblActualizar.setForeground(Color.white);
			}

			public void mouseClicked(MouseEvent e) {

			}

			public void mousePressed(MouseEvent e) {
				panelActualizar.setBackground(new Color(210, 0, 0));
			}

		});
		
		// Eventos boton Buscar en base de datos

				lblBuscar.addMouseListener(new MouseAdapter() {

					public void mouseEntered(MouseEvent e) {
						panelBuscar.setBackground(new Color(170, 0, 0));
						lblBuscar.setForeground(Color.black);
					}

					public void mouseExited(MouseEvent e) {
						panelBuscar.setBackground(new Color(139, 0, 0));
						lblBuscar.setForeground(Color.white);
					}

					public void mouseClicked(MouseEvent e) {
						
					}

					public void mousePressed(MouseEvent e) {
						panelBuscar.setBackground(new Color(210, 0, 0));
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

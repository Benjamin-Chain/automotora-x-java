package Vista;

import java.util.*;
import java.util.Timer;
import java.awt.*;
import javax.swing.*;
import javax.swing.border.*;

public class PantallaCarga extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PantallaCarga frame = new PantallaCarga();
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
	public PantallaCarga() {
		setIconImage(Toolkit.getDefaultToolkit().getImage(PantallaCarga.class.getResource("/images/Favicon JAVA.png")));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 600, 400);
		setLocationRelativeTo(null);
		setResizable(false);
		setUndecorated(true);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 600, 400);
		contentPane.add(panel);
		panel.setLayout(null);

		JLabel lblGif = new JLabel("");
		lblGif.setIcon(new ImageIcon(PantallaCarga.class.getResource("/images/Cargando.gif")));
		lblGif.setBounds(0, 0, 600, 400);
		panel.add(lblGif);
		
		//Temporizador

		int ancho = 600, altura = 400;
		Dimension dimensiones = Toolkit.getDefaultToolkit().getScreenSize();
		int anchoT = (int)dimensiones.getWidth(), alturaT = (int)dimensiones.getHeight();

		this.setSize(ancho, altura);
		this.setLocation((int) (anchoT - ancho) / 2, (int) (alturaT - altura) / 2);
		
		Timer temp = new Timer();
		
		temp.schedule(new TimerTask(){
			
			public void run() {
				Login view = new Login();
				view.setVisible(true);
				dispose();
			}
			
		},4000);

	}

}

package gui;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class SobreWindow extends JFrame {

	private JPanel contentPane;
	private JLabel lblTitulo;
	private JLabel lblDesenvolvedor;
	private JLabel lblUniversidade;
	private JLabel lblLogoUtfpr;
	private JButton btnOk;
	private AlunoWindow alunoWindow;

	public SobreWindow(AlunoWindow alunoWindow) {
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowClosed(WindowEvent e) {

				fecharJanela();
			}
		});

		this.initComponents();
		this.alunoWindow = alunoWindow;
	}

	private void fecharJanela() {

		this.dispose();
		this.alunoWindow.setVisible(true);
	}

	private void initComponents() {

		setTitle("Sobre");
		setResizable(false);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 460);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblTitulo = new JLabel("Exemplo App Completo");
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setFont(new Font("Verdana", Font.BOLD, 27));
		lblTitulo.setBounds(41, 28, 378, 75);
		contentPane.add(lblTitulo);

		lblDesenvolvedor = new JLabel("Prof. Vin\u00EDcius Camargo Andrade");
		lblDesenvolvedor.setHorizontalAlignment(SwingConstants.CENTER);
		lblDesenvolvedor.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblDesenvolvedor.setBounds(41, 105, 378, 35);
		contentPane.add(lblDesenvolvedor);

		lblUniversidade = new JLabel("Universidade Tecnol\u00F3gica Federal do Paran\u00E1");
		lblUniversidade.setFont(new Font("Dialog", Font.BOLD, 16));
		lblUniversidade.setHorizontalAlignment(SwingConstants.CENTER);
		lblUniversidade.setBounds(41, 140, 378, 35);
		contentPane.add(lblUniversidade);

		btnOk = new JButton("OK");
		btnOk.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				fecharJanela();
			}
		});
		btnOk.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnOk.setBounds(118, 352, 203, 41);
		contentPane.add(btnOk);

		lblLogoUtfpr = new JLabel("");
		lblLogoUtfpr.setIcon(new ImageIcon(SobreWindow.class.getResource("/gui/image/utfpr.png")));
		lblLogoUtfpr.setHorizontalAlignment(SwingConstants.CENTER);
		lblLogoUtfpr.setBounds(79, 208, 283, 83);
		contentPane.add(lblLogoUtfpr);

		setLocationRelativeTo(null);
	}
}

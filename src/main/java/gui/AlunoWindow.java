package gui;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.MaskFormatter;

import dto.AlunoDTO;
import dto.CursoDTO;
import service.AlunoService;
import service.CursoService;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.ActionEvent;

public class AlunoWindow extends JFrame {

	private JPanel contentPane;
	private JMenuBar menuBar;
	private JMenu menuArquivo;
	private JMenuItem itemSair;
	private JMenu menuAjuda;
	private JMenuItem itemSobre;
	private JLabel lblRegistroAcademico;
	private JTextField txtRegistroAcademico;
	private JLabel lblNome;
	private JTextField txtNome;
	private JPanel painelSexo;
	private JRadioButton rbMasculino;
	private JRadioButton rbFeminino;
	private JRadioButton rbNaoInformar;
	private JLabel lblCurso;
	private JComboBox cbCurso;
	private JLabel lblDataIngresso;
	private JFormattedTextField txtDataIngresso;
	private JLabel lblPeriodo;
	private JSpinner spPeriodo;
	private JLabel lblCoeficiente;
	private JTextField txtCoeficiente;
	private JSeparator separator;
	private JButton btnCadastrar;
	private JButton btnLimparCampos;
	private JButton btnAtualizar;
	private JButton btnExcluir;
	private JTable tblAlunos;
	private JScrollPane scrollPane;

	private MaskFormatter mascaraData;
	private ButtonGroup bgSexo;

	private CursoService cursoService;
	private AlunoService alunoService;

	public AlunoWindow() {

		this.criarMascaraData();
		this.iniciarComponentes();

		this.cursoService = new CursoService();
		this.alunoService = new AlunoService();

		this.buscarCursos();
		this.buscarAlunos();
		
		this.limparComponentes();
	}
	
	private void limparComponentes() {

		this.txtRegistroAcademico.setText("");
		this.txtNome.setText("");
		this.rbNaoInformar.setSelected(true);
		this.cbCurso.setSelectedIndex(0);
		this.txtDataIngresso.setText("");
		this.spPeriodo.setValue(1);
		this.txtCoeficiente.setText("");
	}

	private void cadastrarAluno() {

		try {
			
			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

			AlunoDTO alunoDTO = new AlunoDTO();

			alunoDTO.setRegistroAcademico(Integer.parseInt(txtRegistroAcademico.getText().trim()));
			alunoDTO.setNome(this.txtNome.getText().trim());
			alunoDTO.setSexo(this.verificarSexoSelecionado());
			alunoDTO.setCursoDTO((CursoDTO) this.cbCurso.getSelectedItem());
			alunoDTO.setDataIngresso(new java.sql.Date(sdf.parse(this.txtDataIngresso.getText()).getTime()));
			alunoDTO.setPeriodo(Integer.parseInt(this.spPeriodo.getValue().toString()));
			alunoDTO.setCoeficiente(Double.parseDouble(this.txtCoeficiente.getText().trim().replace(',', '.')));

			int resultado = alunoService.cadastrar(alunoDTO);

			if (resultado > 0) {		
			
				System.out.println("Cadastro Realizado com Sucesso.");		
			
			} else {		
			
				System.out.println("Erro ao cadastrar um novo aluno.");
			}
			
		} catch (ParseException e) {
			
			System.out.println("Erro: " + e.getMessage());		
		
		} finally {		
		
			this.buscarAlunos();
			this.limparComponentes();
		}
	}
	
	private String verificarSexoSelecionado() {

		if (rbMasculino.isSelected()) {
			
			return rbMasculino.getText().trim();
		
		} else if (rbFeminino.isSelected()) {
		
			return rbFeminino.getText().trim();
		
		} else {
		
			return rbNaoInformar.getText().trim();
		}
	}
	
	private void atualizarAluno() {

		try {

			SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
			
			AlunoDTO alunoDTO = new AlunoDTO();

			alunoDTO.setRegistroAcademico(Integer.parseInt(txtRegistroAcademico.getText().trim()));
			alunoDTO.setNome(this.txtNome.getText().trim());
			alunoDTO.setSexo(this.verificarSexoSelecionado());
			alunoDTO.setCursoDTO((CursoDTO) this.cbCurso.getSelectedItem());
			alunoDTO.setDataIngresso(new java.sql.Date(sdf.parse(this.txtDataIngresso.getText()).getTime()));
			alunoDTO.setPeriodo(Integer.parseInt(this.spPeriodo.getValue().toString()));
			alunoDTO.setCoeficiente(Double.parseDouble(this.txtCoeficiente.getText().trim().replace(',', '.')));

			int resultado = alunoService.atualizar(alunoDTO);

			if (resultado > 0) {
			
				System.out.println("Atualização de registro realizada com sucesso.");
			
			} else {
			
				System.out.println("Erro ao atualizar registro de aluno.");
			}
			
		} catch (ParseException e) {
			
			System.out.println("Erro: " + e.getMessage());		
		
		} finally {			
			
			this.buscarAlunos();
			this.limparComponentes();
		}
	}

	private void excluirAluno() {

		try {

			int resultado = this.alunoService.excluir(Integer.parseInt(this.txtRegistroAcademico.getText()));

			if (resultado > 0) {
			
				System.out.println("Exclusão de registro realizada com sucesso.");
			
			} else {
			
				System.out.println("Erro ao excluir um registro de aluno.");
			}
			
		} catch (Exception e) {
			
			System.out.println("Erro: " + e.getMessage());
		
		} finally {
		
			this.buscarAlunos();
			this.limparComponentes();
		}
	}

	private void buscarAlunos() {
		
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

		List<AlunoDTO> listaAlunos = this.alunoService.buscarTodos();

		DefaultTableModel modelo = (DefaultTableModel) tblAlunos.getModel();
		modelo.fireTableDataChanged();
		modelo.setRowCount(0);

		for (AlunoDTO alunoDTO : listaAlunos) {

			modelo.addRow(new Object[] {

					alunoDTO.getRegistroAcademico(), 
					alunoDTO.getNome(), 
					alunoDTO.getSexo(),
					alunoDTO.getCursoDTO().getNome(), 
					sdf.format(alunoDTO.getDataIngresso()), 
					alunoDTO.getPeriodo(),
					alunoDTO.getCoeficiente() });
		}
	}

	private void buscarCursos() {

		List<CursoDTO> listaCursos = this.cursoService.buscarTodos();

		for (CursoDTO cursoDTO : listaCursos) {

			this.cbCurso.addItem(cursoDTO);
		}
	}

	private void criarMascaraData() {

		try {

			this.mascaraData = new MaskFormatter("##/##/####");

		} catch (ParseException e) {

			System.out.println("Erro ao criar máscara de data.");
		}
	}
	
	private void finalizarAplicacao() {

		System.exit(0);
	}
	
	private void abrirJanelaSobre() {
		
		SobreWindow sobreWindow = new SobreWindow(this);
		sobreWindow.setVisible(true);
		
		this.setVisible(false);
	}

	private void iniciarComponentes() {

		setTitle("Aluno");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setBounds(100, 100, 815, 709);

		menuBar = new JMenuBar();
		setJMenuBar(menuBar);

		menuArquivo = new JMenu("Arquivo");
		menuArquivo.setFont(new Font("Dialog", Font.PLAIN, 14));
		menuBar.add(menuArquivo);

		itemSair = new JMenuItem("Sair");
		itemSair.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				finalizarAplicacao();
			}
		});
		itemSair.setFont(new Font("Dialog", Font.PLAIN, 14));

		menuArquivo.add(itemSair);

		menuAjuda = new JMenu("Ajuda");
		menuAjuda.setFont(new Font("Dialog", Font.PLAIN, 14));
		menuBar.add(menuAjuda);

		itemSobre = new JMenuItem("Sobre");
		itemSobre.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				abrirJanelaSobre();
			}
		});
		itemSobre.setFont(new Font("Dialog", Font.PLAIN, 14));

		menuAjuda.add(itemSobre);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		lblRegistroAcademico = new JLabel("Registro Acad\u00EAmico");
		lblRegistroAcademico.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblRegistroAcademico.setBounds(25, 21, 205, 23);
		contentPane.add(lblRegistroAcademico);

		txtRegistroAcademico = new JTextField();
		txtRegistroAcademico.setFont(new Font("Dialog", Font.PLAIN, 20));
		txtRegistroAcademico.setBounds(230, 16, 174, 32);
		contentPane.add(txtRegistroAcademico);
		txtRegistroAcademico.setColumns(10);

		lblNome = new JLabel("Nome");
		lblNome.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNome.setBounds(25, 81, 74, 23);
		contentPane.add(lblNome);

		txtNome = new JTextField();
		txtNome.setFont(new Font("Dialog", Font.PLAIN, 20));
		txtNome.setBounds(106, 76, 686, 32);
		contentPane.add(txtNome);
		txtNome.setColumns(10);

		painelSexo = new JPanel();
		painelSexo.setBorder(new TitledBorder(new LineBorder(new Color(184, 207, 229)), "Sexo", TitledBorder.LEADING,
				TitledBorder.TOP, null, new Color(51, 51, 51)));
		painelSexo.setBounds(25, 129, 205, 156);
		contentPane.add(painelSexo);
		painelSexo.setLayout(null);

		rbMasculino = new JRadioButton("  Masculino");
		rbMasculino.setFont(new Font("Dialog", Font.PLAIN, 20));
		rbMasculino.setBounds(18, 29, 172, 31);
		rbMasculino.setSelected(true);
		painelSexo.add(rbMasculino);

		rbFeminino = new JRadioButton("  Feminino");
		rbFeminino.setFont(new Font("Dialog", Font.PLAIN, 20));
		rbFeminino.setBounds(18, 63, 172, 31);
		painelSexo.add(rbFeminino);

		rbNaoInformar = new JRadioButton("  Não Informar");
		rbNaoInformar.setFont(new Font("Dialog", Font.PLAIN, 20));
		rbNaoInformar.setBounds(18, 97, 172, 31);
		painelSexo.add(rbNaoInformar);

		// criar o grupo de botões
		this.bgSexo = new ButtonGroup();
		this.bgSexo.add(rbMasculino);
		this.bgSexo.add(rbFeminino);
		this.bgSexo.add(rbNaoInformar);

		lblCurso = new JLabel("Curso");
		lblCurso.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblCurso.setBounds(271, 129, 86, 23);
		contentPane.add(lblCurso);

		cbCurso = new JComboBox();
		cbCurso.setFont(new Font("Dialog", Font.PLAIN, 20));
		cbCurso.setBounds(376, 129, 416, 32);
		contentPane.add(cbCurso);

		lblDataIngresso = new JLabel("Data de Ingresso");
		lblDataIngresso.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblDataIngresso.setBounds(271, 186, 174, 23);
		contentPane.add(lblDataIngresso);

		txtDataIngresso = new JFormattedTextField(this.mascaraData); // adiciona a máscara ao componente
		txtDataIngresso.setFont(new Font("Dialog", Font.PLAIN, 20));
		txtDataIngresso.setBounds(463, 181, 122, 32);
		contentPane.add(txtDataIngresso);

		lblPeriodo = new JLabel("Per\u00EDodo");
		lblPeriodo.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblPeriodo.setBounds(623, 186, 86, 23);
		contentPane.add(lblPeriodo);

		spPeriodo = new JSpinner();
		spPeriodo.setFont(new Font("Dialog", Font.BOLD, 20));
		spPeriodo.setModel(new SpinnerNumberModel(1, 1, 10, 1)); // valor de início, valor mínimo, valor máximo,
																	// incremento
		spPeriodo.setBounds(727, 181, 65, 32);
		contentPane.add(spPeriodo);

		lblCoeficiente = new JLabel("Coeficiente");
		lblCoeficiente.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblCoeficiente.setBounds(271, 240, 132, 23);
		contentPane.add(lblCoeficiente);

		txtCoeficiente = new JTextField();
		txtCoeficiente.setFont(new Font("Dialog", Font.PLAIN, 20));
		txtCoeficiente.addKeyListener(new KeyAdapter() {
			@Override
			public void keyTyped(KeyEvent e) {

				char c = e.getKeyChar();

				if (!Character.isDigit(c) && c != ',' && c != '.' && c != '\b') {

					e.consume();
				}
			}
		});
		txtCoeficiente.setBounds(463, 235, 122, 32);
		contentPane.add(txtCoeficiente);
		txtCoeficiente.setColumns(10);

		separator = new JSeparator();
		separator.setBounds(25, 296, 767, 12);
		contentPane.add(separator);

		btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

				cadastrarAluno();
			}
		});
		btnCadastrar.setFont(new Font("Dialog", Font.PLAIN, 18));
		btnCadastrar.setBounds(25, 320, 154, 38);
		contentPane.add(btnCadastrar);

		btnLimparCampos = new JButton("Limpar Campos");
		btnLimparCampos.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				limparComponentes();
			}
		});
		btnLimparCampos.setFont(new Font("Dialog", Font.PLAIN, 18));
		btnLimparCampos.setBounds(271, 320, 189, 38);
		contentPane.add(btnLimparCampos);

		btnAtualizar = new JButton("Atualizar");
		btnAtualizar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				atualizarAluno();
			}
		});
		btnAtualizar.setFont(new Font("Dialog", Font.PLAIN, 18));
		btnAtualizar.setBounds(472, 320, 154, 37);
		contentPane.add(btnAtualizar);

		btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				excluirAluno();
			}
		});
		btnExcluir.setFont(new Font("Dialog", Font.PLAIN, 18));
		btnExcluir.setBounds(638, 320, 154, 38);
		contentPane.add(btnExcluir);

		scrollPane = new JScrollPane();
		scrollPane.setBounds(25, 370, 778, 263);
		contentPane.add(scrollPane);

		tblAlunos = new JTable();
		tblAlunos.setModel(new DefaultTableModel(new Object[][] {},
				new String[] { "RA", "Nome", "Sexo", "Curso", "Data de Ingresso", "Período", "Coeficiente" }));
		scrollPane.setViewportView(tblAlunos);

		setLocationRelativeTo(null);
	}

	public static void main(String[] args) {
		
		EventQueue.invokeLater(new Runnable() {
		
			public void run() {
			
				try {
				
					AlunoWindow frame = new AlunoWindow();
					frame.setVisible(true);
				
				} catch (Exception e) {
				
					System.out.println("Erro ao Inicializar o Sistema.");
				}
			}
		});
	}
}

package luka;

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;

public class LukaGUI extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private Luka luka;

	// leva strana - forma
	private JComboBox<String> cbTip;
	private JTextField txtNaziv;
	private JTextField txtDuzina;
	private JTextField txtDani;
	private JTextField txtDodatno;
	private JLabel lblDodatno;
	private JButton btnPristani;
	private JButton btnIsplovi;
	private JLabel lblPoruka;

	public LukaGUI() {
		luka = new Luka("Luka Bar", 10);

		setTitle("Luka - upravljanje brodovima");
		setSize(820, 460);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);

		napraviFormu();

		setVisible(true);
	}

	private void napraviFormu() {
		JLabel lblNovi = new JLabel("Novi brod");
		lblNovi.setFont(new Font("Arial", Font.BOLD, 14));
		lblNovi.setBounds(20, 15, 180, 20);
		add(lblNovi);

		JLabel lblTip = new JLabel("Tip broda");
		lblTip.setBounds(20, 45, 180, 20);
		add(lblTip);

		String[] tipovi = { "Tanker", "Kontejnerski", "Kruzer", "Trajekt" };
		cbTip = new JComboBox<>(tipovi);
		cbTip.setBounds(20, 65, 190, 25);
		cbTip.addActionListener(this);
		add(cbTip);

		JLabel lblNaziv = new JLabel("Naziv");
		lblNaziv.setBounds(20, 95, 180, 20);
		add(lblNaziv);

		txtNaziv = new JTextField();
		txtNaziv.setBounds(20, 115, 190, 25);
		add(txtNaziv);

		JLabel lblDuzina = new JLabel("Duzina (m)");
		lblDuzina.setBounds(20, 145, 180, 20);
		add(lblDuzina);

		txtDuzina = new JTextField();
		txtDuzina.setBounds(20, 165, 190, 25);
		add(txtDuzina);

		JLabel lblDani = new JLabel("Broj dana");
		lblDani.setBounds(20, 195, 180, 20);
		add(lblDani);

		txtDani = new JTextField();
		txtDani.setBounds(20, 215, 190, 25);
		add(txtDani);

		lblDodatno = new JLabel("Nosivost (t)");
		lblDodatno.setBounds(20, 245, 180, 20);
		add(lblDodatno);

		txtDodatno = new JTextField();
		txtDodatno.setBounds(20, 265, 190, 25);
		add(txtDodatno);

		btnPristani = new JButton("Pristani");
		btnPristani.setBounds(20, 305, 90, 30);
		btnPristani.addActionListener(this);
		add(btnPristani);

		btnIsplovi = new JButton("Isplovi");
		btnIsplovi.setBounds(120, 305, 90, 30);
		btnIsplovi.addActionListener(this);
		add(btnIsplovi);

		lblPoruka = new JLabel("");
		lblPoruka.setBounds(20, 345, 200, 60);
		add(lblPoruka);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// dugmici ce raditi kasnije
	}
}
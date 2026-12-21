package luka;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;

public class LukaGUI extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private Luka luka;

	public LukaGUI() {
		luka = new Luka("Luka Bar", 10);

		setTitle("Luka - upravljanje brodovima");
		setSize(820, 460);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		setLayout(null);

		setVisible(true);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// dugmici ce raditi kasnije
	}
}
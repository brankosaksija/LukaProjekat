package luka;

import javax.swing.UIManager;

public class Main {

	public static void main(String[] args) {
		try {
			for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
				if (info.getName().equals("Nimbus")) {
					UIManager.setLookAndFeel(info.getClassName());
				}
			}
		} catch (Exception e) {
			System.out.println("Nimbus nije dostupan, koristi se osnovni izgled.");
		}

		new LukaGUI();
	}
}
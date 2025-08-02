public class Application{
	public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
        	MainFrame m = new MainFrame();
            m.setVisible(true);
        });
	}
}

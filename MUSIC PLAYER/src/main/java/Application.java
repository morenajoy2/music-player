public class Application{

	
	public Application(String username) {
        javax.swing.SwingUtilities.invokeLater(() -> {
        	
        	
        	MainFrame m = new MainFrame(username);
        	m.setVisible(true);
            
        });
        
        
        
	}
}

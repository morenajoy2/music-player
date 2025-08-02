import javax.swing.*;
import java.awt.Color;

public class MainFrame extends JFrame {

    Controller con;
    Model mod;
    View view;
    String name;

    public MainFrame(String n) {
    	
    	this.name = n;
        this.con = new Controller(this);
        this.mod = new Model(this);
        this.view = new View(this);
        
        
        setTitle("RhythmBox");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Set the background color of the content pane to black
        getContentPane().setBackground(Color.BLACK);

        // Set the default foreground (text) color for labels to white using UIManager
        UIManager.put("Label.foreground", Color.WHITE);
        
        UIManager.put("Panel.background", Color.BLACK);
        UIManager.put("Button.background", Color.GRAY);
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("TextField.background", Color.BLACK);

        setSize(1200, 700);
        setLocationRelativeTo(null);
        
        SwingUtilities.updateComponentTreeUI(this);
    }
    
    

    public Controller get_controller() {
        return this.con;
    }

    public Model get_model() {
        return this.mod;
    }

    public View get_view() {
        return this.view;
    }
    
    public String get_name() {
        return this.name;
    }
}

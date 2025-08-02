import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

public class LeftSidebar extends JPanel {

    MainFrame m;
    
    public List<String> songTitles;
    public List<SongPanel> song_panels;

    
    private JScrollPane scrollPane;

    public LeftSidebar(MainFrame m) {
        this.m = m;
        
       
        this.song_panels = new ArrayList<SongPanel>();
        List<String> songTitles = m.mod.get_song_titles();

        JPanel left_top_panel = new JPanel();
        JPanel left_center_panel = new JPanel();
        JPanel left_bottom_panel = new JPanel();
        
        this.setBackground(Color.BLACK);
        left_top_panel.setBackground(Color.BLACK);
        left_center_panel.setBackground(Color.BLACK);
        left_bottom_panel.setBackground(Color.BLACK);
        
        left_bottom_panel.setLayout(new BoxLayout(left_bottom_panel, BoxLayout.Y_AXIS)); // Set the layout to vertical

        this.setLayout(new BorderLayout()); // Set the layout for the LeftSidebar

        // Create a vertical Box container for the "Hello" label
        Box verticalBox = Box.createVerticalBox();
        verticalBox.setBackground(Color.BLACK);
        
        JLabel helloLabel = new JLabel("Hello, " + m.get_name());
        helloLabel.setFont(new Font("Impact", Font.PLAIN, 30));
        
        helloLabel.setForeground(Color.WHITE); // Optional: Set the label text color to white
        verticalBox.add(helloLabel);
        verticalBox.add(Box.createVerticalGlue()); // Add glue to center the "Hello" label vertically

        left_top_panel.add(verticalBox); // Add the vertical Box container to the left_top_panel
                
        
        left_top_panel.setPreferredSize(new Dimension(450, 100));
        
        this.add(left_top_panel, BorderLayout.NORTH);
        this.add(left_center_panel, BorderLayout.CENTER);

        // Create a JScrollPane and add the left_bottom_panel to it
        this.scrollPane = new JScrollPane(left_bottom_panel);
        this.scrollPane.getVerticalScrollBar().setBackground(Color.DARK_GRAY);
        this.add(getScrollPane(), BorderLayout.SOUTH); // Add the JScrollPane to the LeftSidebar

        int i = 0;
        
        for (String title : songTitles) {
        	
        	
        	
            SongPanel sp = new SongPanel(title, "", m);
            sp.setBackground(Color.DARK_GRAY);
            sp.setIdx(i);
            left_bottom_panel.add(sp);
            this.getSong_panels().add(sp);
            
            i ++;
            
        }
        
        left_top_panel.add(Box.createVerticalGlue());
        
        this.add(getScrollPane());

        this.setBorder(BorderFactory.createLineBorder(Color.RED));
    }

	public List<String> getSongTitles() {
		return songTitles;
	}

	public List<SongPanel> getSong_panels() {
		return song_panels;
	}

	public JScrollPane getScrollPane() {
		return scrollPane;
	}
}

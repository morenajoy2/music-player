import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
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

    public LeftSidebar(MainFrame m) {
        this.m = m;
        
       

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

        
        
        JButton button1 = new JButton("HOME");
        
        left_top_panel.add(button1);
        left_top_panel.add(new JLabel("Hello"));
        
        
        left_top_panel.setPreferredSize(new Dimension(450, 200));
        
        this.add(left_top_panel, BorderLayout.NORTH);
        this.add(left_center_panel, BorderLayout.CENTER);

        // Create a JScrollPane and add the left_bottom_panel to it
        JScrollPane scrollPane = new JScrollPane(left_bottom_panel);
        this.add(scrollPane, BorderLayout.SOUTH); // Add the JScrollPane to the LeftSidebar

        for (String title : songTitles) {
            SongPanel sp = new SongPanel(title, "", m);
            sp.setBackground(Color.BLACK);
            left_bottom_panel.add(sp);
        }
        
        left_top_panel.add(Box.createVerticalGlue());
        
        this.add(scrollPane);

        this.setBorder(BorderFactory.createLineBorder(Color.RED));
    }
}

import javax.swing.*;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RightSidebar extends JPanel {

	public JLabel current_song_title_label;
	public int modulo, counter;
    public RightSidebar(Controller c) {

        this.setPreferredSize(new Dimension(260, 700));
        this.setBorder(BorderFactory.createLineBorder(Color.GREEN));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // Use BoxLayout with Y_AXIS for the main panel

        JPanel right_top_panel = new JPanel();
        JPanel right_center_panel = new JPanel();
        JPanel right_bottom_panel = new JPanel();

        
        
        ImageIcon prevIcon = new ImageIcon("ICONS/previous_song.png");
        Image previmage = prevIcon.getImage(); // transform it 
        Image newprev = previmage.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        prevIcon = new ImageIcon(newprev);
        JButton prev_song_button = new JButton(prevIcon);
        prev_song_button.addMouseListener(c);
        prev_song_button.putClientProperty("type", "prev");
        
        
        
        
        JButton pauseplayButton = new JButton();
		ImageIcon playIcon = new ImageIcon("ICONS/play.png");
        Image playimage = playIcon.getImage(); // transform it 
        Image newplay = playimage.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        playIcon = new ImageIcon(newplay);
    	pauseplayButton.setIcon(playIcon);
        
    	
    	pauseplayButton.addMouseListener(c);
        pauseplayButton.addMouseListener(new MouseAdapter() { 
            public void mousePressed(MouseEvent me) { 
            	modulo=counter%2;
            	if (modulo==0) {
            		ImageIcon playIcon = new ImageIcon("ICONS/play.png");
                    Image playimage = playIcon.getImage(); // transform it 
                    Image newplay = playimage.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
                    playIcon = new ImageIcon(newplay);
                    pauseplayButton.setIcon(playIcon);
                    
                    
                }
                else if (modulo==1)
                {
                	ImageIcon playIcon = new ImageIcon("ICONS/pause.png");
                    Image playimage = playIcon.getImage(); // transform it 
                    Image newplay = playimage.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
                    playIcon = new ImageIcon(newplay);
                    pauseplayButton.setIcon(playIcon);
                }
            	
            	counter ++;
            	System.out.print(modulo);
               } 
              }); 

           

        pauseplayButton.putClientProperty("type", "play");
        
        // ... ActionListener code

        
        ImageIcon imageIcon = new ImageIcon("ICONS/next_song.png");
        Image image = imageIcon.getImage(); // transform it 
        Image newimg = image.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        imageIcon = new ImageIcon(newimg);
        
        JButton next_song_button = new JButton(imageIcon);
        next_song_button.addMouseListener(c);
        next_song_button.putClientProperty("type", "next");

        current_song_title_label = new JLabel("asdasd");
        JLabel current_song_album_title = new JLabel("asdasd");

        ImagePanel current_song_image = new ImagePanel("asd", new Dimension(200, 200));
        
        right_top_panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        right_top_panel.add(current_song_image);

        // Use BoxLayout with Y_AXIS for right_center_panel to stack the labels vertically
        right_center_panel.setLayout(new BoxLayout(right_center_panel, BoxLayout.Y_AXIS));
        right_center_panel.add(current_song_title_label);
        right_center_panel.add(current_song_album_title);

        // Use BoxLayout with X_AXIS for right_bottom_panel to align buttons horizontally
        right_bottom_panel.setLayout(new BoxLayout(right_bottom_panel, BoxLayout.X_AXIS));
        right_bottom_panel.add(prev_song_button);
        right_bottom_panel.add(Box.createHorizontalGlue()); // Add horizontal glue to center the buttons
        right_bottom_panel.add(pauseplayButton);
        right_bottom_panel.add(Box.createHorizontalGlue()); // Add horizontal glue to center the buttons
        right_bottom_panel.add(next_song_button);

        // Set maximum and minimum sizes for the components
        current_song_image.setMaximumSize(new Dimension(200, 200));
        current_song_image.setMinimumSize(new Dimension(200, 200));
        right_top_panel.setMaximumSize(new Dimension(260, 200));
        right_top_panel.setMinimumSize(new Dimension(260, 200));
        right_center_panel.setMaximumSize(new Dimension(260, 100));
        right_center_panel.setMinimumSize(new Dimension(260, 100));

        this.add(right_top_panel);
        this.add(right_center_panel);
        this.add(right_bottom_panel);
    }
}

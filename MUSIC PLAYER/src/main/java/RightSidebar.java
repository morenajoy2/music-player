import javax.swing.*;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class RightSidebar extends JPanel {

	public JLabel current_song_title_label;
	public int modulo, counter;
	public ImagePanel current_song_image;
	
	private JButton pause_play_button;
	
	
    public RightSidebar(Controller c) {

        this.setPreferredSize(new Dimension(260, 700));
        this.setBorder(BorderFactory.createLineBorder(Color.GREEN));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // Use BoxLayout with Y_AXIS for the main panel

        JPanel right_top_panel = new JPanel();
        JPanel right_center_panel = new JPanel();
        JPanel right_bottom_panel = new JPanel();

        
        
        ImageIcon prevIcon = new ImageIcon("ICONS/previous_song.png");
        Image previmage = prevIcon.getImage(); // transform it 
        Image newprev = previmage.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); 
        prevIcon = new ImageIcon(newprev);
        JButton prev_song_button = new JButton(prevIcon);
        prev_song_button.addMouseListener(c);
        prev_song_button.putClientProperty("type", "prev");
        
        
        
        pause_play_button = new JButton();
		ImageIcon playIcon = new ImageIcon("ICONS/play.png");
        Image playimage = playIcon.getImage(); // transform it 
        Image newplay = playimage.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); 
        playIcon = new ImageIcon(newplay); 
        getPause_play_button().setIcon(playIcon);
        
    	
        getPause_play_button().addMouseListener(c);
        getPause_play_button().addMouseListener(new MouseAdapter() { 
            public void mousePressed(MouseEvent me) { 
            	modulo=counter%2;
            	if (modulo==1) {
            		ImageIcon playIcon = new ImageIcon("ICONS/play.png");
                    Image playimage = playIcon.getImage(); // transform it 
                    Image newplay = playimage.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
                    playIcon = new ImageIcon(newplay);
                    getPause_play_button().setIcon(playIcon);
                    
                    
                }
                else if (modulo==0)
                {
                	ImageIcon playIcon = new ImageIcon("ICONS/pause.png");
                    Image playimage = playIcon.getImage(); // transform it 
                    Image newplay = playimage.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
                    playIcon = new ImageIcon(newplay);
                    getPause_play_button().setIcon(playIcon);
                }
            	
            	counter ++;
            	System.out.print(modulo);
               } 
              }); 

           

        getPause_play_button().putClientProperty("type", "play");
        
        ImageIcon imageIcon = new ImageIcon("ICONS/next_song.png");
        Image image = imageIcon.getImage(); // transform it 
        Image newimg = image.getScaledInstance(20, 20,  java.awt.Image.SCALE_SMOOTH); // scale it the smooth way
        imageIcon = new ImageIcon(newimg);
        
        JButton next_song_button = new JButton(imageIcon);
        next_song_button.addMouseListener(c);
        next_song_button.putClientProperty("type", "next");

        current_song_title_label = new JLabel("");

        this.current_song_image = new ImagePanel("asd", new Dimension(200, 200));
        
        right_top_panel.setLayout(new FlowLayout(FlowLayout.CENTER));
        right_top_panel.add(getCurrent_song_image());

        // Use BoxLayout with Y_AXIS for right_center_panel to stack the labels vertically
        right_center_panel.setLayout(new BoxLayout(right_center_panel, BoxLayout.Y_AXIS));
        right_center_panel.add(current_song_title_label);
        current_song_title_label.setFont(new Font("Impact", Font.PLAIN, 15));

        // Use BoxLayout with X_AXIS for right_bottom_panel to align buttons horizontally
        right_bottom_panel.setLayout(new BoxLayout(right_bottom_panel, BoxLayout.X_AXIS));
        right_bottom_panel.add(prev_song_button);
        right_bottom_panel.add(Box.createHorizontalGlue()); // Add horizontal glue to center the buttons
        right_bottom_panel.add(getPause_play_button());
        right_bottom_panel.add(Box.createHorizontalGlue()); // Add horizontal glue to center the buttons
        right_bottom_panel.add(next_song_button);
        
        


        // Set maximum and minimum sizes for the components
        getCurrent_song_image().setMaximumSize(new Dimension(200, 200));
        getCurrent_song_image().setMinimumSize(new Dimension(200, 200));
        right_top_panel.setMaximumSize(new Dimension(260, 200));
        right_top_panel.setMinimumSize(new Dimension(260, 200));
        right_center_panel.setMaximumSize(new Dimension(260, 100));
        right_center_panel.setMinimumSize(new Dimension(260, 100));
        
        this.add(Box.createVerticalGlue());
        this.add(right_top_panel);
        this.add(right_center_panel);
        this.add(right_bottom_panel);
        this.add(Box.createVerticalGlue());
    }


	public ImagePanel getCurrent_song_image() {
		return current_song_image;
	}


	public JButton getPause_play_button() {
		return pause_play_button;
	}
}

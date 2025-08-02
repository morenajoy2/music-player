import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.*;
import java.io.File;
import java.util.Timer;
import java.util.ArrayList;
import java.io.FileInputStream;
import java.io.BufferedInputStream;
import javazoom.jl.player.Player;
import javazoom.jl.player.advanced.AdvancedPlayer;
import javazoom.jl.player.advanced.PlaybackEvent;
import javazoom.jl.player.advanced.PlaybackListener;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.*;
import javax.print.attribute.standard.Media;


public class Controller implements MouseListener, SongPanelMouseEventListener{
	
	public MainFrame m;
	private Timer timer;
		
	private String song_title;

	private SongPanel current_song_panel;
	
	private View v;
	private Model mod;
	private Controller con;
	

	public Controller(MainFrame m){
		// TODO Auto-generated constructor stub
		
		this.m = m;
		this.mod = m.mod;
		this.con = m.get_controller();
				
	}
	
	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
		Object source = e.getSource();
		if (source instanceof JButton) {
            JButton button = (JButton) source;
            
            
            String buttonType = (String) button.getClientProperty("type");
            if ("play".equals(buttonType)) {
            	
            	m.mod.decide_playback();

            	
            } else if ("prev".equals(buttonType)) {
            	
            	m.mod.play_prev_song();
            	
            }
            else if ("next".equals(buttonType)) {
            	
            	m.mod.play_next_song();    	
            	
            }
            
            System.out.println("Button Clicked: " + buttonType);
            
        }
		
		if (source instanceof SongPanel) {
            // Perform the action when the SongPanel is clicked
			
			if (m.view.getCurrent_song_panel() != null) {
				
				m.view.getCurrent_song_panel().setIs_selected(false);
			}
			SongPanel songPanel = (SongPanel) source;
			
			
            SongPanelMouseEvent customEvent = new SongPanelMouseEvent(
                    songPanel, 
                    e.getX(), 
                    e.getY(), 
                    e.getClickCount());
            
            this.songPanelMouseClicked(customEvent);

		}
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	public SongPanel getCurrent_song_panel() {
		return current_song_panel;
	}

	public void setCurrent_song_panel(SongPanel current_song_panel) {
		this.current_song_panel = current_song_panel;
	}

	@Override
	public void songPanelMouseClicked(SongPanelMouseEvent event) {
		// TODO Auto-generated method stub
		
		SongPanel songPanel = (SongPanel) event.getSource();
		
		String st = songPanel.songtitle;

		m.mod.stop_song();		
		m.mod.setSong_title(songPanel.songtitle);
		m.mod.setPauseLength(0);
		m.mod.setSongNumber(songPanel.getIdx());
		
		
		m.view.display_song_choice(st);
		m.view.display_lyrics(st);
		m.view.setCurrent_song_panel(songPanel);
		
		songPanel.setIs_selected(true);
		
        System.out.println("SongPanel clicked: " + st);		
	}

}

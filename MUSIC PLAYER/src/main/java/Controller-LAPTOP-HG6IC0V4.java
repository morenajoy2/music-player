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


public class Controller implements MouseListener{
	
	public MainFrame m;
	private Timer timer;
	
	private File directory;
	private File[] files;
	private ArrayList<String> songs;
	private int songNumber = 0;
	
	
	private String song_title;
	
	
	private AdvancedPlayer ap;

	
	private SongPanel current_song_panel;
	
	private View v;
	private Model mod;
	
	private boolean is_playing = false;
	
	private boolean running;
	private long songPosition;
	
	private Player player;
	private FileInputStream file;
	private int pausedOnFrame = 0;
	
	private long pauseLength;
	private long totalLength;

	public Controller(MainFrame m){
		// TODO Auto-generated constructor stub
		
		this.m = m;
		this.mod = m.get_model();
		
		songs = new ArrayList<String>();
		directory = new File("SONGS");
		files = directory.listFiles();
		if (files != null) {
		    for (File file : files) {
		        // Get the filename without extension
		        String fileName = file.getName();
		        int pos = fileName.lastIndexOf(".");
		        if (pos > 0) {
		            fileName = fileName.substring(0, pos);
		        }
		        songs.add(fileName);
		        System.out.println(fileName);
		    }
		}

		this.song_title = songs.get(0);
		
	}
	
	public void play_song(String st) {
		
		
		if (is_playing == true) {
			return;
		}
		
		
	    try {
	        String file_path = "SONGS/" + st + ".mp3";
	        	        
	        
	        this.file = new FileInputStream(file_path);
	        this.ap = new AdvancedPlayer(file);
	        this.totalLength = file.available();

	        // Set the PlaybackListener to capture the frame where the song paused
	        this.ap.setPlayBackListener(new PlaybackListener() {
	            @Override
	            public void playbackFinished(PlaybackEvent event) {
	                pausedOnFrame = event.getFrame();
	            }
	        });


	        //file.skip(totalLength - pauseLength);
	        // Create a new thread for song playback
	        Thread playbackThread = new Thread(() -> {
	            try {
	                this.ap.play();
	            } catch (Exception ex) {
	                System.out.println("Error while playing the song.");
	                ex.printStackTrace();
	            }
	        });

	        // Start the playback thread
	        playbackThread.start();
	    } catch (Exception ex) {
	        System.out.println("Error, file cannot be played.");
	        ex.printStackTrace();
	    }
	}
	
	public void pause_song() {
		
		is_playing = false;
		
        try {
            if (this.ap != null) {
            	this.ap.stop();
            	
            	this.pauseLength = file.available();
            	
            	file.close();
            	
            	
            }
        } catch (Exception ex) {
            System.out.println("Error while pausing the song.");
            ex.printStackTrace();
        }
	}
	
	public void stop_song() {
	    try {
	        if (this.ap != null) {
	            this.ap.stop();
	            this.ap.close();
	            file.close();
	            this.pauseLength = 0;
	        }
	    } catch (Exception ex) {
	        System.out.println("Error while stopping the song.");
	        ex.printStackTrace();
	    }
	    
	    is_playing = false;
	}

	
	public void play_next_song() {
		
		m.view.remote_select_songpanel(songNumber, false);
		
		try {
		songNumber ++;
		song_title = songs.get(songNumber);
		m.view.remote_select_songpanel(songNumber, true);
		}
		
		catch(Exception ex) {
			songNumber = 0;
			song_title = songs.get(songNumber);
		}
		
		try {
				stop_song();
            	play_song(song_title);
				m.view.display_song_choice(song_title);
				m.view.display_lyrics(song_title);
				m.view.display_song_choice(song_title);
            
        } catch (Exception ex) {
            System.out.println("Error while pausing the song.");
            ex.printStackTrace();
        };
        
        
		is_playing = false;

	}
	
	public void play_prev_song() {
		
		
		try {
		songNumber --;
		song_title = songs.get(songNumber);
		}
		
		catch(Exception ex) {
			songNumber = songs.size();
			song_title = songs.get(songNumber);
		}
		
		try {
            
				stop_song();
				play_song(song_title);
				m.view.display_song_choice(song_title);
				m.view.display_lyrics(song_title);
				m.view.display_song_choice(song_title);
            
        } catch (Exception ex) {
            System.out.println("Error while pausing the song.");
            ex.printStackTrace();
        }
		
		is_playing = false;
	}


	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		
		Object source = e.getSource();
		if (source instanceof JButton) {
            JButton button = (JButton) source;
            
            
            String buttonType = (String) button.getClientProperty("type");
            if ("play".equals(buttonType)) {
            	
            	
                if (!is_playing) {
                    // Switch to play mode if not already playing
                	
                	System.out.print(this.song_title);
                	
                    play_song(this.song_title);
                    
                	is_playing = true;
                    
                } else {
                    // Switch to pause mode if already playing
                	is_playing = false;
                    pause_song();
                    
                    
                }
            	
            } else if ("prev".equals(buttonType)) {
            	
            	play_prev_song();
            	
            }
            else if ("next".equals(buttonType)) {
            	play_next_song();
            	
            }
            
            System.out.println("Button Clicked: " + buttonType);
            
        }
		
		
		if (source instanceof SongPanel) {
            // Perform the action when the SongPanel is clicked
			
			if (this.getCurrent_song_panel() != null) {
				
				this.getCurrent_song_panel().setIs_selected(false);
			}
			SongPanel songPanel = (SongPanel) source;
			
			String st = songPanel.songtitle;
			
			this.song_title = songPanel.songtitle;
			
			m.view.display_song_choice(st);
			m.view.display_lyrics(st);
			m.view.display_song_choice(st);

			
			this.setCurrent_song_panel(songPanel);
			songPanel.setIs_selected(true);
			
			
			
            System.out.println("SongPanel clicked: " + st);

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

}

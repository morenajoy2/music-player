import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

import javazoom.jl.decoder.JavaLayerException;
import javazoom.jl.player.Player;
import javazoom.jl.player.advanced.AdvancedPlayer;
import javazoom.jl.player.advanced.PlaybackEvent;
import javazoom.jl.player.advanced.PlaybackListener;



public class Model {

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

	
	
	
	public Model(MainFrame m) {
		// TODO Auto-generated constructor stub
		
		this.m = m;
		get_song_titles();
		
		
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
		
		
		
	}
	
	public List<String> get_song_titles() {
		
        List<String> songTitles = new ArrayList<>();
        String folderPath = "SONGS";

        File folder = new File(folderPath);

        // Make sure the folder exists and is a directory
        if (folder.exists() && folder.isDirectory()) {
            // List all files in the folder
            File[] files = folder.listFiles();
            if (files != null) {
                for (File file : files) {
                    String fileName = file.getName();
                    // Get the file name without extension
                    String fileNameWithoutExtension = fileName.substring(0, fileName.lastIndexOf('.'));
                    songTitles.add(fileNameWithoutExtension);
                }
            } else {
                System.out.println("The folder is empty.");
            }
        } else {
            System.out.println("The specified folder does not exist or is not a directory.");
        }
        
        return songTitles;
	}
	
	
	public void get_image_by_name(String image_name) {
		
		String folderPath = "PICTURES";
		
		File folder = new File(folderPath);

        // Make sure the folder exists and is a directory
        if (folder.exists() && folder.isDirectory()) {
            // List all files in the folder
            File[] files = folder.listFiles();
            if (files != null) {
                System.out.println("Files in folder " + folder.getAbsolutePath() + ":");
                for (File file : files) {
                    System.out.println(file.getName());
                }
            } else {
                System.out.println("The folder is empty.");
            }
        } else {
            System.out.println("The specified folder does not exist or is not a directory.");
        }
        
	}

	
	public void resume_song(String st) {

        String file_path = "SONGS/" + st + ".mp3";
        try {
			this.file = new FileInputStream(file_path);
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.file);
		

        try {
			player = new Player(bufferedInputStream);
		} catch (JavaLayerException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
            
        try {
			this.file .skip(getTotalLength() - getPauseLength());
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
        Thread playbackThread = new Thread(() -> {
            try {
                this.player.play();
            } catch (Exception ex) {
                System.out.println("Error while playing the song.");
                ex.printStackTrace();
            }
        });

        // Start the playback thread
        playbackThread.start();
        
        
	}
	
	public void play_song(String st) {
		
		
		if (isIs_playing() == true) {
			return;
		}
		
		
	    try {
	        String file_path = "SONGS/" + st + ".mp3";
	        	        
	        
	        this.file = new FileInputStream(file_path);
	        BufferedInputStream bufferedInputStream = new BufferedInputStream(this.file);
	        
	        this.player = new Player(file);
	        this.setTotalLength(file.available());

	        
            
            this.ap = new AdvancedPlayer(bufferedInputStream);
            setTotalLength(this.file.available());


	        //file.skip(totalLength - pauseLength);
	        // Create a new thread for song playback
	        Thread playbackThread = new Thread(() -> {
	            try {
	                this.player.play();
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
		
		setIs_playing(false);

		try {
		    if (this.player != null) {
		        // Store the available length before closing the stream
		        long availableLength = this.file.available();
		        
		        this.player.close();
		        this.setPauseLength(availableLength);

		        file.close();
		    }
		} catch (Exception ex) {
		    System.out.println("Error while pausing the song.");
		    ex.printStackTrace();
		}

	}
	
	public void stop_song() {
	    try {
	        if (this.player != null) {
	            this.player.close();
	            file.close();
	            this.setPauseLength(0);
	        }
	    } catch (Exception ex) {
	        System.out.println("Error while stopping the song.");
	        ex.printStackTrace();
	    }
	    
	    setIs_playing(false);
	}

	
	public void decide_playback() {
        if (!this.isIs_playing()) {
            // Switch to play mode if not already playing
        	
        	System.out.print(this.getSong_title());
        	
        	if (this.getPauseLength() > 0) {
        	
        		this.resume_song(this.getSong_title());
        	}
        	
        	else {
        		
        		this.play_song(this.getSong_title());	
        	}
            
            this.setIs_playing(true);
            
        } else {
            // Switch to pause mode if already playing
        	this.setIs_playing(false);
        	this.pause_song();
            
            
        }
	}
	
	public void play_next_song() {
		
		
		stop_song();
		
		this.setPauseLength(0);
		
		m.view.setCurrent_song_panel(getSongNumber());
		
		m.view.remote_select_songpanel(getSongNumber(), false);
		m.view.reset_play_button_icon();
		
		SongPanel other_song_panel = m.view.getCurrent_song_panel();
		other_song_panel.setIs_selected(false);
		
		
		setSongNumber(getSongNumber() + 1);
		
		if (this.getSongNumber() >= songs.size()) {
			
			setSongNumber(0);
			setSong_title(songs.get(0));
		
		}
		
		setSong_title(songs.get(getSongNumber()));
		m.view.remote_select_songpanel(getSongNumber(), true);
		

		
		try {
            	play_song(getSong_title());
				m.view.display_lyrics(getSong_title());
				m.view.display_song_choice(getSong_title());
				
				m.view.setCurrent_song_panel(getSongNumber());
            
        } catch (Exception ex) {
            System.out.println("Error while pausing the song.");
            ex.printStackTrace();
        };
        
        
		setIs_playing(true);
		m.view.reset_play_button_icon();

	}
	
	public void play_prev_song() {
		
		
		
		stop_song();
		
		this.setPauseLength(0);
		
		m.view.remote_select_songpanel(getSongNumber(), false);
		m.view.reset_play_button_icon();
		
		
		
		
		setSongNumber(getSongNumber() - 1);

		if (this.getSongNumber() < 0){
			
			setSongNumber(songs.size() - 1);
		}
		
		setSong_title(songs.get(getSongNumber()));
		m.view.remote_select_songpanel(getSongNumber(), true);
		
		try {
            
				play_song(getSong_title());
				m.view.display_song_choice(getSong_title());
				m.view.display_lyrics(getSong_title());
				
				m.view.setCurrent_song_panel(getSongNumber());
            
        } catch (Exception ex) {
            System.out.println("Error while pausing the song.");
            ex.printStackTrace();
        }
		
		setIs_playing(true);
		m.view.reset_play_button_icon();
	}

	public boolean isIs_playing() {
		return is_playing;
	}

	public void setIs_playing(boolean is_playing) {
		
		
		
		this.is_playing = is_playing;

	}

	public String getSong_title() {
		return song_title;
	}

	public void setSong_title(String song_title) {
		this.song_title = song_title;
	}

	public int getSongNumber() {
		return songNumber;
	}

	public void setSongNumber(int songNumber) {
		this.songNumber = songNumber;
	}

	public long getTotalLength() {
		return totalLength;
	}

	public void setTotalLength(long totalLength) {
		this.totalLength = totalLength;
	}

	public long getPauseLength() {
		return pauseLength;
	}

	public void setPauseLength(long pauseLength) {
		this.pauseLength = pauseLength;
	}


	
	

}

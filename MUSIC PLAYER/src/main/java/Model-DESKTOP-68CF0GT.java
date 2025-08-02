import java.io.File;
import java.util.ArrayList;
import java.util.List;



public class Model {

	public MainFrame m;
	
	
	private String song_current;
	private String song_prev;
	private String song_next;

	
	public Model(MainFrame m) {
		// TODO Auto-generated constructor stub
		
		this.m = m;
		get_song_titles();
		
		
		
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


	public String getSong_current() {
		return song_current;
	}


	public void setSong_current(String song_current) {
		this.song_current = song_current;
	}


	public String getSong_prev() {
		return song_prev;
	}


	public void setSong_prev(String song_prev) {
		this.song_prev = song_prev;
	}


	public String getSong_next() {
		return song_next;
	}


	public void setSong_next(String song_next) {
		this.song_next = song_next;
	}
	
	
	

}

import javax.swing.*;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.awt.event.ActionEvent;

public class View {
	
	private JTextPane lyricsPane;
	private JLabel current_song_title_label;
	private ImagePanel current_song_image;
	private JScrollPane song_list;
	
	private String current_song_title;
	
	private RightSidebar sidebar_right;
	
	int x=0;
	int modulus=2;
	
	MainFrame m;
	
    public View(MainFrame m) {

        // This is where the panels with the songs are at
        JPanel sidebar_left = new LeftSidebar(m);
        

        // This is where the data on individual songs is at
        sidebar_right = new RightSidebar(m.con);


        // This is where one views the lyrics
        JPanel center_view = new JPanel();
        center_view.setBorder(BorderFactory.createLineBorder(Color.BLUE));
        
        lyricsPane = new JTextPane();
        lyricsPane.setEditable(false);
        // Adjust the style to handle line breaks properly
        StyledDocument doc = lyricsPane.getStyledDocument();
        SimpleAttributeSet attributes = new SimpleAttributeSet();
        StyleConstants.setLineSpacing(attributes, 0.5f); // You can adjust the line spacing as needed

        // Set the font to "Impact"
        Font impactFont = new Font("Impact", Font.PLAIN, 14); // Change the font size as needed
        StyleConstants.setFontFamily(attributes, impactFont.getFamily());
        StyleConstants.setFontSize(attributes, impactFont.getSize());
        
        // Apply the modified attributes to the document
        doc.setParagraphAttributes(0, doc.getLength(), attributes, false);

        JScrollPane scrollPane = new JScrollPane(lyricsPane);
        scrollPane.setPreferredSize(new Dimension(400, 680));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0; // Make the lyrics panel take up all available horizontal space
        gbc.weighty = 1.0; // Make the lyrics panel take up all available vertical space
        center_view.add(scrollPane, gbc);
        
        
        

        m.add(sidebar_left, BorderLayout.WEST);
        m.add(center_view, BorderLayout.CENTER);
        m.add(sidebar_right, BorderLayout.EAST);

    }

    public void display_lyrics(String song_title) {
    	
    	
        // Access txt files from the folder by name
        String song_lyrics_file_path = "LYRICS/" + song_title + ".txt";

        // Read the text from the file into this
        StringBuilder song_lyrics = new StringBuilder();

        try (BufferedReader br = new BufferedReader(new FileReader(song_lyrics_file_path))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Append each line of the lyrics to the StringBuilder
                song_lyrics.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
            // Handle the exception gracefully, show an error message, or take appropriate action
        }

        // Assuming "lyrics_pane" is a JTextPane for displaying lyrics
        lyricsPane.setText(song_lyrics.toString());
    }

    public void display_song_choice(String song_title) {
        // Add code which will compute the song_image path
    	
    	String song_image_path = song_title + ".jpg";
    	
    	sidebar_right.current_song_title_label.setText(song_title);
    	
    	//sidebar_right.current_song_title_label.setText(song_title);

    	//current_song_image.drawImage(song_image_path);
    	
    	
    }

    public void add_new_song_panel(String song_title, String album_title) {
        // Add code to add a new song panel
    	
    	SongPanel new_song_panel = new SongPanel(song_title, album_title, m);
    	
    	song_list.add(new_song_panel);
    	
    	
    }
    
    public void update_currently_playing_song_image() {
    	
    	ImagePanel current_song_image;
    }
}

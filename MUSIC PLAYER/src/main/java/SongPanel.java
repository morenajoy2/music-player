import javax.swing.JLabel;
import javax.swing.JPanel;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class SongPanel extends JPanel {

    public String songtitle;
    public String albumtitle;

    private JLabel st_label;
    private ImagePanel st_image;
    
    private Controller con;
    
    private boolean is_selected;

    private int idx;
    
    public SongPanel(String st, String at, MainFrame m){
        songtitle = st;
        albumtitle = at;
        con = m.get_controller();
        
        this.addMouseListener(con);


        this.setLayout(new FlowLayout(FlowLayout.LEFT));

        this.st_image = new ImagePanel(st);
        this.add(st_image);

        this.st_label = new JLabel(st);
        this.add(st_label);


    }

	public void setIs_selected(boolean is_selected) {
		this.is_selected = is_selected;
		
		if (this.is_selected ) {
			this.setBackground(Color.LIGHT_GRAY);
		}
		else {
			this.setBackground(Color.DARK_GRAY);
		}
	}

	public int getIdx() {
		return idx;
	}

	public void setIdx(int idx) {
		this.idx = idx;
	}
}

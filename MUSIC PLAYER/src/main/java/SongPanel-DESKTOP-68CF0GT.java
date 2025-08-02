import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.FlowLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class SongPanel extends JPanel {

    public String songtitle;
    public String albumtitle;

    private JLabel st_label;
    private ImagePanel st_image;
    
    private Controller con;

    public SongPanel(String st, String at, MainFrame m) {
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
}

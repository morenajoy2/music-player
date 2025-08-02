import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class ImagePanel extends Canvas {

    private BufferedImage image;

    public ImagePanel(String image_title) {
        String image_path = "PICTURES/taylor.png";

        this.setPreferredSize(new Dimension(72, 72));
    }

    public ImagePanel(String image_title, Dimension diff_dim) {
        String image_path = "PICTURES/" + image_title + ".p";

        this.setPreferredSize(diff_dim);
    }
    
    public void paint(Graphics g) {
    	
    	String image_path = "PICTURES/taylor.png";
    	
        Toolkit t=Toolkit.getDefaultToolkit();  
        Image i=t.getImage(image_path);  
        
        g.drawImage(i, 0,0,this);  
    }


}

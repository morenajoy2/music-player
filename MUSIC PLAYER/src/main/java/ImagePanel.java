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
    
    private String image_location;

    public ImagePanel(String image_title) {
        setImage_location(image_title);

        this.setPreferredSize(new Dimension(72, 72));
        
        repaint();
        
    }

    public ImagePanel(String image_title, Dimension diff_dim) {
    	setImage_location(image_title);

        this.setPreferredSize(diff_dim);
        repaint();
        
    }
    
    public void paint(Graphics g) {
        super.paint(g);
        
        if (image != null) {
            int width = getWidth();
            int height = getHeight();
            
            Image scaledImage = image.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            g.drawImage(scaledImage, 0, 0, this);
        }
    }


	public String getImage_location() {
		return image_location;
	}

	public void setImage_location(String image_title) {
	    String jpgPath = "PICTURES/" + image_title + ".jpg";
	    String pngPath = "PICTURES/" + image_title + ".png";

	    if (fileExists(jpgPath)) {
	        setImage(image_title + ".jpg");
	    } else if (fileExists(pngPath)) {
	        setImage(image_title + ".png");
	    } else {
	        // No image found
	        System.out.println("Image not found: " + image_title);
	    }

	    repaint();
	}

		
	private boolean fileExists(String filePath) {
	    File file = new File(filePath);
	    return file.exists() && !file.isDirectory();
	}
	
	private void setImage(String imageName) {
	    try {
	        image = ImageIO.read(new File("PICTURES/" + imageName));
	        
	        repaint();
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}

}

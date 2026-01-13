
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.File;
import javax.imageio.ImageIO;
import java.awt.*;
import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
public class ImageEditorPanel extends JPanel implements KeyListener {

    Color[][] pixels;

    public ImageEditorPanel() {
        BufferedImage imageIn = null;
        try {
            // the image should be in the main project folder, not in \src or \bin
            imageIn = ImageIO.read(new File("CURRY FROM DOWN TOWN.jpg"));
        } catch (IOException e) {
            System.out.println(e);
            System.exit(1);
        }
        pixels = makeColorArray(imageIn);
        setPreferredSize(new Dimension(pixels[0].length, pixels.length));
        setBackground(Color.BLACK);

        
       
        addKeyListener(this);
    }

    
    public void paintComponent(Graphics g) {
        super.paintComponent(g); 
        // paints the array pixels onto the screen
        for (int row = 0; row < pixels.length; row++) {
            for (int col = 0; col < pixels[0].length; col++) {
                g.setColor(pixels[row][col]);
                g.fillRect(col, row, 1, 1);
            }
        }
    }

    public void run() {
        // call your image-processing methods here OR call them from keyboard event
        // handling methods
        repaint();
    }

    public Color[][] hflip(Color[][] orig) {
        int rows = orig.length;
        int cols = orig[0].length;
        Color[][] flipped = new Color[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                flipped[r][cols - 1 - c] = orig[r][c];
            }
        }
        return flipped;
    }

    public Color[][] vflip(Color[][] orig) {
        int rows = orig.length;
        int cols = orig[0].length;
        Color[][] flipped = new Color[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                flipped[rows - 1 - r][c] = orig[r][c];
            }
        }
        return flipped;
    }

    public Color[][] grayScale(Color[][] orig) {
        int rows = orig.length;
        int cols = orig[0].length;
        Color[][] grayScale = new Color[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Color checkOrig = orig[r][c];
                int gray = (int)(0.299 * checkOrig.getRed() + 0.587 * checkOrig.getGreen() + 0.114 * checkOrig.getBlue());

                grayScale[r][c] = new Color(gray, gray, gray);
            }
        }
        return grayScale;
    }

    
    public Color[][] rotateColors(Color[][] orig) {
        int rows = orig.length;
        int cols = orig[0].length;
        Color[][] rotated = new Color[rows][cols];

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Color getColors = orig[r][c];
                int R = getColors.getRed();
                int G = getColors.getGreen();
                int B = getColors.getBlue();
                int newR = B;
                int newG = R;
                int newB = G; 

                rotated[r][c] = new Color(newR, newG, newB);
        }
    }
        return rotated;
}
    
    
public Color[][] blur(Color[][] orig) {
    int rows = orig.length;
    int cols = orig[0].length;
    Color[][] blured = new Color[rows][cols];

    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            int sumR = 0;
            int sumG = 0; 
            int sumB = 0; 
            int count = 0;

            
            for (int rowRadius = -1; rowRadius <= 1; rowRadius++) {
                for (int colRadius = -1; colRadius <= 1; colRadius++) {
                    int neighborRow = r + rowRadius;
                    int neighborCol = c + colRadius;

    
                    if (neighborRow < 0) neighborRow = 0;
                    if (neighborRow >= rows) neighborRow = rows - 1;
                    if (neighborCol < 0) neighborCol = 0;
                    if (neighborCol >= cols) neighborCol = cols - 1;

                    Color pixel = orig[neighborRow][neighborCol];
                    sumR += pixel.getRed();
                    sumG += pixel.getGreen();
                    sumB += pixel.getBlue();
                    count++;
                }
            }

        
            blured[r][c] = new Color(sumR / count, sumG / count, sumB / count);
        }
    }
    return blured;
}
/* Its like kinda like gray scale but not really but it doesnt work so idk */
public Color[][] saturate(Color[][] orig) {
    int rows = orig.length;
    int cols = orig[0].length;
    Color[][] saturate = new Color[rows][cols];

    for (int r = 0; r < rows; r++) {
        for (int c = 0; c < cols; c++) {
            Color in = orig[r][c];

            int gray = (int)(0.299 * in.getRed() + 0.587 * in.getGreen() + 0.114 * in.getBlue());

            int satR = in.getRed() - gray;
            int satG = in.getGreen() - gray;
            int satB = in.getBlue() - gray;

        
            int newR = (int)(gray + 2 * satR);
            int newG = (int)(gray + 2 * satG);
            int newB = (int)(gray + 2 * satB);

            saturate[r][c] = new Color(newR, newG, newB);
        }
    }
    return saturate;
}


    public Color[][] makeColorArray(BufferedImage image) {
        int width = image.getWidth();
        int height = image.getHeight();
        Color[][] result = new Color[height][width];

        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                Color c = new Color(image.getRGB(col, row), true);
                result[row][col] = c;
            }
        }
        return result;
    }
    

    @Override
    public void keyPressed(KeyEvent e) {
        boolean changed = false;

        if (e.getKeyCode() == KeyEvent.VK_H) {
            pixels = hflip(pixels);
            changed = true;
        } else if (e.getKeyCode() == KeyEvent.VK_V) {
            pixels = vflip(pixels);
            changed = true;
        } else if (e.getKeyCode() == KeyEvent.VK_G){
            pixels = grayScale(pixels); 
            changed = true;
        } else if (e.getKeyCode() == KeyEvent.VK_R){
            pixels = rotateColors(pixels);
            changed = true;
        } else if (e.getKeyCode() == KeyEvent.VK_B){
            pixels = blur(pixels);
            changed = true;
        } else if (e.getKeyCode() == KeyEvent.VK_S){
            pixels = saturate(pixels);
            changed = true;
        }

        if (changed) {
            repaint();
        }
    }

    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}

}

    

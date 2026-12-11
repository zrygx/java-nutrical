package images;

import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

public class CreateBG extends JPanel {
    private Image bgimage;

    public CreateBG() {
        URL imgUrl = getClass().getResource("/images/CreateLog.png");
        if (imgUrl != null) {
            bgimage = new ImageIcon(imgUrl).getImage();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bgimage != null) {
            g.drawImage(bgimage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
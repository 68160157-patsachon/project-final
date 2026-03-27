import java.awt.*;
import javax.swing.*;


public class DominoTile {
    public static final int W = 75;
    public static final int H = 110;
    protected int side1, side2;
    protected static Image tileBase;


    public DominoTile(int s1, int s2) {
        this.side1 = s1;
        this.side2 = s2;
        if (tileBase == null) {
            tileBase = new ImageIcon("pic/tile_base.png").getImage();
        }
    }


    public boolean isDouble() {
        return side1 == side2;
    }


    public void render(Graphics2D g2d, int x, int y, boolean isHorizontal) {
        // เบิ้ลบังคับตั้ง, ปกติตามที่สั่ง
        boolean vertical = !isHorizontal || isDouble();


        int drawW = vertical ? W : H;
        int drawH = vertical ? H : W;


        if (tileBase != null) {
            g2d.drawImage(tileBase, x, y, drawW, drawH, null);
        }


        g2d.setColor(new Color(150, 80, 100));
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 16));


        if (vertical) {
            // วางตั้ง: เส้นแบ่งแนวนอน, เลขบน/ล่าง
            g2d.drawLine(x + 5, y + H / 2, x + W - 5, y + H / 2);
            g2d.drawString(String.valueOf(side1), x + W / 2 - 6, y + H / 2 - 10);
            g2d.drawString(String.valueOf(side2), x + W / 2 - 6, y + H / 2 + 22);
        } else {
            // วางนอน: เส้นแบ่งแนวตั้ง, เลขซ้าย/ขวา
            g2d.drawLine(x + H / 2, y + 5, x + H / 2, y + W - 5);
            g2d.drawString(String.valueOf(side1), x + H / 2 - 22, y + W / 2 + 6);
            g2d.drawString(String.valueOf(side2), x + H / 2 + 10, y + W / 2 + 6);
        }
    }


    public void flip() {
        int t = side1;
        side1 = side2;
        side2 = t;
    }


    public int getLeft()  { return side1; }
    public int getRight() { return side2; }
}

import java.awt.*;

public class ElementalTile extends DominoTile {
    private Image elementImg;

    public ElementalTile(int s1, int s2, Image img) {
        super(s1, s2);
        this.elementImg = img;
    }

    @Override // ✅ แก้ Error render ให้ตรงกับ DominoTile
    public void render(Graphics2D g2d, int x, int y, boolean isHorizontal) {
        super.render(g2d, x, y, isHorizontal);

        if (elementImg != null) {
            int iconSize = 25;
            // ตอนนี้เรียก isDouble() ได้แล้วเพราะเราเพิ่มในคลาสแม่แล้วครับ
            if (isDouble()) {
                g2d.drawImage(elementImg, x + W/2 - iconSize/2, y + H/2 - iconSize/2, iconSize, iconSize, null);
            } else {
                g2d.drawImage(elementImg, x + W/2 - iconSize/2, y + H - 45, iconSize, iconSize, null);
            }
        }
    }
}

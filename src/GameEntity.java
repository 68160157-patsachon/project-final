import java.awt.Graphics2D;

public abstract class GameEntity {
    protected int x, y;
    // กำหนดให้รับ Graphics2D และพิกัด เพื่อป้องกัน Error ในคลาสลูก
    public abstract void render(Graphics2D g2d, int x, int y);
}

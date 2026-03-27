import java.util.*;

public class AIPlayer {
    private String name;
    private List<DominoTile> hand = new ArrayList<>();

    public AIPlayer(String name) {
        this.name = name;
    }

    public void addTile(DominoTile t) { hand.add(t); }
    public List<DominoTile> getHand() { return hand; }

    public DominoTile thinkAndPlay(int boardLeft, int boardRight) {
        for (int i = 0; i < hand.size(); i++) {
            DominoTile t = hand.get(i);
            // ตรวจสอบว่าหมากในมือตัวไหนวางต่อหัวหรือท้ายกระดานได้บ้าง
            if (t.getLeft() == boardRight || t.getRight() == boardRight ||
                    t.getLeft() == boardLeft || t.getRight() == boardLeft) {
                return hand.remove(i);
            }
        }
        return null; // วางไม่ได้เลย
    }
}

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;




public class GameMenu extends JPanel {
    private JButton bot1, bot2, bot3;
    private int selectedAI = 1;
    private Image bg, avatar;
    private Consumer<Integer> onPlay;




    public GameMenu(Image bg, Image avatar, Consumer<Integer> onPlay) {
        this.bg = bg; this.avatar = avatar; this.onPlay = onPlay;
        setLayout(null);




        bot1 = createBotBtn("1", 660);
        bot2 = createBotBtn("2", 740);
        bot3 = createBotBtn("3", 820);




        bot1.addActionListener(e -> { selectedAI = 1; refreshSelection(); });
        bot2.addActionListener(e -> { selectedAI = 2; refreshSelection(); });
        bot3.addActionListener(e -> { selectedAI = 3; refreshSelection(); });




        add(bot1); add(bot2); add(bot3);
        refreshSelection();




        JButton playBtn = new JButton("Play");
        playBtn.setBounds(645, 600, 270, 75);
        playBtn.addActionListener(e -> onPlay.accept(selectedAI));
        add(playBtn);
    }




    private JButton createBotBtn(String text, int x) {
        JButton b = new JButton(text);
        b.setBounds(x, 500, 70, 70);
        b.setFont(new Font("Segoe UI", Font.BOLD, 20));
        b.setBackground(Color.WHITE);
        return b;
    }




    // ✅ เปลี่ยนชื่อจาก updateUI เป็น refreshSelection
    private void refreshSelection() {
        Color pink = new Color(255, 182, 193);
        bot1.setBackground(selectedAI == 1 ? pink : Color.WHITE);
        bot2.setBackground(selectedAI == 2 ? pink : Color.WHITE);
        bot3.setBackground(selectedAI == 3 ? pink : Color.WHITE);
    }




    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (bg != null) g.drawImage(bg, 0, 0, getWidth(), getHeight(), null);
        if (avatar != null) g.drawImage(avatar, 720, 350, 120, 120, null);
    }
}

import javax.swing.*;
import java.awt.*;




public class Main {
  public static void main(String[] args) {
    JFrame f = new JFrame(" Cute Domino 🎀");
    CardLayout cardLayout = new CardLayout();
    JPanel mainPanel = new JPanel(cardLayout);




    Image menuBg = new ImageIcon("pic/bg.png").getImage();
    Image gameBg = new ImageIcon("pic/gh.png").getImage();
    Image avatar = new ImageIcon("pic/avatar.PNG").getImage();




    GameMenu menu = new GameMenu(menuBg, avatar, (aiCount) -> {
      ElementalDominoGame game = new ElementalDominoGame(gameBg, aiCount);
      mainPanel.add(game, "GAME");
      cardLayout.show(mainPanel, "GAME");
    });




    mainPanel.add(menu, "MENU");
    f.add(mainPanel);
    f.setExtendedState(JFrame.MAXIMIZED_BOTH);
    f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    f.setLocationRelativeTo(null);
    f.setVisible(true);
  }
}


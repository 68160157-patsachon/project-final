import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class ElementalDominoGame extends JPanel {
    private final java.util.List<DominoTile> playerHand = new ArrayList<>();
    private final java.util.List<java.util.List<DominoTile>> allBotsHands = new ArrayList<>();
    private final LinkedList<DominoTile> board = new LinkedList<>();
    private final Image bg;
    private final int aiCount;
    private int currentTurn = 0;
    private final javax.swing.Timer aiTimer;

    private boolean showWinScreen = false;
    private String winMessage = "";
    private JButton playAgainBtn;
    private JButton exitBtn;
    private JButton drawBtn;


    public ElementalDominoGame(Image bg, int aiCount) {
        this.bg = bg;
        this.aiCount = aiCount;
        setLayout(null);
        initGame();


        aiTimer = new javax.swing.Timer(1500, e -> nextTurn());
        aiTimer.setRepeats(false);


        drawBtn = new JButton("DRAW");
        drawBtn.setBackground(new Color(255, 200, 220));
        drawBtn.setFocusable(false);
        drawBtn.addActionListener(e -> {
            if (currentTurn == 0 && !showWinScreen) {
                playerHand.add(new DominoTile(new Random().nextInt(7), new Random().nextInt(7)));
                repaint();
            }
        });
        add(drawBtn);


        playAgainBtn = new JButton("PLAY AGAIN");
        playAgainBtn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        playAgainBtn.setBackground(new Color(255, 182, 193));
        playAgainBtn.setFocusPainted(false);
        playAgainBtn.setVisible(false);
        playAgainBtn.addActionListener(e -> {
            showWinScreen = false;
            resetGame();
        });
        add(playAgainBtn);


        exitBtn = new JButton("EXIT");
        exitBtn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        exitBtn.setBackground(new Color(200, 100, 120));
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFocusPainted(false);
        exitBtn.setVisible(false);
        exitBtn.addActionListener(e -> System.exit(0));
        add(exitBtn);


        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (currentTurn == 0 && !showWinScreen)
                    handlePlayerClick(e.getX(), e.getY());
            }
        });


        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                updateButtonPositions();
            }
        });
    }


    private void updateButtonPositions() {
        int w = getWidth();
        int h = getHeight();
        if (w == 0 || h == 0) return;


        drawBtn.setBounds(w - 130, h - 80, 110, 50);


        int boxW = 500, boxH = 240;
        int bx = (w - boxW) / 2;
        int by = (h - boxH) / 2;
        playAgainBtn.setBounds(bx + 30, by + 145, 200, 55);
        exitBtn.setBounds(bx + 270, by + 145, 200, 55);
    }


    private void initGame() {
        Random r = new Random();
        playerHand.clear();
        allBotsHands.clear();
        board.clear();


        for (int i = 0; i < 7; i++)
            playerHand.add(new DominoTile(r.nextInt(7), r.nextInt(7)));


        for (int i = 0; i < aiCount; i++) {
            java.util.List<DominoTile> botHand = new ArrayList<>();
            for (int j = 0; j < 7; j++)
                botHand.add(new DominoTile(r.nextInt(7), r.nextInt(7)));
            allBotsHands.add(botHand);
        }


        board.add(new DominoTile(r.nextInt(7), r.nextInt(7)));
    }


    private void handlePlayerClick(int mx, int my) {
        int totalW = playerHand.size() * (DominoTile.H + 15);
        int hx = (getWidth() - totalW) / 2;
        int hy = getHeight() - 145;


        for (int i = 0; i < playerHand.size(); i++) {
            if (mx >= hx && mx <= hx + DominoTile.H && my >= hy && my <= hy + DominoTile.W) {
                DominoTile s = playerHand.get(i);
                if (canPlace(s)) {
                    placeOnBoard(s);
                    playerHand.remove(i);
                    checkWin();
                    currentTurn = 1;
                    aiTimer.start();
                }
                repaint();
                return;
            }
            hx += DominoTile.H + 15;
        }
    }


    private void nextTurn() {
        if (isBlocked()) { decideBlockedWinner(); return; }
        if (currentTurn == 0) return;


        botPlay(allBotsHands.get(currentTurn - 1));
        checkWin();


        if (currentTurn < aiCount) {
            currentTurn++;
            aiTimer.start();
        } else {
            currentTurn = 0;
        }
        repaint();
    }


    private void botPlay(java.util.List<DominoTile> hand) {
        for (int i = 0; i < hand.size(); i++) {
            DominoTile t = hand.get(i);
            if (canPlace(t)) {
                placeOnBoard(t);
                hand.remove(i);
                return;
            }
        }
        hand.add(new DominoTile(new Random().nextInt(7), new Random().nextInt(7)));
    }


    private boolean canPlace(DominoTile t) {
        if (board.isEmpty()) return true;
        int boardLeft  = board.getFirst().getLeft();
        int boardRight = board.getLast().getRight();
        return t.getLeft() == boardRight || t.getRight() == boardRight
                || t.getLeft() == boardLeft  || t.getRight() == boardLeft;
    }


    private void placeOnBoard(DominoTile t) {
        if (board.isEmpty()) { board.addLast(t); return; }
        int boardLeft  = board.getFirst().getLeft();
        int boardRight = board.getLast().getRight();


        if      (t.getLeft()  == boardRight) { board.addLast(t); }
        else if (t.getRight() == boardRight) { t.flip(); board.addLast(t); }
        else if (t.getRight() == boardLeft)  { board.addFirst(t); }
        else if (t.getLeft()  == boardLeft)  { t.flip(); board.addFirst(t); }
    }


    private void checkWin() {
        if (playerHand.isEmpty()) {
            winMessage = "🎉 YOU WIN!";
            showWinScreen = true;
            updateButtonPositions();
            repaint();
            return;
        }
        for (int i = 0; i < allBotsHands.size(); i++) {
            if (allBotsHands.get(i).isEmpty()) {
                winMessage = "💀 BOT " + (i + 1) + " WINS!";
                showWinScreen = true;
                updateButtonPositions();
                repaint();
                return;
            }
        }
    }


    private boolean isBlocked() {
        for (DominoTile t : playerHand)
            if (canPlace(t)) return false;
        for (java.util.List<DominoTile> hand : allBotsHands)
            for (DominoTile t : hand)
                if (canPlace(t)) return false;
        return true;
    }


    private void decideBlockedWinner() {
        int bestScore = calculateScore(playerHand);
        String winner = "YOU";
        for (int i = 0; i < allBotsHands.size(); i++) {
            int botScore = calculateScore(allBotsHands.get(i));
            if (botScore < bestScore) { bestScore = botScore; winner = "BOT " + (i + 1); }
        }
        winMessage = "🧱 BLOCK! " + winner + " WINS!";
        showWinScreen = true;
        updateButtonPositions();
        repaint();
    }


    private int calculateScore(java.util.List<DominoTile> hand) {
        int sum = 0;
        for (DominoTile t : hand) sum += t.getLeft() + t.getRight();
        return sum;
    }


    private void resetGame() {
        currentTurn = 0;
        showWinScreen = false;
        initGame();
        updateButtonPositions();
        repaint();
    }


    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);


        int W = getWidth();
        int H = getHeight();


        if (bg != null) g2d.drawImage(bg, 0, 0, W, H, null);


        g2d.setFont(new Font("Segoe UI", Font.BOLD, 28));
        g2d.setColor(new Color(120, 50, 80));
        g2d.drawString((currentTurn == 0) ? "Your Turn" : "Thinking...", 20, 45);


        drawBotHands(g2d, W, H);
        drawSnakeBoard(g2d, W, H);


        g2d.setColor(currentTurn == 0 ? new Color(255, 50, 100) : Color.DARK_GRAY);
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 20));
        g2d.drawString("YOU", W / 2 - 20, H - 165);


        int totalTileW = playerHand.size() * (DominoTile.H + 15);
        int hx = (W - totalTileW) / 2;
        int hy = H - 145;
        for (DominoTile t : playerHand) {
            t.render(g2d, hx, hy, false);
            hx += DominoTile.H + 15;
        }


        if (showWinScreen) {
            int boxW = 500, boxH = 240;
            int bx = (W - boxW) / 2;
            int by = (H - boxH) / 2;


            playAgainBtn.setVisible(true);
            exitBtn.setVisible(true);


            g2d.setColor(new Color(0, 0, 0, 160));
            g2d.fillRect(0, 0, W, H);


            g2d.setColor(new Color(255, 240, 245));
            g2d.fillRoundRect(bx, by, boxW, boxH, 30, 30);


            g2d.setColor(new Color(255, 105, 180));
            g2d.setStroke(new BasicStroke(4));
            g2d.drawRoundRect(bx, by, boxW, boxH, 30, 30);


            g2d.setFont(new Font("Segoe UI", Font.BOLD, 32));
            g2d.setColor(new Color(120, 50, 80));
            FontMetrics fm = g2d.getFontMetrics();
            g2d.drawString(winMessage, bx + (boxW - fm.stringWidth(winMessage)) / 2, by + 90);


            g2d.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            g2d.setColor(new Color(160, 80, 100));
            String scoreStr = "Your score: " + calculateScore(playerHand) + " pts remaining";
            FontMetrics fm2 = g2d.getFontMetrics();
            g2d.drawString(scoreStr, bx + (boxW - fm2.stringWidth(scoreStr)) / 2, by + 125);
        } else {
            playAgainBtn.setVisible(false);
            exitBtn.setVisible(false);
        }
    }


    private void drawSnakeBoard(Graphics2D g2d, int W, int H) {
        if (board.isEmpty()) return;


        int margin     = 100;
        int startX     = margin;
        int maxX       = W - margin;
        int normalStep = DominoTile.H + 8;
        int doubleStep = DominoTile.W + 8;
        int rowH       = DominoTile.H + 16;


        // คำนวณจำนวนแถวเพื่อหา startY กึ่งกลาง
        int usedX = 0, numRows = 1;
        for (DominoTile t : board) {
            int step = t.isDouble() ? doubleStep : normalStep;
            if (usedX + step > (maxX - startX)) { numRows++; usedX = step; }
            else usedX += step;
        }


        int totalH       = numRows * rowH;
        int boardAreaTop = 60, boardAreaBottom = H - 200;
        int startY = boardAreaTop + ((boardAreaBottom - boardAreaTop) - totalH) / 2;
        if (startY < boardAreaTop) startY = boardAreaTop;


        int x = startX, y = startY;
        boolean goRight = true;


        for (DominoTile t : board) {
            boolean isDouble = t.isDouble();
            int step = isDouble ? doubleStep : normalStep;


            boolean overflow = goRight
                    ? (x + step > maxX)
                    : (x - step < startX - 8);


            if (overflow) {
                y += rowH;
                goRight = !goRight;
                x = goRight ? startX : maxX - step;
            }


            if (!goRight) {
                t.flip();
                t.render(g2d, x, y, !isDouble);
                t.flip();
            } else {
                t.render(g2d, x, y, !isDouble);
            }


            if (goRight) x += step;
            else         x -= step;
        }
    }


    private void drawBotHands(Graphics2D g2d, int W, int H) {
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 18));
        for (int b = 0; b < allBotsHands.size(); b++) {
            java.util.List<DominoTile> hand = allBotsHands.get(b);
            int botNum = b + 1;
            g2d.setColor(currentTurn == botNum ? new Color(255, 50, 100) : Color.DARK_GRAY);


            if (b == 0) {
                g2d.drawString("BOT 1", 15, 120);
                for (int i = 0; i < hand.size(); i++)
                    g2d.fillRoundRect(20, 138 + (i * 45), 40, 28, 8, 8);
            } else if (b == 1) {
                g2d.drawString("BOT 2", W / 2 - 25, 20);
                for (int i = 0; i < hand.size(); i++)
                    g2d.fillRoundRect(W / 2 - (hand.size() * 28) + (i * 55), 28, 50, 30, 10, 10);
            } else if (b == 2) {
                g2d.drawString("BOT 3", W - 75, 120);
                for (int i = 0; i < hand.size(); i++)
                    g2d.fillRoundRect(W - 62, 138 + (i * 45), 40, 28, 8, 8);
            }
        }
    }
}


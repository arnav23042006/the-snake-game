import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener {

    static final int WIDTH = 600;
    static final int HEIGHT = 600;
    static final int SIZE = 25;

    int x[] = new int[WIDTH * HEIGHT];
    int y[] = new int[WIDTH * HEIGHT];

    int body = 6;
    int foodX, foodY;
    int score = 0;

    char direction = 'R';
    boolean running = false;

    Timer timer;
    Random random;

    GamePanel() {
        random = new Random();
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(new MyKey());
        startGame();
    }

    void startGame() {
        newFood();
        running = true;
        timer = new Timer(100, this);
        timer.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (running) {

            g.setColor(Color.red);
            g.fillOval(foodX, foodY, SIZE, SIZE);

            for (int i = 0; i < body; i++) {
                g.setColor(i == 0 ? Color.green : new Color(45,180,0));
                g.fillRect(x[i], y[i], SIZE, SIZE);
            }

            g.setColor(Color.white);
            g.drawString("Score: " + score, 10, 20);

        } else {
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 40));
            g.drawString("Game Over", 200, 300);
        }
    }

    void newFood() {
        foodX = random.nextInt(WIDTH / SIZE) * SIZE;
        foodY = random.nextInt(HEIGHT / SIZE) * SIZE;
    }

    void move() {
        for (int i = body; i > 0; i--) {
            x[i] = x[i-1];
            y[i] = y[i-1];
        }

        switch(direction) {
            case 'U': y[0] -= SIZE; break;
            case 'D': y[0] += SIZE; break;
            case 'L': x[0] -= SIZE; break;
            case 'R': x[0] += SIZE; break;
        }
    }

    void checkFood() {
        if (x[0] == foodX && y[0] == foodY) {
            body++;
            score++;
            newFood();
        }
    }

    void checkCollision() {
        for (int i = body; i > 0; i--) {
            if (x[0] == x[i] && y[0] == y[i]) running = false;
        }

        if (x[0] < 0 || x[0] >= WIDTH || y[0] < 0 || y[0] >= HEIGHT) {
            running = false;
        }

        if (!running) timer.stop();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (running) {
                move();
                checkFood();
                checkCollision();
            }
            repaint();
        } catch(Exception ex) {
            System.out.println("Error: " + ex);
        }
    }

    class MyKey extends KeyAdapter {
        public void keyPressed(KeyEvent e) {
            switch(e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    if (direction != 'R') direction = 'L';
                    break;
                case KeyEvent.VK_RIGHT:
                    if (direction != 'L') direction = 'R';
                    break;
                case KeyEvent.VK_UP:
                    if (direction != 'D') direction = 'U';
                    break;
                case KeyEvent.VK_DOWN:
                    if (direction != 'U') direction = 'D';
                    break;
            }
        }
    }
}
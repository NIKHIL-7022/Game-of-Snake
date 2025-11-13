import javax.swing.*;

public class Game-of-Snake extends JFrame {
    
    public Game-of-Snake() {
        this.add(new GamePanel());
        this.setTitle("Snake Game");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack();
        this.setVisible(true);
        this.setLocationRelativeTo(null);
    }
    
    public static void main(String[] args) {
        new Game-of-Snake();
    }
}

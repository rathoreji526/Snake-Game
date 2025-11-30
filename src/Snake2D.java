import javax.swing.*;

public class Snake2D extends JFrame {
    Board board;
    Snake2D(){
        board = new Board();
        add(board);
        pack();
        setResizable(true);
        setVisible(true);
    }

    public static void main(String[] args) {
        Snake2D snake2D = new Snake2D();
    }
}
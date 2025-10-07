import javax.swing.JFrame;



public class App {
    public static void main(String[] args) throws Exception {

        int boardWidth = 600;
        int boardHeight = boardWidth;

        JFrame frame = new JFrame("Snake Game");
        frame.setVisible(true);
        
        frame.setSize(boardWidth, boardHeight);
        
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //JOptionPane.showMessageDialog(frame, "Hello, World!");
        GameEngine gameEngine = new GameEngine(boardWidth, boardHeight);
        frame.add(gameEngine);
        frame.pack();
        gameEngine.requestFocus();
    }
}

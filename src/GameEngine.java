import java.awt.*;
import java.awt.event.*;

import java.util.ArrayList;


import javax.swing.*;
import java.util.Random;

public class GameEngine extends JPanel implements ActionListener, KeyListener{
    
    private class Tile{
        int x;
        int y;

        Tile(int x, int y){
            this.x = x;
            this.y = y;
        }
    }
       
    
    //game board dimensions
    int boardWidth;
    int boardHeight;
    final int TileSize = 25;

    //snake properties
    Tile snakeHead;
    ArrayList<Tile> snakeBody;

    //food properties
    Tile food;
    Random rand;

    //game logic
    Timer gameLoop;
    int velocityX = 0;
    int velocityY = 0;
    int score = 0;
    boolean gameOver = false;


    //main constructor for the game engine
    GameEngine(int width, int height){
        boardWidth = width;
        boardHeight = height;

        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.black);
        addKeyListener(this);
        setFocusable(true);

        snakeHead = new Tile(5, 5);
        snakeBody = new ArrayList<Tile>();


        food = new Tile(10, 10);
        rand = new Random();
        placeFoodAtRandomLocation();

        gameLoop = new Timer(100, this);
        gameLoop.start();

        velocityX = 0;
        velocityY = 0;


    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g){
        //grid lines
        for (int i = 0; i < boardWidth / TileSize; i++) {
            g.drawLine(i * TileSize, 0, i * TileSize, boardHeight);
            g.drawLine(0, i * TileSize, boardWidth, i * TileSize);
        }

        //food
        g.setColor(Color.red);
        g.fillOval(food.x*TileSize, food.y*TileSize, TileSize, TileSize);


        //snake head
        g.setColor(Color.green);
        g.fillRect(snakeHead.x*TileSize, snakeHead.y*TileSize, TileSize, TileSize);

        //snake body
        for(int i= 0; i < snakeBody.size(); i++){
            Tile snakePart = snakeBody.get(i); //get each body part
            g.fillRect(snakePart.x*TileSize, snakePart.y*TileSize, TileSize, TileSize); //draw each body part
        }


        //score display
        g.setColor(Color.white);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Score: " + score, 10, 20);
        if(gameOver){
            g.setColor(Color.red);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("Game Over", boardWidth / 2 - 150, boardHeight / 2);
        }

    }


    public void placeFoodAtRandomLocation(){
        int maxX = boardWidth / TileSize;   //600/25 = 24
        int maxY = boardHeight / TileSize;  

        do {
            food.x = rand.nextInt(maxX); //0 to 23
            food.y = rand.nextInt(maxY);
        } while (food.x == snakeHead.x && food.y == snakeHead.y);//make sure food is not placed on the snake head

    }

    public boolean collision(Tile tile1, Tile tile2){
        if(tile1.x == tile2.x && tile1.y == tile2.y){
            return true; //collision detected
        }
        return false;
    }


    public void moveFunction(){
        //eat food logic
         if(collision(snakeHead, food)){
            score++;
            snakeBody.add(new Tile(food.x, food.y));
            placeFoodAtRandomLocation();
        }

        //snake body movement logic
        for(int i = snakeBody.size() - 1; i >= 0; i--){
            Tile currentPart = snakeBody.get(i);
            if(i==0){
                //first body part follows the head
                currentPart.x = snakeHead.x;
                currentPart.y = snakeHead.y;
                
            }else{
                Tile previousPart = snakeBody.get(i - 1);
                currentPart.x = previousPart.x;
                currentPart.y = previousPart.y;
            }
        }

        //snake head movement logic
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        //snake collision with its own body
        for(int i = 0; i < snakeBody.size(); i++){
            Tile bodyPart = snakeBody.get(i);
            if(collision(snakeHead, bodyPart)){
                gameOver = true;
                
            }
        }

        //snake collision with walls
        if(snakeHead.x < 0 || snakeHead.x >= boardWidth / TileSize || 
        snakeHead.y < 0 || snakeHead.y >= boardHeight / TileSize){
            gameOver = true;
        }

    }

    //every 100 ms this method will be called to draw the snake body
    @Override
    public void actionPerformed(ActionEvent e) {
        //the ordrer of these two methods is important
        moveFunction();
        repaint();
        if(gameOver){
            velocityX = 0;
            velocityY = 0;
            JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score);
            //reset the game
            snakeHead.x = 5;
            snakeHead.y = 5;
            snakeBody.clear();
            score = 0;
            gameOver = false;
       } 
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        if(key == KeyEvent.VK_UP && velocityY != 1){
            velocityX = 0;
            velocityY = -1;
        }
        else if(key == KeyEvent.VK_DOWN && velocityY != -1){
            velocityX = 0;
            velocityY = 1;
        }
        else if(key == KeyEvent.VK_LEFT && velocityX != 1){
            velocityX = -1;
            velocityY = 0;
        }
        else if(key == KeyEvent.VK_RIGHT && velocityX != -1){
            velocityX = 1;
            velocityY = 0;
        }
    }




    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

}

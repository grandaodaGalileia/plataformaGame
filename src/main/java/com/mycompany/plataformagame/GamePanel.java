
package com.mycompany.plataformagame;
import GameStates.Playing;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import static java.time.Clock.system;
//import static java.time.InstantSource.system;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

import static com.mycompany.plataformagame.Game.GAME_WIDHT;
import com.mycompany.plataformagame.Imputs.MouseInput;
import com.mycompany.plataformagame.Imputs.TecladoInput;
import static utilz.Constants.Directions.*;
import static utilz.Constants.PlayerConstants.*;
import static com.mycompany.plataformagame.Game.GAME_HEIGHT;

public class GamePanel extends JPanel{
    
    private MouseInput mouseInput;
    private Game game;
    public GamePanel(Game game){
        
        mouseInput = new MouseInput(this);
        
        this.game = game;
        
        setPanelSize();
        addKeyListener(new TecladoInput(this));
        addMouseListener(mouseInput);
        addMouseMotionListener(mouseInput);//faz o movimento do mouse aparecer no Jpanel
        requestFocusInWindow();  //solicita que o código se concentre na tela
    }
    
    private void setPanelSize() {
        Dimension size = new Dimension(GAME_WIDHT, GAME_HEIGHT);
        setPreferredSize(size);
        System.out.println("Size: " + GAME_WIDHT + " : " + GAME_HEIGHT);
    }
    
        
    public void updateGame(){

    }
    
    public void paintComponent(Graphics g){ //comando que permite desenhar no JPanel
        super.paintComponent(g);
        game.render(g);
    }
    
    public Game getGame(){
    return game;
    }
    
}



package com.mycompany.plataformagame;
import java.awt.event.WindowEvent;
import java.awt.event.WindowFocusListener;
import javax.swing.JFrame;

public class GameJanela {
    
    private JFrame jframe;
    public GameJanela(GamePanel gamePanel){
        
       jframe = new JFrame();
       jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //encerrar o programa ao fechar
       jframe.add(gamePanel); //adicional o Jpanel ao Jframe
       jframe.setResizable(false); //comando para nao deixar redimensionar o JFrame
       jframe.pack(); //Serve para fitar o tamanho escolhido pelo JPanel
       jframe.setLocationRelativeTo(null); //iniciando o jogo no centro
       jframe.setVisible(true); //iniciando a imagem do jogo
       jframe.addWindowFocusListener(new WindowFocusListener() {
           
           @Override
           public void windowLostFocus(WindowEvent e){ //Comando para detectar quando a tela é minimizada
                gamePanel.getGame().windowFocusLost();
           }

           @Override
           public void windowGainedFocus(WindowEvent e) { //Comando para detectar quando a tela está como plano principal
               
           }
           
       });
    }
    
}

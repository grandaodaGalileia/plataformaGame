
package telasJogo;
import com.mycompany.plataformagame.Game;
import static com.mycompany.plataformagame.Game.GAME_HEIGHT;
import static com.mycompany.plataformagame.Game.GAME_WIDHT;
import com.mycompany.plataformagame.GameJanela;
import com.mycompany.plataformagame.GamePanel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TelaCarregamento extends javax.swing.JFrame implements Runnable{
    
    
    
    public TelaCarregamento() {
        initComponents();
        
//        setPanelSize();
        pack(); // Ajusta o tamanho da janela com base nos componentes
        setVisible(true); // Garante que a janela seja exibida corretamente
        revalidate(); // Atualiza o layout
        repaint(); // Redesenha a janela para garantir que a interface gráfica apareça corretamente
        setLocationRelativeTo(null);
        
        Thread t = new Thread(this);
        t.start();
    }
    
//    private void setPanelSize() {
//        Dimension size = new Dimension(GAME_WIDHT, GAME_HEIGHT);
//        setPreferredSize(size);
//        System.out.println("Size: " + GAME_WIDHT + " : " + GAME_HEIGHT);
//    }
    
    private String palavra = "Carregando...";
    private int index = 0;
    
    public void run() {
            Timer timer = new Timer(300, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (index <= palavra.length()) {
                    jLabel12.setText(palavra.substring(0, index));
                    index++;
                } else {
                    ((Timer) e.getSource()).stop();
                }
            }
        });
            
            timer.start();

        for (int i = 1; i <= 100; i++) {
            try {
                Thread.sleep(30);
            } catch (Exception e) {
                e.printStackTrace();
            }
//            count.setText(i + "%");
            progress.setValue(i);
        }
        dispose();  // Fecha a janela quando a barra chegar em 100%
        new Game();
        
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel12 = new javax.swing.JLabel();
        count = new javax.swing.JLabel();
        progress = new javax.swing.JProgressBar();
        jLabel1 = new javax.swing.JLabel();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 90)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Carregando...");
        add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 40, 620, 140));
        add(count, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 760, 440, 30));
        add(progress, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 750, 490, 46));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\Douglas\\Documents\\NetBeansProjects\\plataformaGame1.9\\plataformaGame\\src\\main\\resources\\tela-carregamento-gif.gif")); // NOI18N
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1640, -1));
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel count;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JProgressBar progress;
    // End of variables declaration//GEN-END:variables
}

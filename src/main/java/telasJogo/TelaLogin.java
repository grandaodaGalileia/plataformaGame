
package telasJogo;
import static com.mycompany.plataformagame.Game.GAME_HEIGHT;
import static com.mycompany.plataformagame.Game.GAME_WIDHT;
import conecta.conectar;
import java.awt.Dimension;
import java.sql.Connection;
import javax.swing.JTextField;

public class TelaLogin extends javax.swing.JFrame {

    String logs, pass;
    public TelaLogin() {
        initComponents();
//        setPanelSize();
        setLocationRelativeTo(null);
        this.logs = login.getText();
        this.pass = pas.getText();
    }
    
//    private void setPanelSize() {
//        Dimension size = new Dimension(GAME_WIDHT, GAME_HEIGHT);
//        setPreferredSize(size);
//        System.out.println("Size: " + GAME_WIDHT + " : " + GAME_HEIGHT);
//    }
    
    public JTextField getLogin() {
        return login;
    }

    public void setLogin(JTextField login) {
        this.login = login;
    }

    public JTextField getPas() {
        return pas;
    }

    public void setPas(JTextField pas) {
        this.pas = pas;
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        login = new javax.swing.JTextField();
        pas = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        Cad = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        login.setText("Login");
        login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginActionPerformed(evt);
            }
        });
        getContentPane().add(login, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 190, 780, 60));

        pas.setText("Senha");
        getContentPane().add(pas, new org.netbeans.lib.awtextra.AbsoluteConstraints(460, 260, 780, 70));

        jButton1.setText("Login");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 370, 330, 70));

        Cad.setText("Cadastre-se");
        Cad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CadActionPerformed(evt);
            }
        });
        getContentPane().add(Cad, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 370, 330, 70));

        jLabel2.setIcon(new javax.swing.ImageIcon("C:\\Users\\Douglas\\Documents\\NetBeansProjects\\plataformaGame1.9\\plataformaGame\\src\\main\\resources\\tela-login-template-2.gif")); // NOI18N
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 890));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void loginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_loginActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        this.logs = login.getText();
        this.pass = pas.getText();
        conectar obj = new conectar();
        Connection conexao = obj.connectionMySql();
        boolean z = obj.BuscaLogin(logs, pass);

        obj.closeConnectionMySQL(conexao);

        dispose();  // Fecha a janela quando a barra chegar em 100%
        new TelaCarregamento().setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void CadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CadActionPerformed
        this.logs = login.getText();
        this.pass = pas.getText();
        conectar obj = new conectar();
        Connection conexao = obj.connectionMySql();
        obj.Cadastro(logs,pass);
        obj.closeConnectionMySQL(conexao);

    }//GEN-LAST:event_CadActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(TelaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(TelaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(TelaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(TelaLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new TelaLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Cad;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JTextField login;
    private javax.swing.JTextField pas;
    // End of variables declaration//GEN-END:variables
}

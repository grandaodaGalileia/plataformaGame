package GameStates;
import com.mycompany.plataformagame.Game;
import conecta.Estatisticas;
import conecta.conectar;
import java.awt.Graphics;

public class SoulCounter {
    private int soulCount = 0;
    private int totalSouls;
    private int currentSouls;
    private Game game;
    private Playing playing;
    private conectar dbConexao;
    private Estatisticas estatisticas;
    
    public SoulCounter(Estatisticas estatisticas, Game game) {
        this.totalSouls = 0;
        this.currentSouls = 0;
        this.game = game;
        this.estatisticas = estatisticas;
        this.dbConexao = game.getDbConexao();
    }
    
    public void addSouls(int souls) {
        totalSouls += souls;
        incrementCurrentSouls(souls);
        this.estatisticas = dbConexao.obterEstatisticas(game.getUsuarioId());
    if (estatisticas != null) {
        estatisticas.setAlmasColetadas(estatisticas.getAlmasColetadas() + souls);
        dbConexao.atualizarEstatisticas();
    }
    }

    private void incrementCurrentSouls(int souls) {
        new Thread(() -> {
            for (int i = 0; i < souls; i++) {
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                currentSouls++;
            }
        }).start();
    }
    
    public void decrementToZero() {
        new Thread(() -> {
            while (currentSouls > 0) {
                try {
                    Thread.sleep(300);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                if (currentSouls > 0) {
                    currentSouls--;
                }
            }
        }).start();
    }
    
    public void draw(Graphics g, int x, int y) {
        g.drawString("" + soulCount, x, y);
    }
    
    public void increment(int amount) {
        soulCount += amount;
        System.out.println("Almas coletadas: " + amount);
    }

    public int getCurrentSouls() {
        return currentSouls;
    }

    public void resetSouls() {
        totalSouls = 0;
        currentSouls = 0;
    }
}

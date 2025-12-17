package Entidades;

import Audio.AudioPlayer;
import GameStates.Playing;
import Levels.Level;
import com.mycompany.plataformagame.Game;
import conecta.Estatisticas;
import conecta.conectar;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import utilz.LoadSave;
import static utilz.Constants.EnemyConstants.*;

public class EnemyManager {

    private Playing playing;
    private Game game;
    private conectar dbConexao;
    private Estatisticas estatisticas;
    private Enemy enemy;
    private BufferedImage[][] DarkShooterArray;
    private ArrayList<DarkShooter> DarkShooters = new ArrayList<>();
    private BufferedImage[][] CagedShockerArray;
    private ArrayList<CagedShocker> CagedShockers = new ArrayList<>();
    private BufferedImage[][] DarkWardenArray;
    private ArrayList<DarkWarden> DarkWardens = new ArrayList<>();
    private int soulCounter = 0;
    private int danoCausado;

    public EnemyManager(Playing playing, Estatisticas estatisticas, Game game) {
        this.playing = playing;
        this.game = game;
        this.estatisticas = estatisticas;
        this.dbConexao = game.getDbConexao();
        loadEnemyimgs();
    }

    public void loadEnemies(Level level) {
        DarkShooters = level.getDarkShooters();
        CagedShockers = level.getCagedShockers();
        DarkWardens = level.getDarkWardens();
    }

    public void update(int[][] lvlData, Player player, int levelIndex) {
        for (DarkShooter d : DarkShooters) {
            if (d.isActive()) {
                d.update(lvlData, playing, levelIndex);
            }
        }
        for (CagedShocker c : CagedShockers) {
            if (c.isActive()) {
                c.update(lvlData, playing, levelIndex);
            }
        }
        for (DarkWarden w : DarkWardens) {
            if (w.isActive()) {
                w.update(lvlData, playing, levelIndex);
            }
        }
        checkPlayerHitByEnemy(player);
    }

    public void checkPlayerHitByEnemy(Player player) {
        for (DarkShooter d : DarkShooters) {
            if (d.isActive() && d.isHitboxActive() && d.getHitbox().intersects(player.getHitbox())) {
                player.changeHealth(-GetEnemyDmg(DARK_SHOOTER), d);
                break;
            }
        }

        for (CagedShocker c : CagedShockers) {
            if (c.isActive() && c.isHitboxActive() && c.getHitbox().intersects(player.getHitbox())) {
                player.changeHealth(-GetEnemyDmg(CAGED_SHOCKER), c);
                break;
            }
        }

        for (DarkWarden w : DarkWardens) {
            if (w.isActive() && w.isHitboxActive() && w.getHitbox().intersects(player.getHitbox())) {
                player.changeHealth(-GetEnemyDmg(DARK_WARDEN), w);
                break;
            }
        }
    }

    public void draw(Graphics g, int xLvlOffset, int YlvlOffset) {
        drawShooters(g, xLvlOffset, YlvlOffset);
        drawCagedShocker(g, xLvlOffset, YlvlOffset);
        drawDarkWarden(g, xLvlOffset, YlvlOffset);
    }

    private void drawShooters(Graphics g, int xLvlOffset, int YlvlOffset) {
        for (DarkShooter d : DarkShooters) {
            if (d.isActive()) {
                g.drawImage(DarkShooterArray[d.getEnemyState()][d.getAniIndex()], (int) d.getHitbox().x - xLvlOffset - DARK_SHOOTER_DRAWOFFSET_X + d.flipX(), ((int) d.getHitbox().y + (int) d.getPushDrawOffset() - YlvlOffset) - DARK_SHOOTER_DRAWOFFSET_Y, DARK_SHOOTER_WIDTH * d.flipW(), DARK_SHOOTER_HEIGHT, null);
                d.drawAttackBox(g, xLvlOffset, YlvlOffset);
                d.drawHitbox(g, xLvlOffset, YlvlOffset);
            }
        }

    }

    private void drawCagedShocker(Graphics g, int xLvlOffset, int YlvlOffset) {
        for (CagedShocker c : CagedShockers) {
            if (c.isActive()) {
                g.drawImage(CagedShockerArray[c.getEnemyState()][c.getAniIndex()], (int) c.getHitbox().x - xLvlOffset - CAGED_SHOCKER_DRAWOFFSET_X + c.flipX(), ((int) c.getHitbox().y + (int) c.getPushDrawOffset() - YlvlOffset) - CAGED_SHOCKER_DRAWOFFSET_Y - 18, CAGED_SHOCKER_WIDTH * c.flipW(), CAGED_SHOCKER_HEIGHT, null);
//                c.drawAttackBox(g, xLvlOffset, YlvlOffset);
//                c.drawHitbox(g, xLvlOffset, YlvlOffset);
            }
        }
    }

    private void drawDarkWarden(Graphics g, int xLvlOffset, int YlvlOffset) {
        for (DarkWarden w : DarkWardens) {
            if (w.isActive()) {
                g.drawImage(DarkWardenArray[w.getEnemyState()][w.getAniIndex()], (int) w.getHitbox().x - xLvlOffset - DARK_WARDEN_DRAWOFFSET_X + w.flipX(), ((int) w.getHitbox().y + (int) w.getPushDrawOffset() - YlvlOffset) - DARK_WARDEN_DRAWOFFSET_Y, DARK_WARDEN_WIDTH * w.flipW(), DARK_WARDEN_HEIGHT, null);
                w.drawAttackBox(g, xLvlOffset, YlvlOffset);
                w.drawHitbox(g, xLvlOffset, YlvlOffset);
            }
        }

    }

    private void checkEnemyHit(ArrayList<? extends Enemy> enemies, Rectangle2D.Float attackBox, int damage, int enemyType) {
        for (Enemy e : enemies) {
            if (e.currentHealth > 0 && e.isActive() && attackBox.intersects(e.getHitbox())) {
                e.hurt(damage);
                danoCausado = danoCausado + damage;
                System.out.println("Dano causado: "+damage);
                switch (enemyType) {
                    case DARK_SHOOTER:
                        playing.getGame().getAudioPlayer().playShooterDmgSound();
                        break;
                    case CAGED_SHOCKER:
                        playing.getGame().getAudioPlayer().playEffect(AudioPlayer.CAGED_HIT_01);
                        break;
                    case DARK_WARDEN:
                        playing.getGame().getAudioPlayer().playEffect(AudioPlayer.WARDEN_HIT_01);
                        break;
                }

                if (e.currentHealth <= 0) {
                    playing.getGame().getAudioPlayer().playEffect(AudioPlayer.ENEMY_DEATH);
                    this.estatisticas = dbConexao.obterEstatisticas(game.getUsuarioId());
                    if (estatisticas != null) {
                        estatisticas.incrementarInimigosAbatidos();
                        dbConexao.atualizarEstatisticas(); // Atualiza no banco
                    }
                    incrementSoulCounter(enemyType); // Incrementa o contador de almas
                }
                return;
            }
        }
    }

    public void checkEnemyHit(Rectangle2D.Float attackBox, int enemyType) {
        danoCausado = 0; // Reinicia o dano causado nesse ciclo
    checkEnemyHit(DarkShooters, attackBox, 10, DARK_SHOOTER);
    checkEnemyHit(CagedShockers, attackBox, 10, CAGED_SHOCKER);
    checkEnemyHit(DarkWardens, attackBox, 10, DARK_WARDEN);

    // Atualiza estatísticas somente após processar todos os inimigos
    if (danoCausado > 0) {
        estatisticas = dbConexao.obterEstatisticas(game.getUsuarioId());
        estatisticas.setDanoCausado(estatisticas.getDanoCausado() + danoCausado);
        dbConexao.atualizarEstatisticas();
    }
    }

    private void loadEnemyimgs() {
        DarkShooterArray = new BufferedImage[6][11];
        BufferedImage temp = LoadSave.GetSpriteAtlas(LoadSave.SHOOTER_SPRITE);
        for (int j = 0; j < DarkShooterArray.length; j++) {
            for (int i = 0; i < DarkShooterArray[j].length; i++) {
                DarkShooterArray[j][i] = temp.getSubimage(i * DARK_SHOOTER_WIDTH_DEFAULT, j * DARK_SHOOTER_HEIGHT_DEFAULT, DARK_SHOOTER_WIDTH_DEFAULT, DARK_SHOOTER_HEIGHT_DEFAULT);
            }
        }
        CagedShockerArray = new BufferedImage[5][24];
        BufferedImage temp1 = LoadSave.GetSpriteAtlas(LoadSave.CAGED_SHOCKER_SPRITE);
        for (int j = 0; j < CagedShockerArray.length; j++) {
            for (int i = 0; i < CagedShockerArray[j].length; i++) {
                CagedShockerArray[j][i] = temp1.getSubimage(i * CAGED_SHOCKER_WIDTH_DEFAULT, j * CAGED_SHOCKER_HEIGHT_DEFAULT, CAGED_SHOCKER_WIDTH_DEFAULT, CAGED_SHOCKER_HEIGHT_DEFAULT);
            }
        }
        DarkWardenArray = new BufferedImage[5][16];
        BufferedImage temp2 = LoadSave.GetSpriteAtlas(LoadSave.DARK_WARDEN_SPRITE);
        for (int j = 0; j < DarkWardenArray.length; j++) {
            for (int i = 0; i < DarkWardenArray[j].length; i++) {
                DarkWardenArray[j][i] = temp2.getSubimage(i * DARK_WARDEN_WIDTH_DEFAULT, j * DARK_WARDEN_HEIGHT_DEFAULT, DARK_WARDEN_WIDTH_DEFAULT, DARK_WARDEN_HEIGHT_DEFAULT);
            }
        }
    }

    public void resetAllEnemies() {
        for (DarkShooter d : DarkShooters) {
            d.resetEnemy();
        }
        for (CagedShocker c : CagedShockers) {
            c.resetEnemy();
        }
        for (DarkWarden w : DarkWardens) {
            w.resetEnemy();
        }
    }

    public void resetSoulCounter() {
        soulCounter = 0;
    }

    public int getSoulCounter() {
        return soulCounter;
    }

    public void incrementSoulCounter(int enemyType) {
        switch (enemyType) {
            case DARK_SHOOTER:
                soulCounter += 10;
                break;
            case CAGED_SHOCKER:
                soulCounter += 18;
                break;
            case DARK_WARDEN:
                soulCounter += 25;
                break;
        }
    }

}

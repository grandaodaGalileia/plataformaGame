package Entidades;

import Audio.AudioPlayer;
import GameStates.Playing;
import GameStates.SoulCounter;
import com.mycompany.plataformagame.Game;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import static utilz.Constants.EnemyConstants.*;
import static utilz.HelpMetodo.CanMoveHere;
import static utilz.Constants.Directions.*;

public class DarkShooter extends Enemy {

    private Rectangle2D.Float attackBox;
    private int attackBoxOffsetX;
    private Playing playing;

    public DarkShooter(float x, float y) {
        super(x, y, DARK_SHOOTER_WIDTH, DARK_SHOOTER_HEIGHT, DARK_SHOOTER); // Passa 'playing' para o super
        initHitbox(x, y, (int) (18 * Game.SCALE), (int) (24 * Game.SCALE));
        initAttackBox();
    }

    private void initAttackBox() {
        attackBox = new Rectangle2D.Float(x, y, (int) (70 * Game.SCALE), (int) (15 * Game.SCALE));
    }

    public void update(int[][] lvlData, Playing playing, int levelIndex) {
        updateBehavior(lvlData, playing, levelIndex);
        updateAnimationTick();
        updateAttackBox();
        updatePushBackDrawOffset();
    }

    private void updateAttackBox() { //metodo que faz com que a hitbox acompanhe o jogador quando ele virar para esquerda ou para a direita
        if (walkDir == RIGHT) {
            attackBox.x = hitbox.x + hitbox.width + (int) (Game.SCALE * 1);
        } else if (walkDir == LEFT) {
            attackBox.x = hitbox.x - hitbox.width - (int) (Game.SCALE * 45);
        }
        attackBox.y = hitbox.y;
    }

    private void updateBehavior(int[][] lvlData, Playing playing, int levelIndex) {
        if (firstUpdate) {
            firstUpdateCheck(lvlData, levelIndex);
        }
        if (noAr) {
            inAirChecks(lvlData, playing, levelIndex);
        } else {

            switch (enemyState) {
                case IDLE:
                    newState(RUN); // caso o personagem esteja em IDLE, começa a correr
                    break;
                case RUN:
                    if (canSeePlayer(lvlData, playing.getPlayer(), levelIndex)) {
                        turnTowardsPlayer(playing.getPlayer());
                        if (isPlayerCloseForAttack(playing.getPlayer())) {
                            newState(SHOOT);
                        }
                    }
                    move(lvlData, levelIndex);
                    break;
                case GETTING_HIT:
                    if (aniIndex <= GetSpriteAmount(enemyType, enemyState) - 1) {
                        pushBack(pushBackDir, lvlData, 2f, levelIndex);
                    }
                    updatePushBackDrawOffset();
//                applyKnockback(lvlData); // empurrão no estado GETTING_HIT
                    break;
                case SHOOT:
                    if (aniIndex == 0) {
                        attackChecked2 = false; // Reseta para permitir novo ataque
                        missShooterSound = false; // Reseta para permitir novo som de erro
                    }

                    // Verificar o hitbox no frame 3 e aplicar o dano
                    if (aniIndex == 3 && !attackChecked2) {
                        if (checkEnemyHit(attackBox, playing.getPlayer())) {
                            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.SHOOTER_ATTACK); // Toca som de ataque
                            attackChecked2 = true; // Marca que o ataque foi realizado
                        } else if (!missShooterSound) { // Apenas toca som de erro uma vez
                            missShooterSound = true; // Marca que o som de erro já foi tocado
                            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.SHOOTER_MISS_ATTACK); // Toca som de erro
                        }
                    }
                    break;

            }
        }
    }
    
    public void playDamageSound() {
        playing.getGame().getAudioPlayer().playShooterDmgSound();
    }

    public void drawAttackBox(Graphics g, int xLvlOffset, int YlvlOffset) {
        g.setColor(Color.red);
        g.drawRect((int) attackBox.x - xLvlOffset, (int) attackBox.y - YlvlOffset, (int) attackBox.width, (int) attackBox.height);
    }

    public int flipX() {
        if (walkDir == RIGHT) {
            return 0;
        } else {
            return 100;
        }
    }

    public int flipW() {
        if (walkDir == RIGHT) {
            width = -290;
        } else {
            return -1;
        }
        return 1;
    }
}

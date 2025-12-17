package Entidades;

import GameStates.Playing;
import GameStates.SoulCounter;
import com.mycompany.plataformagame.Game;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import static utilz.Constants.EnemyConstants.*;
import static utilz.Constants.Directions.*;
import static utilz.HelpMetodo.CanMoveHere;

public class DarkWarden extends Enemy {

    private Rectangle2D.Float attackBox;
    private int attackBoxOffsetX;
    private Playing playing;
    
    public DarkWarden(float x, float y) {
        super(x, y, DARK_WARDEN_WIDTH, DARK_WARDEN_HEIGHT, DARK_WARDEN);
        initHitbox(x, y - (DARK_WARDEN_HEIGHT - Game.TILES_SIZE), (int) (11 * Game.SCALE), (int) (27 * Game.SCALE));
        initAttackBox();
        
    }

    private void initAttackBox() {
        attackBox = new Rectangle2D.Float(x, y, (int) (50 * Game.SCALE), (int) (25 * Game.SCALE));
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
            attackBox.x = hitbox.x - hitbox.width - (int) (Game.SCALE * 40);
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
                case WARDEN_IDLE:
                    newState(WARDEN_RUNNING); // caso o personagem esteja em IDLE, começa a correr
                    break;
                case WARDEN_RUNNING:
                    if (canSeePlayer(lvlData, playing.getPlayer(), levelIndex)) {
                        turnTowardsPlayer(playing.getPlayer());
                        if (isPlayerCloseForAttack(playing.getPlayer())) {
                            newState(WARDEN_ATTACK);
                        }
                    }
                    move(lvlData, levelIndex);
                    break;
                case WARDEN_ATTACK:
                    // Resetar o ataque no início da animação
                    if (aniIndex == 0) {
                        attackChecked = false; // Reseta o flag no início da animação
                    }

                    // Verificar o hitbox no frame 7 e aplicar o dano
                    if (aniIndex == 9 && !attackChecked) {
                        if (checkEnemyHit(attackBox, playing.getPlayer())) {
                            attackChecked = true; // Marca como checado após o hit no frame 7
                        }
                    }
                    break;

                case WARDEN_HIT:
                    if (aniIndex <= GetSpriteAmount(enemyType, enemyState) - 2) {
                        pushBack(pushBackDir, lvlData, 2f, levelIndex);
                    }
                    updatePushBackDrawOffset();
            }
        }
    }

//    private void applyKnockback(int[][] lvlData) {
//        float knockbackSpeed = 0.4f * Game.SCALE; // ajuste o valor conforme necessário
//        if (walkDir == LEFT) {
//            if (CanMoveHere(hitbox.x + knockbackSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData)) {
//                hitbox.x += knockbackSpeed;
//            }
//        } else if (walkDir == RIGHT) {
//            if (CanMoveHere(hitbox.x - knockbackSpeed, hitbox.y, hitbox.width, hitbox.height, lvlData)) {
//                hitbox.x -= knockbackSpeed;
//            }
//        }
//    }

    public void drawAttackBox(Graphics g, int xLvlOffset, int YlvlOffset) {
        g.setColor(Color.red);
        g.drawRect((int) attackBox.x - xLvlOffset, (int) attackBox.y - YlvlOffset, (int) attackBox.width, (int) attackBox.height);
    }

    public int flipX() {
        if (walkDir == RIGHT) {
            return 0;
        } else {
            return 160;
        }
    }

    public int flipW() {
        if (walkDir == RIGHT) {
            width = -320;
        } else {
            return -1;
        }
        return 1;
    }
}

package Entidades;

import Audio.AudioPlayer;
import GameStates.Playing;
import GameStates.SoulCounter;
import com.mycompany.plataformagame.Game;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;
import static utilz.Constants.EnemyConstants.*;
import static utilz.Constants.Directions.*;
import static utilz.Constants.EnemyConstants.CAGED_HIT;
import static utilz.Constants.EnemyConstants.CAGED_IDLE;
import static utilz.Constants.EnemyConstants.CAGED_RUNNING;
import static utilz.Constants.EnemyConstants.CAGED_ATTACK;
import static utilz.HelpMetodo.CanMoveHere;

public class CagedShocker extends Enemy {

    private Rectangle2D.Float attackBox;
    private int attackBoxOffsetX;
    private Playing playing;

    public CagedShocker(float x, float y) {
        super(x, y, CAGED_SHOCKER_WIDTH, CAGED_SHOCKER_HEIGHT, CAGED_SHOCKER);
        initHitbox(x, y - (CAGED_SHOCKER_HEIGHT - Game.TILES_SIZE), (int) (9 * Game.SCALE), (int) (30 * Game.SCALE));
        initAttackBox();
    }

    private void initAttackBox() {
        attackBox = new Rectangle2D.Float(x, y, (int) (60 * Game.SCALE), (int) (18 * Game.SCALE));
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
            attackBox.x = hitbox.x - hitbox.width - (int) (Game.SCALE * 50);
        }
        attackBox.y = hitbox.y + 30;
    }

    private void updateBehavior(int[][] lvlData, Playing playing, int levelIndex) {
        if (firstUpdate) {
            firstUpdateCheck(lvlData, levelIndex);
        }
        if (noAr) {
            inAirChecks(lvlData, playing, levelIndex);
        } else {
            switch (enemyState) {
                case CAGED_IDLE:
                    newState(CAGED_RUNNING); // caso o personagem esteja em IDLE, começa a correr
                    break;
                case CAGED_RUNNING:
                    if (canSeePlayer(lvlData, playing.getPlayer(), levelIndex)) {
                        turnTowardsPlayer(playing.getPlayer());
                        if (isPlayerCloseForAttack(playing.getPlayer())) {
                            newState(CAGED_ATTACK);
                        }
                    }
                    move(lvlData, levelIndex);
                    break;
                case CAGED_ATTACK:
                    // Resetar o ataque no início da animação
                    if (aniIndex == 0) {
                        attackChecked = false; // Reseta o flag no início da animação
                        missSoundPlayed = false;
                        missSoundPlayed2 = false;
                    }

                    // Verificar o hitbox no frame 7 e aplicar o dano
                    if (aniIndex == 7 && !attackChecked) {
                        if (checkEnemyHit(attackBox, playing.getPlayer())) {
                            attackChecked = true; // Confirma o hit e toca o som de ataque
                            playing.getGame().getAudioPlayer().playCagedAttackSound();
                        } else if (!missSoundPlayed) {
                            missSoundPlayed = true; // Toca o som de erro de ataque se não houve acerto
                            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.CAGED_MISS_ATK1);
                        }
                    }
                    if (aniIndex == 12 && !missSoundPlayed2 && !attackChecked) {
                            missSoundPlayed2 = true; // Toca o som de erro de ataque se não houve acerto
                            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.CAGED_MISS_ATK2);
                        }
                    // Verificar o hitbox no frame 12 e aplicar o dano (caso não tenha sido checado no frame 7)
                    if (aniIndex == 12 && attackChecked) {
                        if (checkEnemyHit(attackBox, playing.getPlayer())) {
                            attackChecked = false; // Confirma o hit e toca o som de ataque
                            playing.getGame().getAudioPlayer().playCagedAttackSound();
                        } if (!missSoundPlayed2) {
                            missSoundPlayed2 = true; // Toca o som de erro de ataque se não houve acerto
                            playing.getGame().getAudioPlayer().playEffect(AudioPlayer.CAGED_MISS_ATK2);
                        }
                    }

                    break;

                case CAGED_HIT:
                    if (aniIndex <= GetSpriteAmount(enemyType, enemyState) - 1) {
                        pushBack(pushBackDir, lvlData, 2f, levelIndex);
                    }
                    updatePushBackDrawOffset();
//                    applyKnockback(lvlData); // empurrão no estado GETTING_HIT
                    break;
            }
        }
    }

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

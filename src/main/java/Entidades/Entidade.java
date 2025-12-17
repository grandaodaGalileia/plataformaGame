
package Entidades;
import GameStates.Playing;
import com.mycompany.plataformagame.Game;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import static utilz.Constants.Directions.DOWN;
import static utilz.Constants.Directions.LEFT;
import static utilz.Constants.Directions.RIGHT;
import static utilz.Constants.Directions.UP;
import static utilz.HelpMetodo.CanMoveHere;
import static utilz.Constants.EnemyConstants.*;
import static utilz.HelpMetodo.*;

    public abstract class Entidade{
            
            protected float x,y;
            protected int width, height;  //definindo o tamanho das entidades na escala da tela
            protected float airSpeed;
            protected boolean noAr = true;
            protected int pushBackDir;
            protected float pushDrawOffset;
            protected int pushBackOffsetDir = UP;
            protected float walkSpeed;
            protected int aniTick, aniIndex;
            protected int state;
            protected int maxHealth;
            protected int currentHealth;
            protected Player player;

            protected Rectangle2D.Float hitbox; //criando o retangulo da hitbox
            
            public Entidade(float x, float y, int width, int height){ //defini as predefinições das entidades, seja inimigos, npc, ou outro artificio do jogo
                this.x = x;
                this.y = y;
                this.width = width;
                this.height = height;
            }
            
            protected void updatePushBackDrawOffset() {
		float speed = 0.95f;
                float speedDown = 0.95f;
		float limit = -30f;

		if (pushBackOffsetDir == UP) {
			pushDrawOffset -= speed;
			if (pushDrawOffset <= limit)
				pushBackOffsetDir = DOWN;
		} else {
			pushDrawOffset += speedDown;
			if (pushDrawOffset >= 0)
				pushDrawOffset = 0;
		}
	}
            
            protected void pushBack(int pushBackDir, int[][] lvlData, float speedMulti, int levelIndex) {
		float xSpeed;
		if (pushBackDir == RIGHT){
			xSpeed = +walkSpeed;
                        pushBackOffsetDir = UP;
                }
                else {
			xSpeed = -walkSpeed;
                        pushBackOffsetDir = UP;
                }

		if (CanMoveHere(hitbox.x + xSpeed * speedMulti, hitbox.y, hitbox.width, hitbox.height, lvlData, levelIndex))
			hitbox.x += xSpeed * speedMulti;
                    
	}

            
            protected void drawHitbox(Graphics g, int xLvlOffset, int yLvlOffset){
                //Debugar a hitbox
                g.setColor(Color.PINK);
                g.drawRect((int)hitbox.x - xLvlOffset, (int)hitbox.y - yLvlOffset, (int)hitbox.width, (int)hitbox.height); //defini o tamanho da hitbox baseado nas predefinições de escala
            }
            
    protected void initHitbox(float x, float y, int width, int height) {
        hitbox = new Rectangle2D.Float(x, y, width, height);     //cria a hitbox como um Retângulo 
    }
//    public void updateHitbox(){ //Atualiza a posição da hitbox na tela
//        hitbox.x = (int)x;
//        hitbox.y = (int)y;
//        }

        
        
    public Rectangle2D.Float getHitbox(){
        return hitbox;
    }
    public int getCurrentHealth(){
        return currentHealth;
    }
    
    public int getState(){
        return state;
    }
    
    public int getAniIndex(){
        return aniIndex;
    }
    
    protected void newState(int state){
        this.state = state;
        aniTick = 0;
        aniIndex = 0;
    }
    }

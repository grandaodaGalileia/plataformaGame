
package Environment;

import com.mycompany.plataformagame.Game;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.geom.Rectangle2D;

public class GameEnvironmentObject {
    protected int x,y, environmentType;
    protected Rectangle2D.Float hitbox;
    protected boolean doAnimation, active = true;
    protected int aniTick, aniIndex;
    protected int xDrawOffset, yDrawOffset;
    
    public GameEnvironmentObject(int x, int y, int environmentType){
       this.x = x;
       this.y = y;
       this.environmentType = environmentType;
    }
    
//    protected void updateAnimationTick(){
//    aniTick++;
//    if(aniTick >= ANI_SPEED){
//        aniTick = 0;
//        aniIndex++;
//        if(aniIndex >= GetSpriteAmount(environmentType)){
//            aniIndex = 0;
//            doAnimation  = true;
//            }
//        }
//    }
    
    public void reset(){
        aniIndex = 0;
        aniTick = 0;
        active = true;
        
        doAnimation = true;
    }
    
    
    protected void initHitbox(int width, int height){
        hitbox = new Rectangle2D.Float(x,y,(int)(width * Game.SCALE), (int)(height * Game.SCALE));
    }
    
    public void drawHitbox(Graphics g, int xLvlOffset, int YLvlOffset){
    g.setColor(Color.PINK);
    g.drawRect((int)hitbox.x - xLvlOffset, (int)hitbox.y - YLvlOffset, (int)hitbox.width, (int)hitbox.height);
    }
    
    public int getEnvironmentType(){
        return environmentType;
    }
    public Rectangle2D.Float getHitbox() {
        return hitbox;
    }

    public boolean isActive() {
        return active;
    }
    
    public void setActive(boolean active) { //quando um item é destruido, nao é desativado nessa classe, mas atraves desse método mas chamado na classe ObjectManager
        this.active = active;
    }

    public int getxDrawOffset() {
        return xDrawOffset;
    }

    public int getyDrawOffset() {
        return yDrawOffset;
    }  
    
    public int getAniIndex(){ //metodo para pegar o index da animação porque o objeto não está sendo desenhado nessa classe
        return aniIndex;
    }
}


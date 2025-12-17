
package objects;

import com.mycompany.plataformagame.Game;

public class Spike extends GameObject{

    public Spike(int x, int y, int objType) {
        super(x, y, objType);
        doAnimation = true; //sempre animando enquanto active = true;
        initHitbox(31, 11);
        xDrawOffset = (int)(1 * Game.SCALE);
        yDrawOffset = (int)(5 * Game.SCALE);
        
        hitbox.y += yDrawOffset + (int)(Game.SCALE * 16); //o numero 16 vem da diferença de altura da sprite menos a altura do bloco que é 32px
        hitbox.x += xDrawOffset / 2;
    }
    
    public void update(){
    updateAnimationTick();
    }
    
}

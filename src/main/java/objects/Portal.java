
package objects;

import com.mycompany.plataformagame.Game;
import java.awt.Color;
import java.awt.Graphics;

public class Portal extends GameObject{

    public Portal(int x, int y, int objType) {
        super(x, y, objType);
        
        doAnimation = true; //sempre animando enquanto active = true;
        
        initHitbox(28, 41);
        xDrawOffset = (int)(0 * Game.SCALE);
        yDrawOffset = (int)(3 * Game.SCALE);
        
        hitbox.y += yDrawOffset + (int)(Game.SCALE * -9); //o numero 16 vem da diferença de altura da sprite menos a altura do bloco que é 32px
        hitbox.x += xDrawOffset / 2;
        
        
    }
    
    public void update(){
    updateAnimationTick();
    }
    
}

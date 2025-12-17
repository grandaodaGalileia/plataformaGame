
package objects;

import com.mycompany.plataformagame.Game;

public class SpikeEjector extends GameObject{

    public SpikeEjector(int x, int y, int objType) {
        super(x, y, objType);
        initHitbox(6,27);
        xDrawOffset = (int)(9 * Game.SCALE);
        yDrawOffset = (int)(7 * Game.SCALE);
        
        hitbox.y -= yDrawOffset - (int)(Game.SCALE * 6);
        hitbox.x += xDrawOffset / 2;
    }
    
    public void update(){
    updateAnimationTick();
    }
    
}

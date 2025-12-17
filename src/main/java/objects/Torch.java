
package objects;

import com.mycompany.plataformagame.Game;

public class Torch extends GameObject{

    public Torch(int x, int y, int objType) {
        super(x, y, objType);
        
        doAnimation = true; //sempre animando enquanto active = true;
        initHitbox(5, 8);
    }
    
    public void update(){
    updateAnimationTick();
    }
}

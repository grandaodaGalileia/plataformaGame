
package objects;

import com.mycompany.plataformagame.Game;
import static utilz.Constants.ObjectConstants.*;

public class GameContainer extends GameObject{

    public GameContainer(int x, int y, int objType) {
        super(x, y, objType);
        createHitbox();
    }
    
    private void createHitbox(){
//        if(objType == SPIKE){
//            initHitbox(45,11);
//            
//            xDrawOffset = (int)(1 * Game.SCALE);
//            yDrawOffset = (int)(5 * Game.SCALE);
//        }else{
//            initHitbox(6,22);
//            xDrawOffset = (int)(5 * Game.SCALE);
//            yDrawOffset = (int)(5 * Game.SCALE);
//        }
    }
    
    public void update(){
        if(doAnimation)
            updateAnimationTick();
    }
    
}

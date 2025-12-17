
package Environment;
import objects.GameObject;

public class environmentObjects extends GameEnvironmentObject{

    public environmentObjects(int x, int y, int environment_type) {
        super(x, y, environment_type);
        this.x = x;
        this.y = y;
    }
     public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}

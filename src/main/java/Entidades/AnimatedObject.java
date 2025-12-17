
package Entidades;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import utilz.LoadSave;
import com.mycompany.plataformagame.Game;
import java.awt.geom.Rectangle2D;

public class AnimatedObject {
    private float x, y;
    private int width, height;
    private BufferedImage[] animationFrames;
    private int aniTick, aniIndex, aniSpeed;
    private int frameCount;
    private Rectangle2D.Float hitbox;
    
    public AnimatedObject(float x, float y, int width, int height, String spritesheetPath, int frameCount, int aniSpeed) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.frameCount = frameCount;
        this.aniSpeed = aniSpeed;
        this.animationFrames = new BufferedImage[frameCount];
        loadAnimation(spritesheetPath);
        initHitbox();
    }
    
    private void loadAnimation(String spritesheetPath) {
    BufferedImage spriteSheet = LoadSave.GetSpriteAtlas(spritesheetPath);
    int frameHeight = spriteSheet.getHeight() / frameCount; // Altura de cada frame
    for (int i = 0; i < frameCount; i++) {
        animationFrames[i] = spriteSheet.getSubimage(0, i * frameHeight, spriteSheet.getWidth(), frameHeight);
    }
    }
    
    private void initHitbox() {
        hitbox = new Rectangle2D.Float(x, y, width, height);
    }
    
    public void update() {
        aniTick++;
        if (aniTick >= aniSpeed) {
            aniTick = 0;
            aniIndex++;
            if (aniIndex >= frameCount) {
                aniIndex = 0; // Reinicia a animação
            }
        }
    }
    
    public void draw(Graphics g) {
        g.drawImage(animationFrames[aniIndex], (int) x, (int) y, width, height, null);
    }
    
    public void setPosition(float x, float y) {
        this.x = x;
        this.y = y;
        hitbox.x = x;
        hitbox.y = y;
    }
    
    public Rectangle2D.Float getHitbox() {
        return hitbox;
    }
}


package Environment;
import GameStates.Playing;
import Levels.Level;
import Levels.LevelManager;
import com.mycompany.plataformagame.Game;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import objects.GameObject;
import utilz.Constants.EnvironmentConstants;
import utilz.LoadSave;
import static utilz.Constants.EnvironmentConstants.*;

public class environmentManager{
    private BufferedImage image;
    private Playing playing;
    private LevelManager levelManager;
    private ArrayList<environmentObjects> objects = new ArrayList<>();
    private BufferedImage image1, image2, image3, image4, image5, image6, image7, image8, image9;
    
    public environmentManager(Playing playing, LevelManager levelManager) {
        this.playing = playing;
        this.levelManager = levelManager;
        loadEnvironments();
    }
    
    public void loadObjects(Level newLevel) {
        objects = newLevel.getObjects();
    }
    
    
    private void loadEnvironments() {
        image1 = LoadSave.GetSpriteAtlas(LoadSave.BOTTOM_1);
        image2 = LoadSave.GetSpriteAtlas(LoadSave.BOTTOM_2);
        image3 = LoadSave.GetSpriteAtlas(LoadSave.OBJECT_1);
        image4 = LoadSave.GetSpriteAtlas(LoadSave.MAIN_BASE);
        image5 = LoadSave.GetSpriteAtlas(LoadSave.LIGHT_SHARP);
        image6 = LoadSave.GetSpriteAtlas(LoadSave.TREE_ON_BACK);
        image7 = LoadSave.GetSpriteAtlas(LoadSave.GEAR_1);
        image8 = LoadSave.GetSpriteAtlas(LoadSave.GEAR_BACK_1);
        image9 = LoadSave.GetSpriteAtlas(LoadSave.STREET_LIGHT_2);
    }
    
    public void draw(Graphics g, int xLvlOffset, int yLvlOffset) {
    for (environmentObjects obj : objects) {
        switch (obj.getEnvironmentType()) {
            case EnvironmentConstants.BOTTOM_1:
                g.drawImage(image1, 
                    obj.getX() - xLvlOffset, 
                    obj.getY() - yLvlOffset, 
                    EnvironmentConstants.BOTTOM_1_WIDTH, 
                    EnvironmentConstants.BOTTOM_1_HEIGHT, 
                    null);
                break;
            case EnvironmentConstants.BOTTOM_2:
                g.drawImage(image2, 
                    obj.getX() - xLvlOffset, 
                    obj.getY() - yLvlOffset, 
                    EnvironmentConstants.BOTTOM_2_WIDTH, 
                    EnvironmentConstants.BOTTOM_2_HEIGHT, 
                    null);
                break;
                case EnvironmentConstants.OBJECT_1:
                g.drawImage(image3, 
                    obj.getX() - xLvlOffset, 
                    obj.getY() - yLvlOffset, 
                    EnvironmentConstants.OBJECT_1_WIDTH, 
                    EnvironmentConstants.OBJECT_1_HEIGHT, 
                    null);
//                 case EnvironmentConstants.MAINBASE:
//                g.drawImage(image4, 
//                    obj.getX() - xLvlOffset, 
//                    obj.getY() - yLvlOffset, 
//                    EnvironmentConstants.MAINBASE_WIDTH, 
//                    EnvironmentConstants.MAINBASE_HEIGHT, 
//                    null);
                break;
                case EnvironmentConstants.GEAR_BACK_1:
                g.drawImage(image8, 
                    obj.getX() - xLvlOffset, 
                    obj.getY() - yLvlOffset, 
                    EnvironmentConstants.GEAR_BACK_1_WIDTH, 
                    EnvironmentConstants.GEAR_BACK_1_HEIGHT, 
                    null);
                break;
                case EnvironmentConstants.GEAR_1:
                g.drawImage(image7, 
                    obj.getX() - xLvlOffset, 
                    obj.getY() - yLvlOffset, 
                    EnvironmentConstants.GEAR_1_WIDTH, 
                    EnvironmentConstants.GEAR_1_HEIGHT, 
                    null);
                break;
                case EnvironmentConstants.STREET_LIGHT_2:
                g.drawImage(image9, 
                    obj.getX() - xLvlOffset, 
                    obj.getY() - yLvlOffset, 
                    EnvironmentConstants.STREET_LIGHT_2_WIDTH, 
                    EnvironmentConstants.STREET_LIGHT_2_HEIGHT, 
                    null);
                break;
            // Adicione outros casos para novos tipos de objetos
        }
    }
}
    
    public void drawBackground(Graphics g, int xLvlOffset, int yLvlOffset) {
    for (environmentObjects obj : objects) {
        switch (obj.getEnvironmentType()) {
                 case EnvironmentConstants.MAINBASE:
                g.drawImage(image4, 
                    obj.getX() - xLvlOffset, 
                    obj.getY() - yLvlOffset, 
                    EnvironmentConstants.MAINBASE_WIDTH, 
                    EnvironmentConstants.MAINBASE_HEIGHT, 
                    null);
//                case EnvironmentConstants.LIGHTSHARP:
//                g.drawImage(image5, 
//                    obj.getX() - xLvlOffset, 
//                    obj.getY() - yLvlOffset, 
//                    EnvironmentConstants.LIGHTSHARP_WIDTH, 
//                    EnvironmentConstants.LIGHTSHARP_HEIGHT, 
//                    null);
                case EnvironmentConstants.TREEONBACK:
                g.drawImage(image6, 
                    obj.getX() - xLvlOffset, 
                    obj.getY() - yLvlOffset, 
                    EnvironmentConstants.TREEONBACK_WIDTH, 
                    EnvironmentConstants.TREEONBACK_HEIGHT, 
                    null);
                break;
            // Adicione outros casos para novos tipos de objetos
        }
    }
}
    
    
    
}


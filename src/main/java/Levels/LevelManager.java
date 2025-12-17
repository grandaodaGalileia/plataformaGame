package Levels;

import Entidades.AnimatedObject;
import GameStates.GameState;
import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import com.mycompany.plataformagame.Game;
import static com.mycompany.plataformagame.Game.SCALE;
import utilz.LoadSave;

public class LevelManager {

    private Game game;
    private BufferedImage[] levelSprite, level3Sprite;
    private BufferedImage[] waterSprite;
    private ArrayList<Level> levels;
    private int lvlIndex = 0, aniTick, aniIndex;
    private ArrayList<AnimatedObject> animatedObjects;

    public LevelManager(Game game) {
        this.game = game;
        importOutsideSprites();
        importOutsideSpriteslvl3();
        levels = new ArrayList<>();
        createWater();
        buildAllLevels();
//        animatedObjects = new ArrayList<>();
//        loadAnimatedObjects();
    }

    private void createWater() {
        waterSprite = new BufferedImage[5];
        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.WATER_TOP);
        for (int i = 0; i < 4; i++) {
            waterSprite[i] = img.getSubimage(i * 32, 0, 32, 32);
        }
        waterSprite[4] = LoadSave.GetSpriteAtlas(LoadSave.WATER_BOTTOM);
    }

    public void loadNextLevel() {
        lvlIndex++;
        if (lvlIndex >= levels.size()) {
            lvlIndex = 0;
            System.out.println("Jogo Finalizado!!!!");
            GameState.state = GameState.MENU;
        }

        Level newLevel = levels.get(lvlIndex);
        game.getPlaying().getEnemyManager().loadEnemies(newLevel);
        game.getPlaying().getPlayer().loadLvlData(newLevel.getLevelData()); //o player precisa do lvlData para determinar as hitbox, posições e etc
        game.getPlaying().setMaxLvlOffsetX(newLevel.getLvlOffsetX());
        game.getPlaying().setMaxLvlOffsetY(newLevel.getLvlOffsetY());
        game.getPlaying().getObjectManager().loadObjects(newLevel);
    }

    private void buildAllLevels() {
        BufferedImage[] allLevels = LoadSave.GetAllLevels();
        for (BufferedImage img : allLevels) {
            levels.add(createLevel(allLevels[0], 7162, 982)); // Nível 1
            levels.add(createLevel(allLevels[1], 11172, 2262));  // Nível 2
            levels.add(createLevel(allLevels[2], 10000, 982));  // Nível 3
        }
    }

    private Level createLevel(BufferedImage img, int offsetX, int offsetY) {
        return new Level(img, offsetX, offsetY);
    }

    private void importOutsideSprites() {
        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.LEVEL_ATLAS);
        levelSprite = new BufferedImage[288];
        for (int j = 0; j < 16; j++) {
            for (int i = 0; i < 18; i++) {
                int index = j * 11 + i;
                levelSprite[index] = img.getSubimage(i * 16, j * 16, 16, 16);
            }
        }
    }
    
    private void importOutsideSpriteslvl3(){
        BufferedImage img = LoadSave.GetSpriteAtlas(LoadSave.LEVEL3_ATLAS);
        level3Sprite = new BufferedImage[576];
        for (int j = 0; j < 24; j++) {
            for (int i = 0; i < 24; i++) {
                int index = j * 24 + i;
                level3Sprite[index] = img.getSubimage(i * 16, j * 16, 16, 16);
            }
        }
    }

//    private void loadAnimatedObjects() {
//        AnimatedObject torch = new AnimatedObject(
//                (int) (50 * SCALE), // posição X em pixels
//                (int) (50 * SCALE), // posição Y em pixels
//                (int) (32 * SCALE), // largura em pixels
//                (int) (32 * SCALE), // altura em pixels
//                LoadSave.TORCH_SPRITE,
//                6, // número de frames na animação
//                35 // velocidade da animação
//        );
//
//        // Adiciona o objeto à lista de objetos animados
//        animatedObjects.add(torch);
//
//    }

    public void draw(Graphics g, int lvlOffset, int YlvlOffset) {
        for (int j = 0; j < levels.get(lvlIndex).getLevelData().length; j++) {
            for (int i = 0; i < levels.get(lvlIndex).getLevelData()[0].length; i++) {
                int index = levels.get(lvlIndex).getSpriteIndex(i, j);
                int x = Game.TILES_SIZE * i - lvlOffset;
		int y = Game.TILES_SIZE * j - YlvlOffset;
                
                if (index == 250) {
                    g.drawImage(waterSprite[aniIndex], x, y, Game.TILES_SIZE, Game.TILES_SIZE, null);
                } else if (index == 249) {
                    g.drawImage(waterSprite[4], x, y, Game.TILES_SIZE, Game.TILES_SIZE, null);
                } else {
                    if(lvlIndex == 2){
                    g.drawImage(level3Sprite[index], Game.TILES_SIZE * i - lvlOffset, Game.TILES_SIZE * j - YlvlOffset, Game.TILES_SIZE, Game.TILES_SIZE, null);   
                }else{
                    g.drawImage(levelSprite[index], Game.TILES_SIZE * i - lvlOffset, Game.TILES_SIZE * j - YlvlOffset, Game.TILES_SIZE, Game.TILES_SIZE, null);
                    }
                } 
            }
        }

        // Desenha todos os objetos animados
//        for (AnimatedObject obj : animatedObjects) {
//            obj.draw(g);
//        }

    }

    public void update() {
        updateWaterAnimation();
        // Atualiza todos os objetos animados
//        for (AnimatedObject obj : animatedObjects) {
//            obj.update();
//        }
    }
    
    private void updateWaterAnimation() {
		aniTick++;
		if (aniTick >= 40) {
			aniTick = 0;
			aniIndex++;

			if (aniIndex >= 4)
				aniIndex = 0;
		}
	}

    public int getCurrentLevelIndex() {
        return lvlIndex;
    }

    public Level getCurrentLevel() { 
        return levels.get(lvlIndex);
    }

    // Método para adicionar objetos animados dinamicamente, se necessário
    public void addAnimatedObject(AnimatedObject obj) {
        animatedObjects.add(obj);
    }

    public int getAmountOfLevels() {
        return levels.size();
    }

    public int getLevelHeight(int index) {
        if (index < 0 || index >= levels.size()) {
            throw new IndexOutOfBoundsException("Índice de nível inválido: " + index);
        }
        return levels.get(index).getHeight();
    }

    public int getLevelIndex() {
        return lvlIndex;
    }
}

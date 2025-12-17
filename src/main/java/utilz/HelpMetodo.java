package utilz;

import Entidades.CagedShocker;
import Entidades.DarkShooter;
import Entidades.DarkWarden;
import Environment.environmentManager;
import Environment.environmentObjects;
import GameStates.Playing;
import GameStates.SoulCounter;
import com.mycompany.plataformagame.Game;
import java.awt.Color;
import java.awt.Point;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import objects.Portal;
import objects.Spike;
import objects.SpikeEjector;
import objects.Torch;
import static utilz.Constants.EnemyConstants.CAGED_SHOCKER;
import static utilz.Constants.EnemyConstants.DARK_SHOOTER;
import static utilz.Constants.EnemyConstants.DARK_WARDEN;
import utilz.Constants.EnvironmentConstants;
import static utilz.Constants.ObjectConstants.*;

public class HelpMetodo {

    private static final Map<Integer, Set<Integer>> nonSolidBlocksByLevel = new HashMap<>();
//    public static Playing playing;

    public static boolean CanMoveHere(float x, float y, float width, float height, int[][] lvlData, int levelIndex) {
        if (!isSolid(x, y, lvlData, levelIndex)) {
            if (!isSolid(x + width, y + height, lvlData, levelIndex)) {
                if (!isSolid(x + width, y, lvlData, levelIndex)) {
                    if (!isSolid(x, y + height, lvlData, levelIndex)) //Verifica os angulos retos da hitbox para verificar se o personagem esta batendo em algo
                    {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean IsEntityInWater(Rectangle2D.Float hitbox, int[][] lvlData) {
        // Verifica o topo da água nos dois pontos de baixo da hitbox
        int tile1 = GetTileValue(hitbox.x, hitbox.y + hitbox.height, lvlData);
        int tile2 = GetTileValue(hitbox.x + hitbox.width, hitbox.y + hitbox.height, lvlData);

        // Se ambos os pontos estão sobre tiles de água, retorna true
        if (tile1 == 250 && tile2 == 250) {
            return true;
        }
        return false;
    }

    private static int GetTileValue(float xPos, float yPos, int[][] lvlData) {
        int xCord = (int) (xPos / Game.TILES_SIZE);
        int yCord = (int) (yPos / Game.TILES_SIZE);
        return lvlData[yCord][xCord];
    }

    private static boolean isSolid(float x, float y, int[][] lvlData, int levelIndex) {
        int maxWidth = lvlData[0].length * Game.TILES_SIZE;
        int maxHeight = lvlData.length * Game.TILES_SIZE;

        if (x < 0 || x >= maxWidth) {
            return true;
        }
        if (y < 0 || y >= maxHeight) {
            return true;
        }

        float xIndex = x / Game.TILES_SIZE;
        float yIndex = y / Game.TILES_SIZE;

        return isTileSolid((int) xIndex, (int) yIndex, lvlData, levelIndex);
    }

    static {
        // Conjunto de blocos não sólidos para o level 0
        Set<Integer> level0NonSolidBlocks = new HashSet<>();
        level0NonSolidBlocks.add(1);
        level0NonSolidBlocks.add(11);
        level0NonSolidBlocks.add(12);
        level0NonSolidBlocks.add(13);
        level0NonSolidBlocks.add(14);
        level0NonSolidBlocks.add(15);
        level0NonSolidBlocks.add(16);
        level0NonSolidBlocks.add(17);
        level0NonSolidBlocks.add(18);
        level0NonSolidBlocks.add(19);
        level0NonSolidBlocks.add(20);
        level0NonSolidBlocks.add(21);
        level0NonSolidBlocks.add(25);
        level0NonSolidBlocks.add(26);
        level0NonSolidBlocks.add(27);
        level0NonSolidBlocks.add(28);
        level0NonSolidBlocks.add(35);
        level0NonSolidBlocks.add(36);
        level0NonSolidBlocks.add(37);
        level0NonSolidBlocks.add(39);
        level0NonSolidBlocks.add(40);
        level0NonSolidBlocks.add(41);
        level0NonSolidBlocks.add(42);
        level0NonSolidBlocks.add(43);
        level0NonSolidBlocks.add(53);
        level0NonSolidBlocks.add(54);
        level0NonSolidBlocks.add(62);
        level0NonSolidBlocks.add(63);
        level0NonSolidBlocks.add(64);
        level0NonSolidBlocks.add(65);
        level0NonSolidBlocks.add(66);
        level0NonSolidBlocks.add(68);
        level0NonSolidBlocks.add(69);
        level0NonSolidBlocks.add(70);
        level0NonSolidBlocks.add(71);
        level0NonSolidBlocks.add(72);
        level0NonSolidBlocks.add(75);
        level0NonSolidBlocks.add(76);
        level0NonSolidBlocks.add(77);
        level0NonSolidBlocks.add(78);
        level0NonSolidBlocks.add(79);
        level0NonSolidBlocks.add(81);
        level0NonSolidBlocks.add(83);
        level0NonSolidBlocks.add(83);
        level0NonSolidBlocks.add(85);
        level0NonSolidBlocks.add(86);
        level0NonSolidBlocks.add(87);
        level0NonSolidBlocks.add(88);
        level0NonSolidBlocks.add(89);
        level0NonSolidBlocks.add(90);
        level0NonSolidBlocks.add(91);
        level0NonSolidBlocks.add(92);
        level0NonSolidBlocks.add(93);
        level0NonSolidBlocks.add(94);
        level0NonSolidBlocks.add(95);
        level0NonSolidBlocks.add(96);
        level0NonSolidBlocks.add(97);
        level0NonSolidBlocks.add(106);
        level0NonSolidBlocks.add(108);
        level0NonSolidBlocks.add(109);
        level0NonSolidBlocks.add(110);
        level0NonSolidBlocks.add(111);
        level0NonSolidBlocks.add(112);
        level0NonSolidBlocks.add(113);
        level0NonSolidBlocks.add(114);
        level0NonSolidBlocks.add(115);
        level0NonSolidBlocks.add(116);
        level0NonSolidBlocks.add(117);
        level0NonSolidBlocks.add(120);
        level0NonSolidBlocks.add(125);
        level0NonSolidBlocks.add(126);
        level0NonSolidBlocks.add(130);
        level0NonSolidBlocks.add(131);
        level0NonSolidBlocks.add(134);
        level0NonSolidBlocks.add(135);
        level0NonSolidBlocks.add(136);
        level0NonSolidBlocks.add(137);
        level0NonSolidBlocks.add(138);
        level0NonSolidBlocks.add(139);
        level0NonSolidBlocks.add(140);
        level0NonSolidBlocks.add(141);
        level0NonSolidBlocks.add(142);
        level0NonSolidBlocks.add(149);
        level0NonSolidBlocks.add(151);
        level0NonSolidBlocks.add(158);
        level0NonSolidBlocks.add(159);
        level0NonSolidBlocks.add(160);
        level0NonSolidBlocks.add(161);
        level0NonSolidBlocks.add(162);
        level0NonSolidBlocks.add(163);
        level0NonSolidBlocks.add(164);
        level0NonSolidBlocks.add(171);
        level0NonSolidBlocks.add(173);
        level0NonSolidBlocks.add(175);
        level0NonSolidBlocks.add(177);
        level0NonSolidBlocks.add(178);
        level0NonSolidBlocks.add(179);
        level0NonSolidBlocks.add(180);
        level0NonSolidBlocks.add(183);
        level0NonSolidBlocks.add(184);
        level0NonSolidBlocks.add(185);
        level0NonSolidBlocks.add(186);
        level0NonSolidBlocks.add(187);
        level0NonSolidBlocks.add(188);
        level0NonSolidBlocks.add(201);
        level0NonSolidBlocks.add(202);
        level0NonSolidBlocks.add(203);
        level0NonSolidBlocks.add(204);
        level0NonSolidBlocks.add(205);
        level0NonSolidBlocks.add(206);
        level0NonSolidBlocks.add(207);
        level0NonSolidBlocks.add(208);
        level0NonSolidBlocks.add(209);
        level0NonSolidBlocks.add(210);
        level0NonSolidBlocks.add(211);
        level0NonSolidBlocks.add(212);
        level0NonSolidBlocks.add(213);
        level0NonSolidBlocks.add(214);
        level0NonSolidBlocks.add(222);
        level0NonSolidBlocks.add(223);
        level0NonSolidBlocks.add(246);
        level0NonSolidBlocks.add(247);
        level0NonSolidBlocks.add(249);
        level0NonSolidBlocks.add(250);
        level0NonSolidBlocks.add(253);
        level0NonSolidBlocks.add(254);
        level0NonSolidBlocks.add(255);

        nonSolidBlocksByLevel.put(2, level0NonSolidBlocks);
        
        // Conjunto de blocos não sólidos para outros níveis
        Set<Integer> defaultNonSolidBlocks = new HashSet<>();
        defaultNonSolidBlocks.add(1);
        defaultNonSolidBlocks.add(11);
        defaultNonSolidBlocks.add(12);
        defaultNonSolidBlocks.add(13);
        defaultNonSolidBlocks.add(14);
        defaultNonSolidBlocks.add(15);
        defaultNonSolidBlocks.add(16);
        defaultNonSolidBlocks.add(17);
        defaultNonSolidBlocks.add(18);
        defaultNonSolidBlocks.add(19);
        defaultNonSolidBlocks.add(20);
        defaultNonSolidBlocks.add(21);
        defaultNonSolidBlocks.add(25);
        defaultNonSolidBlocks.add(26);
        defaultNonSolidBlocks.add(27);
        defaultNonSolidBlocks.add(28);
        defaultNonSolidBlocks.add(35);
        defaultNonSolidBlocks.add(36);
        defaultNonSolidBlocks.add(37);
        defaultNonSolidBlocks.add(42);
        defaultNonSolidBlocks.add(43);
        defaultNonSolidBlocks.add(53);
        defaultNonSolidBlocks.add(54);
        defaultNonSolidBlocks.add(65);
        defaultNonSolidBlocks.add(66);
        defaultNonSolidBlocks.add(68);
        defaultNonSolidBlocks.add(69);
        defaultNonSolidBlocks.add(70);
        defaultNonSolidBlocks.add(71);
        defaultNonSolidBlocks.add(72);
        defaultNonSolidBlocks.add(75);
        defaultNonSolidBlocks.add(76);
        defaultNonSolidBlocks.add(77);
        defaultNonSolidBlocks.add(78);
        defaultNonSolidBlocks.add(79);
        defaultNonSolidBlocks.add(81);
        defaultNonSolidBlocks.add(83);
        defaultNonSolidBlocks.add(86);
        defaultNonSolidBlocks.add(87);
        defaultNonSolidBlocks.add(88);
        defaultNonSolidBlocks.add(89);
        defaultNonSolidBlocks.add(90);
        defaultNonSolidBlocks.add(91);
        defaultNonSolidBlocks.add(92);
        defaultNonSolidBlocks.add(93);
        defaultNonSolidBlocks.add(94);
        defaultNonSolidBlocks.add(95);
        defaultNonSolidBlocks.add(96);
        defaultNonSolidBlocks.add(97);
        defaultNonSolidBlocks.add(105);
        defaultNonSolidBlocks.add(106);
        defaultNonSolidBlocks.add(108);
        defaultNonSolidBlocks.add(109);
        defaultNonSolidBlocks.add(114);
        defaultNonSolidBlocks.add(115);
        defaultNonSolidBlocks.add(117);
        defaultNonSolidBlocks.add(120);
        defaultNonSolidBlocks.add(125);
        defaultNonSolidBlocks.add(126);
        defaultNonSolidBlocks.add(130);
        defaultNonSolidBlocks.add(131);
        defaultNonSolidBlocks.add(138);
        defaultNonSolidBlocks.add(140);
        defaultNonSolidBlocks.add(141);
        defaultNonSolidBlocks.add(142);
        defaultNonSolidBlocks.add(149);
        defaultNonSolidBlocks.add(151);
        defaultNonSolidBlocks.add(160);
        defaultNonSolidBlocks.add(162);
        defaultNonSolidBlocks.add(163);
        defaultNonSolidBlocks.add(164);
        defaultNonSolidBlocks.add(171);
        defaultNonSolidBlocks.add(173);
        defaultNonSolidBlocks.add(175);
        defaultNonSolidBlocks.add(177);
        defaultNonSolidBlocks.add(178);
        defaultNonSolidBlocks.add(179);
        defaultNonSolidBlocks.add(180);
        defaultNonSolidBlocks.add(201);
        defaultNonSolidBlocks.add(202);
        defaultNonSolidBlocks.add(203);
        defaultNonSolidBlocks.add(204);
        defaultNonSolidBlocks.add(222);
        defaultNonSolidBlocks.add(223);
        defaultNonSolidBlocks.add(246);
        defaultNonSolidBlocks.add(247);
        defaultNonSolidBlocks.add(249);
        defaultNonSolidBlocks.add(250);
        defaultNonSolidBlocks.add(253);
        defaultNonSolidBlocks.add(254);
        defaultNonSolidBlocks.add(255);

        nonSolidBlocksByLevel.put(0, defaultNonSolidBlocks);
        nonSolidBlocksByLevel.put(1, defaultNonSolidBlocks);
    }

    public static boolean isTileSolid(int xTile, int yTile, int[][] lvlData, int levelIndex) {
        int value = lvlData[yTile][xTile];

        // Caso o valor seja inválido, define o bloco como sólido
        if (value >= 288 || value < 0) {
            return true;
        }

        // Recupera o conjunto de blocos não sólidos com base no índice do nível
        Set<Integer> nonSolidBlocks = nonSolidBlocksByLevel.getOrDefault(levelIndex, new HashSet<>());

        // Retorna verdadeiro se o bloco for sólido e não estiver na lista de blocos não sólidos do nível atual
        return !nonSolidBlocks.contains(value);
    }

    public static float GetEntidadeXPosNextToWall(Rectangle2D.Float hitbox, float xSpeed) {

        int currentTile = (int) (hitbox.x / Game.TILES_SIZE); //serve para saber se a um Tile a direita ou esquerda do personagem
        if (xSpeed > 0) {
            //Right
            int tileXpos = currentTile * Game.TILES_SIZE;
            int xOffset = (int) (Game.TILES_SIZE - hitbox.width); //Calcula a diferença entre o tamanho do Tile e o Tamanho do Personagem
            return tileXpos + xOffset - 1;
        } else {
            //Left
            return currentTile * Game.TILES_SIZE;
        }
    }

    public static float GetEntidadeYPosUnderRoofOrAboveFlor(Rectangle2D.Float hitbox, float airSpeed) {
        int currentTile = (int) (hitbox.y / Game.TILES_SIZE); //serve para saber se a um Tile acima ou abaixo do personagem
        if (airSpeed > 0) {
            //Caindo - Encostando no chão
            int tileYPos = currentTile * Game.TILES_SIZE;
            int yOffset = (int) (Game.TILES_SIZE - hitbox.height);
            return tileYPos + yOffset - 1;
        } else {
            //Pulando
            return currentTile * Game.TILES_SIZE;
        }
    }

    //Metodo para checar se o personagem está no chão após qualquer movimento
    public static boolean IsEntidadeOnFloor(Rectangle2D.Float hitbox, int[][] lvlData, int levelIndex) {
        //Checando o pixel abaixo do canto inferior esquerdo e inferior direito(cantos)
        if (!isSolid(hitbox.x, hitbox.y + hitbox.height + 1, lvlData, levelIndex)) {
            if (!isSolid(hitbox.x + hitbox.width, hitbox.y + hitbox.height + 1, lvlData, levelIndex)) {
                return false;
            }
        }
        return true;//se qualquer um dos dois for True, significa que o personagem esta no chão
    }

    public static boolean isFloor(Rectangle2D.Float hitbox, float xSpeed, int[][] lvlData, int levelIndex) {
        if (xSpeed > 0) {
            return isSolid(hitbox.x + hitbox.width + xSpeed, hitbox.y + hitbox.height + 1, lvlData, levelIndex);
        } else {
            return isSolid(hitbox.x + xSpeed, hitbox.y + hitbox.height + 1, lvlData, levelIndex);
        }
    }

    public static boolean isFloor(Rectangle2D.Float hitbox, int[][] lvlData, int levelIndex) {
        if (!isSolid(hitbox.x + hitbox.width, hitbox.y + hitbox.height + 1, lvlData, levelIndex)) {
            if (!isSolid(hitbox.x, hitbox.y + hitbox.height + 1, lvlData, levelIndex)) {
                return false;
            }
        }
        return true;
    }

    public static boolean IsAllTilesWalkable(int xStart, int xEnd, int y, int[][] lvlData, int levelIndex) {
        if (IsAllTilesClear(xStart, xEnd, y, lvlData, levelIndex)) {
            for (int i = 0; i < xEnd - xStart; i++) {
                if (!isTileSolid(xStart + i, y + 1, lvlData, levelIndex)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean IsAllTilesClear(int xStart, int xEnd, int y, int[][] lvlData, int levelIndex) {
        for (int i = 0; i < xEnd - xStart; i++) {
            if (isTileSolid(xStart + i, y, lvlData, levelIndex)) {
                return false;
            }
        }
        return true;
    }

    public static boolean IsSightClear(int[][] lvlData, Rectangle2D.Float enemyBox, Rectangle2D.Float playerBox, int yTile, int levelIndex) {
        int firstXTile = (int) (enemyBox.x / Game.TILES_SIZE);

        int secondXTile;
        if (isSolid(playerBox.x, playerBox.y + playerBox.height + 1, lvlData, levelIndex)) {
            secondXTile = (int) (playerBox.x / Game.TILES_SIZE);
        } else {
            secondXTile = (int) ((playerBox.x + playerBox.width) / Game.TILES_SIZE);
        }

        if (firstXTile > secondXTile) {
            return IsAllTilesWalkable(secondXTile, firstXTile, yTile, lvlData, levelIndex);
        } else {
            return IsAllTilesWalkable(firstXTile, secondXTile, yTile, lvlData, levelIndex);
        }
    }

    public static int[][] GetLevelData(BufferedImage img) {
        int[][] lvlData = new int[img.getHeight()][img.getWidth()];
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i, j));
                int value = color.getRed();
                if (value >= 288) {
                    value = 0;
                }
                lvlData[j][i] = value;
            }
        }
        return lvlData;
    }

    public static ArrayList<DarkShooter> GetDarkShooter(BufferedImage img) {
        ArrayList<DarkShooter> list = new ArrayList<>();
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i, j));
                int value = color.getGreen();
                if (value == DARK_SHOOTER) {
                    list.add(new DarkShooter(i * Game.TILES_SIZE, j * Game.TILES_SIZE));
                }
            }
        }
        return list;
    }

    public static ArrayList<CagedShocker> GetCagedShocker(BufferedImage img) {
        ArrayList<CagedShocker> list = new ArrayList<>();
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i, j));
                int value = color.getGreen();
                if (value == CAGED_SHOCKER) {
                    list.add(new CagedShocker(i * Game.TILES_SIZE, j * Game.TILES_SIZE));
                }
            }
        }
        return list;
    }

    public static ArrayList<DarkWarden> GetDarkWarden(BufferedImage img) {
        ArrayList<DarkWarden> list = new ArrayList<>();
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i, j));
                int value = color.getGreen();
                if (value == DARK_WARDEN) {
                    list.add(new DarkWarden(i * Game.TILES_SIZE, j * Game.TILES_SIZE));
                }
            }
        }
        return list;
    }

    public static Point GetPlayerSpawn(BufferedImage img) {
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i, j));
                int value = color.getGreen();
                if (value == 254) {
                    return new Point(i * Game.TILES_SIZE, j * Game.TILES_SIZE);
                }
            }
        }
        return new Point(1 * Game.TILES_SIZE, 1 * Game.TILES_SIZE);
    }

    public static ArrayList<Spike> GetSpikes(BufferedImage img) {
        ArrayList<Spike> list = new ArrayList<>();
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i, j));
                int value = color.getBlue();
                if (value == SPIKE) {
                    list.add(new Spike(i * Game.TILES_SIZE, j * Game.TILES_SIZE, SPIKE));
                }
            }
        }
        return list;
    }

    public static ArrayList<SpikeEjector> GetSpikeEjector(BufferedImage img) {
        ArrayList<SpikeEjector> list = new ArrayList<>();
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i, j));
                int value = color.getBlue();
                if (value == SPIKE_EJECTOR) {
                    list.add(new SpikeEjector(i * Game.TILES_SIZE, j * Game.TILES_SIZE, SPIKE_EJECTOR));
                }
            }
        }
        return list;
    }

    public static ArrayList<Torch> GetTorches(BufferedImage img) {
        ArrayList<Torch> list = new ArrayList<>();
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i, j));
                int value = color.getBlue();
                if (value == TORCH) {
                    list.add(new Torch(i * Game.TILES_SIZE, j * Game.TILES_SIZE, TORCH));
                }
            }
        }
        return list;
    }

    public static ArrayList<Portal> GetPortals(BufferedImage img) {
        ArrayList<Portal> list = new ArrayList<>();
        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                Color color = new Color(img.getRGB(i, j));
                int value = color.getBlue();
                if (value == PORTAL) {
                    list.add(new Portal(i * Game.TILES_SIZE, j * Game.TILES_SIZE, PORTAL));
                }
            }
        }
        return list;
    }

    public static ArrayList<environmentObjects> GetEnvironmentObjects(BufferedImage img) {
        ArrayList<environmentObjects> list = new ArrayList<>();

        for (int j = 0; j < img.getHeight(); j++) {
            for (int i = 0; i < img.getWidth(); i++) {
                // Obtendo a cor do pixel
                Color color = new Color(img.getRGB(i, j));

                // Pegando o valor RGB individualmente, ou apenas o valor verde como no exemplo
                int greenValue = color.getGreen();

                // Mapeando os valores de verde para objetos de fundo
                if (greenValue == EnvironmentConstants.BOTTOM_1) {
                    list.add(new environmentObjects(i * Game.TILES_SIZE, j * Game.TILES_SIZE, EnvironmentConstants.BOTTOM_1));
                } else if (greenValue == EnvironmentConstants.BOTTOM_2) {
                    list.add(new environmentObjects(i * Game.TILES_SIZE, j * Game.TILES_SIZE, EnvironmentConstants.BOTTOM_2));
                } else if (greenValue == EnvironmentConstants.OBJECT_1) {
                    list.add(new environmentObjects(i * Game.TILES_SIZE, j * Game.TILES_SIZE, EnvironmentConstants.OBJECT_1));
                } else if (greenValue == EnvironmentConstants.MAINBASE) {
                    list.add(new environmentObjects(i * Game.TILES_SIZE, j * Game.TILES_SIZE, EnvironmentConstants.MAINBASE));
                } else if (greenValue == EnvironmentConstants.LIGHTSHARP) {
                    list.add(new environmentObjects(i * Game.TILES_SIZE, j * Game.TILES_SIZE, EnvironmentConstants.LIGHTSHARP));
                } else if (greenValue == EnvironmentConstants.TREEONBACK) {
                    list.add(new environmentObjects(i * Game.TILES_SIZE, j * Game.TILES_SIZE, EnvironmentConstants.TREEONBACK));
                } else if (greenValue == EnvironmentConstants.GEAR_1) {
                    list.add(new environmentObjects(i * Game.TILES_SIZE, j * Game.TILES_SIZE, EnvironmentConstants.GEAR_1));
                } else if (greenValue == EnvironmentConstants.GEAR_BACK_1) {
                    list.add(new environmentObjects(i * Game.TILES_SIZE, j * Game.TILES_SIZE, EnvironmentConstants.GEAR_BACK_1));
                } else if (greenValue == EnvironmentConstants.STREET_LIGHT_2) {
                    list.add(new environmentObjects(i * Game.TILES_SIZE, j * Game.TILES_SIZE, EnvironmentConstants.STREET_LIGHT_2));
                }
            }
        }

        return list;
    }

}

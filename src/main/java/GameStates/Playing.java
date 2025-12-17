package GameStates;

import Audio.AudioPlayer;
import Entidades.Enemy;
import Entidades.EnemyManager;
import Entidades.Player;
import Environment.environmentManager;
import Levels.Level;
import Levels.LevelManager;
import Ui.GameOverOverlay;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import com.mycompany.plataformagame.Game;
import com.mycompany.plataformagame.GamePanel;
import conecta.Estatisticas;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.FontMetrics;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import objects.ObjectManager;
import utilz.LoadSave;

public class Playing extends State implements Statemethods {

    private GamePanel gamePanel;
    private boolean isClicking = false;
    private int blocked = 0;

    private int xLvlOffset;
    private int leftBorder = (int) (0.45 * Game.GAME_WIDHT); //porcentagem do que é visivel a esquerda
    private int rightBorder = (int) (0.55 * Game.GAME_WIDHT); //porcentagem do que é visivel a direita
    private int maxLvlOffsetX; //transformando a quantidade de blocos em pixels

    private int yLvlOffset;
    private int topBorder = (int) (0.4 * Game.GAME_HEIGHT); // 30% do topo da tela
    private int bottomBorder = (int) (0.6 * Game.GAME_HEIGHT); // 70% do fundo da tela
    private int maxLvlOffsetY; // Garantir que não seja negativo

    private boolean lvlCompleted = false;
    
    private BufferedImage[][][] backgroundImgs;
    private float[][] parallaxFactorsPerLevel;
    private int[][] backgroundYPositions;

    private Player player;
    private LevelManager levelManager;
    private EnemyManager enemyManager;
    private GameOverOverlay gameOverOverlay;
    private TelaScore telaScore;
    private ObjectManager objectManager;
    private environmentManager environmentmanager;
    private SoulCounter soulCounter;
    private Estatisticas estatisticas;
    
    private boolean loadingScreenActive = false;
    private boolean loadingScreenDisplayed = false;  // Adiciona essa variável para controlar a transição
    private boolean playerDying;
    private boolean gameOver;
    
    private String levelMessage;
    private float fadeAlpha = 0f; // Opacidade inicial
    private boolean isFadingIn = true; // Flag para saber se está fazendo FadeIn ou FadeOut
    private final float FADE_SPEED = 0.0018f; // Velocidade do fade
    private final float FADEOUT_SPEED = 0.007f;
    private Font traianFont;
    
    
    
    public Playing(Game game, GamePanel gamePanel) {
        super(game);
        this.gamePanel = gamePanel;
        initClasses();
        this.soulCounter = new SoulCounter(estatisticas, game);
        
        backgroundImgs = new BufferedImage[][][] {
            {  
            {LoadSave.GetSpriteAtlas(LoadSave.MAIN_BASE),LoadSave.GetSpriteAtlas(LoadSave.FOG),LoadSave.GetSpriteAtlas(LoadSave.TREE_ON_BACK) // Nível 1
            ,LoadSave.GetSpriteAtlas(LoadSave.LIGHT_SOFT)},
            },
            {
            { LoadSave.GetSpriteAtlas(LoadSave.LVL1_BG_IMG1), LoadSave.GetSpriteAtlas(LoadSave.LVL1_BG_IMG2), LoadSave.GetSpriteAtlas(LoadSave.LVL1_BG_IMG3), // Nível 1
            LoadSave.GetSpriteAtlas(LoadSave.LVL1_BG_IMG4), LoadSave.GetSpriteAtlas(LoadSave.LVL1_BG_IMG5), LoadSave.GetSpriteAtlas(LoadSave.LVL1_BG_IMG6),
            LoadSave.GetSpriteAtlas(LoadSave.LVL1_BG_IMG7)}, 
              
            { LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG7), LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG6), LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG5),
            LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG4), LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG3), LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG2),
            LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG1)},  
            }
//                {
//            { LoadSave.GetSpriteAtlas(LoadSave.LVL2_BG_IMG1), LoadSave.GetSpriteAtlas(LoadSave.LVL2_BG_IMG2), LoadSave.GetSpriteAtlas(LoadSave.LVL2_BG_IMG3),
//                LoadSave.GetSpriteAtlas(LoadSave.LVL2_BG_IMG4), LoadSave.GetSpriteAtlas(LoadSave.LVL2_BG_IMG5)},
//                }, // Nível 2
                ,{
            { LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG1), LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG2), LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG3),
            LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG4), LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG5), LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG6),
            LoadSave.GetSpriteAtlas(LoadSave.LVL3_BG_IMG7)},
                }  // Nível 3
    };
        
        
         // Definir posições Y para cada background em cada nível
        backgroundYPositions = new int[][] {
        {2765, 1844, 922, 0},  // Posições Y para os backgrounds do nível 1
        {0, 250},             // Posições Y para os backgrounds do nível 2
        {0}  // Posições Y para os backgrounds do nível 3
        };
        
        parallaxFactorsPerLevel = new float[][] {
        // Fatores de parallax para o Nível 1 (7 backgrounds)
        { 0.35f, 0.55f, 0.85f, 1.15f, 1.55f, 1.85f, 1.55f},
        // Fatores de parallax para o Nível 2 (5 backgrounds)
        { 0.35f, 0.55f, 0.85f, 0.15f, 1.55f, 1.85f,1.55f},
        // Fatores de parallax para o Nível 3 (7 backgrounds)
        { 0.35f, 0.55f, 0.85f, 0.15f, 1.55f, 1.85f, 155f },
        { 0.35f, 0.55f, 0.85f, 1.15f, 1.55f, 1.85f, 1.55f},
    };
        
//        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.PLAYING_BG_IMG);
//        backgroundImg2 = LoadSave.GetSpriteAtlas(LoadSave.PLAYING_BG_IMG2);
//        backgroundImg3 = LoadSave.GetSpriteAtlas(LoadSave.PLAYING_BG_IMG3);
//        backgroundImg4 = LoadSave.GetSpriteAtlas(LoadSave.PLAYING_BG_IMG4);
//        backgroundImg5 = LoadSave.GetSpriteAtlas(LoadSave.PLAYING_BG_IMG5);
//        backgroundImg6 = LoadSave.GetSpriteAtlas(LoadSave.PLAYING_BG_IMG6);
        loadFont();
        calcLvlOffset();
        loadStartLevel();
        
    }
    
    private void setLevelMessage() {
    int lvlIndex = levelManager.getCurrentLevelIndex();
    switch (lvlIndex) {
        case 0: levelMessage = "Cavernas Lamuriosas"; break;
        case 1: levelMessage = "Catacumbas da Solidão"; break;
        case 2: levelMessage = "Caminho Verde"; break;
    }
}
    
    private void updateFadeEffect() {
    if (isFadingIn) {
        fadeAlpha += FADE_SPEED;
        if (fadeAlpha >= 1f) {
            fadeAlpha = 1f;
            isFadingIn = false; // Quando o fade-in terminar, começa o fade-out
        }
    } else {
        fadeAlpha -= FADEOUT_SPEED;
        if (fadeAlpha <= 0f) {
            fadeAlpha = 0f;
            isFadingIn = false; // Quando o fade-out terminar, começa o fade-in
        }
    }
}
    
    private void loadFont() {
        try {
            // Caminho para a fonte Trajan Pro
            traianFont = Font.createFont(Font.TRUETYPE_FONT, new File(
                    "C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\TrajanPro-Regular.ttf"));
            traianFont = traianFont.deriveFont(Font.PLAIN, 50); // Definindo o tamanho da fonte
        } catch (FontFormatException | IOException e) {
            System.err.println("Erro ao carregar a fonte: " + e.getMessage());
            e.printStackTrace();
        }
    }


    public void loadNextLevel() {
    fadeAlpha = 0f; // Reinicia o fade
    isFadingIn = true; // Começa o fade-in
    if (!loadingScreenDisplayed) {  // Só chama a tela de carregamento se ainda não foi exibida
        loadingScreenDisplayed = true;  // Marca que a tela de carregamento foi exibida
        activateLoadingScreen();  // Exibe a tela de carregamento
    }
}


    private void activateLoadingScreen() {
        loadingScreenActive = true;
        GameState.state = GameState.LOADING;
        game.getLoadingScreen().startLoading();
        game.getAudioPlayer().stopEffect(AudioPlayer.STONE_WALK);
    }
    
    public void finishLoadScreen() {
    GameState.state = GameState.PLAYING;
    loadingScreenActive = false;
    loadingScreenDisplayed = false;
}


    private void loadStartLevel() {
        setLevelMessage();
        enemyManager.loadEnemies(levelManager.getCurrentLevel());
        objectManager.loadObjects(levelManager.getCurrentLevel());
        environmentmanager.loadObjects(levelManager.getCurrentLevel());
        enemyManager.resetAllEnemies();
    }

    private void calcLvlOffset() {
        maxLvlOffsetX = levelManager.getCurrentLevel().getLvlOffsetX();
        maxLvlOffsetY = levelManager.getCurrentLevel().getLvlOffsetY();
    }

    private void initClasses() {
    System.out.println("Inicializando LevelManager...");
    levelManager = new LevelManager(game);

    System.out.println("Inicializando EnemyManager...");
    enemyManager = new EnemyManager(this, estatisticas, game);

    System.out.println("Inicializando ObjectManager...");
    objectManager = new ObjectManager(this, levelManager);

    System.out.println("Inicializando EnvironmentManager...");
    environmentmanager = new environmentManager(this, levelManager);

    System.out.println("Inicializando Player...");
    player = new Player(180, 160, (int) (90 * Game.SCALE), (int) (37 * Game.SCALE), this, estatisticas, game);
    
    // Verifica se levelManager e seu nível atual estão corretos antes de usar
    if (levelManager != null && levelManager.getCurrentLevel() != null) {
        System.out.println("Carregando dados do nível no Player...");
        player.loadLvlData(levelManager.getCurrentLevel().getLevelData());
        player.setSpawn(levelManager.getCurrentLevel().getPlayerSpawn());
    } else {
        System.out.println("Erro: levelManager ou level atual é nulo ao tentar carregar dados do nível no Player.");
    }

    System.out.println("Inicializando GameOverOverlay...");
    gameOverOverlay = new GameOverOverlay(this, "Caminho/para/o/arquivo.gif", telaScore);
}

    
    public void checkSpikesTouched(Player p){
        objectManager.checkSpikesTouched(p);
    }
    
    public void checkSpikeEjectorTouched(Player p){
        objectManager.checkSpikeEjectorTouched(p);
    }
    
    public void checkPortalTouched(Player p){
        objectManager.checkPortalTouched(p);
    }
    
    

    @Override
public void update() {
    if(gameOver){
//        gameOverOverlay.update();
    }else if(playerDying){
         soulCounter.resetSouls();
         soulCounter.decrementToZero();
         player.update();
    }
    else if(!gameOver) {
        // Atualizações normais
        levelManager.update();
        objectManager.update();
        player.update();
        enemyManager.update(levelManager.getCurrentLevel().getLevelData(), player, levelManager.getLevelIndex());
        updateFadeEffect();
        checkCloseToBorder();
        checkEnemyDefeated();
        if (isLevelCompleted()) {
            lvlCompleted = true;
            if (!loadingScreenActive) {
                loadingScreenActive = true;
                loadNextLevel();  // Ativa a tela de carregamento
            }
        }
        if (loadingScreenActive && GameState.state == GameState.PLAYING) { // Checar quando o carregamento acabar
            resetAll();
            levelManager.loadNextLevel();
            player.setSpawn(levelManager.getCurrentLevel().getPlayerSpawn());
            game.getAudioPlayer().stopAllSongs();
            game.getAudioPlayer().setLevelSong(game.getPlaying().getLevelManager().getCurrentLevelIndex());
            setLevelMessage(); // Define a mensagem do novo nível
            player.nextLevel();
            loadingScreenActive = false;  // Desativa a tela de carregamento
            loadingScreenDisplayed = false;  // Resetar a variável para permitir a transição do próximo nível
            lvlCompleted = false;  // Resetar o status de nível completo
        }
    }
    
}
    private void checkEnemyDefeated() {
    int soulsFromDefeatedEnemies = enemyManager.getSoulCounter();
    if (soulsFromDefeatedEnemies > 0) {
        soulCounter.addSouls(soulsFromDefeatedEnemies);
        enemyManager.resetSoulCounter(); 
    }
}

    private boolean isLevelCompleted() {
        int playerX = (int) player.getHitbox().x;
        int playerY = (int) player.getHitbox().y;

        // Obtém os pontos finais do nível
        Level currentLevel = game.getPlaying().levelManager.getCurrentLevel();
        int finalPointX = currentLevel.getFinalPointX();
        int finalPointY = currentLevel.getFinalPointY();

        // Verifica se o jogador alcançou o ponto final
        if (playerX >= finalPointX && playerY >= finalPointY) {
            return true;
        }
        return false;
    }

    private void checkCloseToBorder() {
        int playerX = (int) player.getHitbox().x;
        int playerY = (int) player.getHitbox().y;
        int diffX = playerX - xLvlOffset;
        int diffY = playerY - yLvlOffset;

        // Checar bordas laterais
        if (diffX > rightBorder) {
            xLvlOffset += diffX - rightBorder;
        } else if (diffX < leftBorder) {
            xLvlOffset += diffX - leftBorder;
        }

        // Limitar o deslocamento horizontal
        if (xLvlOffset > maxLvlOffsetX) {
            xLvlOffset = maxLvlOffsetX;
        } else if (xLvlOffset < 0) {
            xLvlOffset = 0;
        }

        // Checar bordas superior e inferior
        if (diffY >= bottomBorder) {
            yLvlOffset += diffY - bottomBorder;
        } else if (diffY < topBorder) {
            yLvlOffset += diffY - topBorder;
        }

        // Limitar o deslocamento vertical
        if (yLvlOffset > maxLvlOffsetY) {
            yLvlOffset = maxLvlOffsetY;
        } else if (yLvlOffset < 0) {
            yLvlOffset = 0;
        }
    }

    @Override
    public void draw(Graphics g) {
    int lvlIndex = levelManager.getCurrentLevelIndex();
    BufferedImage[][] currentLevelBackgrounds = backgroundImgs[lvlIndex];
    int[] currentLevelYPositions = backgroundYPositions[lvlIndex];
    float[] parallaxFactors = parallaxFactorsPerLevel[lvlIndex];

    int yBasePosition = (int) Math.min(Math.max(0, yLvlOffset - Game.GAME_HEIGHT / 2), maxLvlOffsetY - Game.GAME_HEIGHT);

    for (int setIndex = 0; setIndex < currentLevelBackgrounds.length; setIndex++) {
        BufferedImage[] backgroundSet = currentLevelBackgrounds[setIndex];
        int yPos = currentLevelYPositions[setIndex] - yBasePosition; // Utilizando a posição Y manualmente definida

        for (BufferedImage background : backgroundSet) {
            int backgroundWidth = background.getWidth() * 9;
            int backgroundHeight = background.getHeight() * 9;
            for (int x = 0; x < Game.GAME_WIDHT + (backgroundWidth * Game.SCALE); x += backgroundWidth) {
                g.drawImage(
                    background, 
                    x - (int) (xLvlOffset * parallaxFactors[setIndex]), // Aplicar o paralaxe ao deslocamento X
                    0, // Posição Y manual
                    backgroundWidth, 
                   backgroundHeight, 
                    null
                );
            }
        }
    }

    // Desenhar outros elementos (jogador, inimigos, etc.)
//    environmentmanager.drawBackground(g, xLvlOffset, yLvlOffset);
    environmentmanager.draw(g, xLvlOffset, yLvlOffset);
    levelManager.draw(g, xLvlOffset, yLvlOffset);
    player.render(g, xLvlOffset, yLvlOffset);
    enemyManager.draw(g, xLvlOffset, yLvlOffset);
    objectManager.draw(g, xLvlOffset, yLvlOffset);
        
     g.setColor(Color.WHITE); // Defina a cor desejada
     g.setFont(new Font("Arial", Font.BOLD, 24)); // Defina o tamanho e estilo da fonte
     g.drawString("" + soulCounter.getCurrentSouls(), (int)(63 * Game.SCALE), (int)(50 * Game.SCALE));
     
     if (fadeAlpha > 0f) {
        g.setFont(traianFont);
        g.setColor(new Color(1f, 1f, 1f, fadeAlpha));  // Definir cor com opacidade
        FontMetrics fm = g.getFontMetrics(g.getFont());
        int x = (Game.GAME_WIDHT - fm.stringWidth(levelMessage)) / 2;
        int y = Game.GAME_HEIGHT / 2; // Centralizado verticalmente
        g.drawString(levelMessage, x, y);
    }
    if (gameOver) {
        gameOverOverlay.draw(g);
    }
    
    
}
    

//    public void drawNuvem(Graphics g) {
//    for (int i = 0; i < 3; i++)
//        g.drawImage(backgroundImg3, i * NUVEM_WIDTH - (int)(xLvlOffset * 0.09), (int)(110 * Game.SCALE - yLvlOffset), NUVEM_WIDTH, NUVEM_HEIGHT, null);
//
//    for (int i = 0; i < 3; i++)
//        g.drawImage(backgroundImg4, i * CIDADE_WIDTH - (int)(xLvlOffset * 0.15), 300 - yLvlOffset, CIDADE_WIDTH, CIDADE_HEIGHT, null);
//
//    for (int i = 0; i < 3; i++)
//        g.drawImage(backgroundImg5, i * CIDADEGRANDE_WIDTH - (int)(xLvlOffset * 0.06), 240 - yLvlOffset, (int) (CIDADEGRANDE_WIDTH * 1.8), (int) (CIDADEGRANDE_HEIGHT * 1.8), null);
//}
    public void resetAll() { //resetar player, inimigo, level e etc
        gameOver = false;
        //pause = false;
        lvlCompleted = false;
        playerDying = false;
        fadeAlpha = 0f; // Opacidade inicial
        isFadingIn = true;
        player.resetAll();
        enemyManager.resetAllEnemies();
    }
    
    

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public void checkEnemyHit(Rectangle2D.Float attackBox, int enemyType) { //metodo para checar se o inimigo atingiu o player
        enemyManager.checkEnemyHit(attackBox, enemyType); //pasando o check para EnemyManger no metodo checkEnemyHit
    }

    @Override
    public void mouseClicked(MouseEvent e) {
    }

    @Override
    public void mousePressed(MouseEvent e) {
        if(gameOver){
        gameOverOverlay.mousePressed(e);
    }else{
            if (e.getButton() == MouseEvent.BUTTON1) {
                player.setAttacking(true);
            }

            if (e.getButton() == MouseEvent.BUTTON3) {
                blocked++;
                player.setBlocking(true);
            }
            if(GameState.state == GameState.OPTIONS){
            telaScore.mousePressed(e);
        }
        }

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        if (!gameOver) {
            if (e.getButton() == MouseEvent.BUTTON3 || blocked >= 1) {
                player.setBlocking(false);
                player.setAttacking(false);
                blocked = 0;
            }
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        if (gameOver) {
        gameOverOverlay.mouseMoved(e);
    }
        if(GameState.state == GameState.OPTIONS){
        telaScore.mouseMoved(e);
    }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver) {
            gameOverOverlay.keyPressed(e);
        } else {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_W:
                    player.setUp(true);
                    break;
                case KeyEvent.VK_A:
                    player.setLeft(true);
                    break;
                case KeyEvent.VK_S:
                    player.setDown(true);
                    break;
                case KeyEvent.VK_D:
                    player.setRight(true);
                    break;
                case KeyEvent.VK_SPACE:
                    player.setJumping(true);
                    break;
                case KeyEvent.VK_SHIFT:
                    player.setCrouch(true);
                    break;
//            case KeyEvent.VK_ESCAPE:
//                GameState.state = GameState.MENU;
//                System.out.println("TECLA PRESSIONADA");
//                break;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        if (!gameOver) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_W:
                    player.setUp(false);
                    break;
                case KeyEvent.VK_A:
                    player.setLeft(false);
                    break;
                case KeyEvent.VK_S:
                    player.setDown(false);
                    break;
                case KeyEvent.VK_D:
                    player.setRight(false);
                    break;
                case KeyEvent.VK_SPACE:
                    player.setJumping(false);
                    break;
                case KeyEvent.VK_SHIFT:
                    player.setCrouch(false);
                    break;
            }
        }
    }

    public void setMaxLvlOffsetX(int lvlOffsetX) {
        this.maxLvlOffsetX = lvlOffsetX;
    }

    public void setMaxLvlOffsetY(int lvlOffsetY) {
        this.maxLvlOffsetY = lvlOffsetY;
    }

    public void windowFocusLost() {  //metodo para parar o personagem caso a tela seja minimizada
        player.resetDirBooleans();
    }

    public Player getPlayer() {
        return player;
    }

    public EnemyManager getEnemyManager() {
        return enemyManager;
    }
    
    public ObjectManager getObjectManager(){
        return objectManager;
    }
    
    public SoulCounter getSoulCounter() {
        return soulCounter;
    }
    
    public void setPlayerDying(boolean playerDying){
        this.playerDying = playerDying;
    }
    
    public LevelManager getLevelManager(){
        return levelManager;
    }
}

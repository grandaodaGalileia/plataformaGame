
package GameStates;
import static GameStates.GameState.state;
import Ui.MenuButton;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import com.mycompany.plataformagame.Game;
import javax.swing.ImageIcon;
import utilz.LoadSave;

public class Menu extends State implements Statemethods{
    
    private MenuButton[] buttons = new MenuButton[3];
    private BufferedImage backgroundImg, backgroundImgColuna, menuTituloEnter, menuTituloJogar;
    private int menuX, menuY, menuWidth, menuHeight;
    private ImageIcon gifIcon;
    private ImageIcon menuIcon;
    private TelaScore telaScore;
    private GameStatistics statistics;
    private boolean showGif = true;
    
    public Menu(Game game, String gifPath, String gifPath2, GameStatistics statistics){
    super(game);
    loadButtons();
    loadBackground();
    gifIcon = new ImageIcon(gifPath);
    menuIcon = new ImageIcon(gifPath2);
    this.statistics = statistics;
//    backgroundImgColuna = LoadSave.GetSpriteAtlas(LoadSave.MENU_BACKGROUND_IMG);
    }
    
    public void loadBackground(){
          menuTituloEnter = LoadSave.GetSpriteAtlas(LoadSave.MENU_TITULO_ENTER);
          menuTituloJogar = LoadSave.GetSpriteAtlas(LoadSave.MENU_TITULO_JOGAR);
          
//        backgroundImg = LoadSave.GetSpriteAtlas(LoadSave.MENU_BACKGROUND);
//        menuWidth = (int)(backgroundImg.getWidth() * Game.SCALE);
//        menuHeight = (int)(backgroundImg.getHeight() * Game.SCALE);
//        menuX = Game.GAME_WIDHT / 2 - menuWidth / 2;
//        menuY = (int)(45 * Game.SCALE);
    }
    
    private void loadButtons(){
        buttons[0] = new MenuButton(Game.GAME_WIDHT / 2, (int)(150 * Game.SCALE), 0, GameState.PLAYING);
        buttons[1] = new MenuButton(Game.GAME_WIDHT / 2, (int)(190 * Game.SCALE), 1, GameState.OPTIONS);
        buttons[2] = new MenuButton(Game.GAME_WIDHT / 2, (int)(230 * Game.SCALE), 2, GameState.QUIT);
    }

    @Override
    public void update() {
        if (showGif) {
            return; // Não atualiza botões se estiver mostrando o GIF
        }
        for (MenuButton mb : buttons) {
            mb.update();
        }
    }

    @Override
    public void draw(Graphics g) {
        if (showGif) {     
            g.drawImage(gifIcon.getImage(), 0, 0, Game.GAME_WIDHT, Game.GAME_HEIGHT, null);
            g.drawImage(menuTituloEnter, 0, Game.GAME_HEIGHT/4, Game.GAME_WIDHT, Game.GAME_HEIGHT / 2, null);
        } else {
            g.drawImage(menuIcon.getImage(), 0, 0, Game.GAME_WIDHT, Game.GAME_HEIGHT, null);
            g.drawImage(menuTituloJogar, 0, (int)(10 * Game.SCALE), Game.GAME_WIDHT, Game.GAME_HEIGHT / 2, null);
            // g.drawImage(backgroundImgColuna, 0, 0, Game.GAME_WIDHT, Game.GAME_HEIGHT, null);
            // g.drawImage(backgroundImg, menuX, menuY, menuWidth, menuHeight, null);
            for (MenuButton mb : buttons) {
                mb.draw(g);
            }
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        
    }

    @Override
    public void mousePressed(MouseEvent e) {
        for(MenuButton mb : buttons){
            if(isIn(e,mb)){
                mb.setMousePressed(true);
                break;
            }
        }
    }

    @Override
    public void mouseReleased(MouseEvent e) {
    for (MenuButton mb : buttons) {
        if (isIn(e, mb)) {
            if (mb.isMousePressed()) {
                if (mb.getState() == GameState.PLAYING) {
                    // Chama a tela de carregamento ao invés de ir diretamente para o jogo
                    GameState.state = GameState.LOADING;
                    game.setLoadingScreen(new LoadingScreen(game, 
                            "C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\gif_carregamento.gif"));
                    game.getAudioPlayer().setLevelSong(game.getPlaying().getLevelManager().getLevelIndex());
                } else {
                    mb.applyGameState();
                }
                break;
            }
        }
    }
    resetButtons();
}
    
    private void resetButtons(){
        for (MenuButton mb : buttons){
            mb.resetBools();
        }
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        for (MenuButton mb : buttons)
            mb.setMouseOver(false);
        
        for (MenuButton mb : buttons)
            if(isIn(e, mb)){
                mb.setMouseOver(true);
             break;   
            }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (showGif && e.getKeyCode() == KeyEvent.VK_ENTER) {
            showGif = false; // Muda para exibir o menu
        } else if (!showGif) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                game.getAudioPlayer().setLevelSong(game.getPlaying().getLevelManager().getLevelIndex());
                GameState.state = GameState.PLAYING;
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        
    }
    
    public GameState getState(){
        return state;
    }
}


package GameStates;
import Audio.AudioPlayer;
import Ui.MenuButton;
import Ui.ScoreButton;
import java.awt.event.MouseEvent;
import com.mycompany.plataformagame.Game;

public class State {
    
    protected Game game;
    public State(Game game){
        this.game = game;
    }
    
    public boolean isIn(MouseEvent e, MenuButton mb){
        return mb.getBounds().contains(e.getX(), e.getY());
    }

    public boolean isInS(MouseEvent e, ScoreButton sb){
        return sb.getBounds().contains(e.getX(), e.getY());
    }
    public Game getGame(){
    return game;
    }
    
    public void setGameState(GameState state){
        switch(state){
            case MENU: 
                game.getAudioPlayer().playSong(AudioPlayer.MENU_1);
            case PLAYING:
                game.getAudioPlayer().setLevelSong(game.getPlaying().getLevelManager().getLevelIndex());     
        }
        
        GameState.state = state;
    }
}

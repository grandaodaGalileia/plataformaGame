package Ui;

import Audio.AudioPlayer;
import GameStates.GameState;
import GameStates.GameStatistics;
import GameStates.Playing;
import GameStates.TelaScore;
import com.mycompany.plataformagame.Game;
import conecta.conectar;

import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.swing.ImageIcon;
import utilz.LoadSave;

public class GameOverOverlay {

    private Playing playing;
    private TelaScore telaScore;
    private Game game;
    private float alpha = 0.5f; // Controle de opacidade para o fade-in
    private final float FADE_INCREMENT = 0.04f; // Incremento de opacidade
    private Font traianFont;
    private Rectangle playAgainButton, checkScoreButton, mainMenuButton;
    private boolean playAgainHover, checkScoreHover, mainMenuHover;
    private BufferedImage bottomBorder, topBorder, gameoverBackground;
    private ImageIcon gameoverGif;
    private int usuarioId;
    
    public GameOverOverlay(Playing playing, String gifPath, TelaScore telaScore) {
        this.playing = playing;
        gameoverGif = new ImageIcon(gifPath);
        this.game = playing.getGame();
        this.telaScore = game.getTelaScore(); 
        loadFont();
        loadImgs();
        setupButtons();
    }

    private void loadImgs() {
        bottomBorder = LoadSave.GetSpriteAtlas(LoadSave.BOTTOM_BORDER);
        topBorder = LoadSave.GetSpriteAtlas(LoadSave.TOP_BORDER);
        gameoverBackground = LoadSave.GetSpriteAtlas(LoadSave.GAMEOVER_BACKGROUND);
    }

    private void loadFont() {
        try {
            // Caminho para a fonte Trajan Pro
            traianFont = Font.createFont(Font.TRUETYPE_FONT, new File(
                    "C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\TrajanPro-Regular.ttf"));
            traianFont = traianFont.deriveFont(Font.PLAIN, 60); // Definindo o tamanho da fonte
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
    }

    private void setupButtons() {
        int buttonWidth = 350;
        int buttonHeight = 50;
        int x = (Game.GAME_WIDHT - buttonWidth) / 2; // Centraliza horizontalmente
        int yStart = 300; // Posição inicial dos botões (ajuste conforme necessário)

        playAgainButton = new Rectangle(x, yStart, buttonWidth, buttonHeight);
        checkScoreButton = new Rectangle(x, yStart + 60, buttonWidth, buttonHeight);
        mainMenuButton = new Rectangle(x, yStart + 120, buttonWidth, buttonHeight);
    }

    public void drawBorders(Graphics g) {

        Graphics2D g2d = (Graphics2D) g;
        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alpha)); // Aplica a opacidade

        g2d.drawImage(topBorder, (Game.GAME_WIDHT - topBorder.getWidth() / 2) / 2, 0, topBorder.getWidth() / 2, topBorder.getHeight() / 2, null);

        g2d.drawImage(bottomBorder, (Game.GAME_WIDHT - bottomBorder.getWidth() / 2) / 2, Game.GAME_HEIGHT - bottomBorder.getHeight() / 2 - 170, bottomBorder.getWidth() / 2, bottomBorder.getHeight() / 2, null);

        g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 1.0f)); // Restaura a opacidade para 1.0
    }

    public void draw(Graphics g) {
        // Fundo com opacidade
//      g.drawImage(gameoverBackground, 0, 0, null);
//    g.drawImage(gameoverGif.getImage(), 0, 0, Game.GAME_WIDHT, Game.GAME_HEIGHT, null);
        g.setColor(new Color(0, 0, 0, (int) (alpha * 190))); // Alpha vai de 0 a 1, multiplicado por 255
        g.fillRect(0, 0, Game.GAME_WIDHT, Game.GAME_HEIGHT);

        // Desenha as bordas
        drawBorders(g);

        // Texto Game Over centralizado com moldura
        g.setFont(traianFont);
        g.setColor(new Color(1.0f, 1.0f, 1.0f, alpha)); // Texto branco com opacidade
        String gameOverText = "Você Morreu";
        int textWidth = g.getFontMetrics().stringWidth(gameOverText);
        int textX = (Game.GAME_WIDHT - textWidth) / 2;
        int textY = 200;

        // Moldura ao redor do texto
//    g.drawRect(textX - 20, textY - 60, textWidth + 40, 80);
        g.drawString(gameOverText, textX, textY);

        // Desenha os botões com hover
        drawButton(g, playAgainButton, "Jogar de Novo", playAgainHover);
        drawButton(g, checkScoreButton, "Score", checkScoreHover);
        drawButton(g, mainMenuButton, "Menu Principal", mainMenuHover);

        // Incrementa a opacidade para o efeito de fade-in
        if (alpha < 1.0f) {
            alpha += FADE_INCREMENT;
            if (alpha > 1.0f) {
                alpha = 1.0f;
            }
        }
    }

    private void drawButton(Graphics g, Rectangle button, String text, boolean hover) {
        g.setFont(traianFont.deriveFont(Font.PLAIN, 30)); // Ajusta tamanho da fonte

        // Cor de fundo do botão
        if (hover) {
            g.setColor(Color.GRAY); // Cor ao passar o mouse por cima
        } else {
            g.setColor(Color.WHITE); // Cor padrão
        }
        g.fillRect(button.x, button.y, button.width, button.height);

        // Cor do texto
        g.setColor(Color.BLACK);

        // Centralizar o texto no botão
        FontMetrics fm = g.getFontMetrics();
        int textWidth = fm.stringWidth(text);
        int textX = button.x + (button.width - textWidth) / 2; // Centraliza horizontalmente
        int textY = button.y + (button.height - fm.getHeight()) / 2 + fm.getAscent(); // Centraliza verticalmente

        g.drawString(text, textX, textY);
    }

    public void resetFadeIn() {
        alpha = 0f; // Reseta o valor de alpha para 0, reiniciando o efeito de fade-in
    }

    public void mouseMoved(MouseEvent e) {
        // Detecta quando o mouse está sobre os botões e altera o estado de hover
        playAgainHover = playAgainButton.contains(e.getPoint());
        checkScoreHover = checkScoreButton.contains(e.getPoint());
        mainMenuHover = mainMenuButton.contains(e.getPoint());
    }

    public void mousePressed(MouseEvent e) {
        if (playAgainButton.contains(e.getPoint())) {
            playing.resetAll();
            playing.setGameState(GameState.PLAYING);
            resetFadeIn();
        } else if (checkScoreButton.contains(e.getPoint())) {
            GameState.state = GameState.OPTIONS;
//            int usuarioId = playing.getGame().getUsuarioId();
//            conectar conexao = new conectar();
//            GameStatistics stats = game.getStatistics(); // Obter estatísticas acumuladas
//            telaScore.carregarEstatisticas(usuarioId);
            playing.resetAll();
            resetFadeIn();
        } else if (mainMenuButton.contains(e.getPoint())) {
            playing.getGame().getAudioPlayer().stopAllSongs();
            playing.getGame().getAudioPlayer().playSong(AudioPlayer.MENU_1);
            playing.resetAll(); // Aqui, certifique-se de que resetAll não afete GameStatistics
            playing.setGameState(GameState.MENU);
        }
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            playing.resetAll();
            GameState.state = GameState.MENU;
        }
    }
}

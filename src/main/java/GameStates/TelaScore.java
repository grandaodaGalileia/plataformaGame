package GameStates;

import com.mycompany.plataformagame.Game;
import conecta.Estatisticas;
import conecta.conectar;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.swing.ImageIcon;
import utilz.LoadSave;

public class TelaScore {

    private Game game;
    private Rectangle mainMenuButton;  // Botão de voltar ao menu
    private boolean mainMenuHover;     // Hover do botão
    private Font traianFont;           // Fonte personalizada
    private BufferedImage background, janelaScore;  // Imagem de fundo
    private ImageIcon characterIdleGif;  // GIF do personagem

    private int danoRecebido;
    private int danoCausado;
    private int curaRealizada;
    private int inimigosAbatidos;
    private int almasColetadas;
    private int mortes;
    private int usuarioId;

    private conectar dbConexao;
    private GameStatistics gameStats;
    private Estatisticas estatisticas;
    
    private boolean estatisticasCarregadas = false;

    public TelaScore(Game game, GameStatistics gameStats, Estatisticas estatisticas) {
        this.game = game;
        this.gameStats = gameStats;
        this.estatisticas = estatisticas;
        this.dbConexao = game.getDbConexao();
        loadFont();
        loadImgs();
        setupButtons();
    }

    public void carregarEstatisticas(int usuarioId) {
        System.out.println("ENTORU NO METODO DENTRO DA TELASCORE");
        this.estatisticas = dbConexao.obterEstatisticas(usuarioId); // Usa o dbConexao inicializado no construtor
        if (this.estatisticas != null) {
            this.danoRecebido = this.estatisticas.getDanoRecebido();
            System.out.println("DANO RECEBIDO: "+estatisticas.getDanoRecebido());
            this.danoCausado = this.estatisticas.getDanoCausado();
            this.inimigosAbatidos = this.estatisticas.getInimigosAbatidos();
            this.almasColetadas = this.estatisticas.getAlmasColetadas();
            this.mortes = this.estatisticas.getMortes();
            System.out.println("QUANTAS MORTES TEM NESSA PORRA?: " + this.mortes);
        } else {
            System.out.println("Erro: Estatísticas não encontradas para o usuário com ID: " + usuarioId);
        }
    }

    private void loadImgs() {
        background = LoadSave.GetSpriteAtlas(LoadSave.GAMEOVER_BACKGROUND); // Carrega imagem de fundo
        janelaScore = LoadSave.GetSpriteAtlas(LoadSave.JANELA_SCORE);
        characterIdleGif = new ImageIcon("C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\Sword Master Idle 270x111.gif"); // Carrega o GIF do personagem
    }

    private void loadFont() {
        try {
            traianFont = Font.createFont(Font.TRUETYPE_FONT, new File("C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\TrajanPro-Regular.ttf"));
            traianFont = traianFont.deriveFont(Font.PLAIN, 40); // Tamanho da fonte
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setupButtons() {
        int buttonWidth = 350;
        int buttonHeight = 50;
        int x = (Game.GAME_WIDHT - buttonWidth) / 2; // Centraliza horizontalmente
        int yStart = Game.GAME_HEIGHT - 100;         // Posição do botão no final da tela

        mainMenuButton = new Rectangle(x, yStart, buttonWidth, buttonHeight);
    }

    public void update() {
        if (!estatisticasCarregadas) {
        carregarEstatisticas(usuarioId);
        estatisticasCarregadas = true;
    }
    }

    public void draw(Graphics g) {
        g.drawImage(background, 0, 0, Game.GAME_WIDHT, Game.GAME_HEIGHT, null);
        g.drawImage(janelaScore, 0, 0, Game.GAME_WIDHT, Game.GAME_HEIGHT, null);
        g.drawImage(characterIdleGif.getImage(), Game.GAME_WIDHT / 2 - 220, Game.GAME_HEIGHT / 2 - 130,
                (int) (270 * 2.5), (int) (111 * 2.5), null);

        g.setFont(traianFont.deriveFont(Font.PLAIN, 30)); // Ajusta o tamanho da fonte
        g.setColor(Color.WHITE);

        // Atualize os valores diretamente da instância compartilhada
        g.drawString("Dano Recebido: " + estatisticas.getDanoRecebido(), Game.GAME_WIDHT / 2 + 150, Game.GAME_HEIGHT / 2 - 60);
        g.drawString("Dano Causado: " + estatisticas.getDanoCausado(), Game.GAME_WIDHT / 2 + 150, Game.GAME_HEIGHT / 2);
        g.drawString("Inimigos Abatidos: " + estatisticas.getInimigosAbatidos(), Game.GAME_WIDHT / 2 + 150, Game.GAME_HEIGHT / 2 + 120);
        g.drawString("Almas Coletadas: " + estatisticas.getAlmasColetadas(), Game.GAME_WIDHT / 2 + 150, Game.GAME_HEIGHT / 2 + 180);
        g.drawString("Mortes: " + estatisticas.getMortes(), Game.GAME_WIDHT / 2 + 150, Game.GAME_HEIGHT / 2 + 240);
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

    public void mouseMoved(MouseEvent e) {
        mainMenuHover = mainMenuButton.contains(e.getPoint());  // Verifica se o mouse está sobre o botão
    }

    public void mousePressed(MouseEvent e) {
        if (mainMenuButton.contains(e.getPoint())) {
            GameState.state = GameState.MENU;  // Volta para o menu principal
        }
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            GameState.state = GameState.MENU;  // Volta para o menu principal ao pressionar ESC
        }
    }
}
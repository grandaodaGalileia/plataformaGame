package GameStates;

import Ui.MenuButton;
import com.mycompany.plataformagame.Game;
import java.awt.Color;
import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.util.Timer;
import java.util.TimerTask;
import java.util.Random;
import java.awt.Font;
import java.awt.FontFormatException;
import java.io.File;
import java.io.IOException;

public class LoadingScreen extends State implements Statemethods {
    
    public LoadingScreen(Game game, String gifPath) {
        super(game);
        loadingGif = new ImageIcon(gifPath);
        startLoading();
        loadFont(); // Carregar a fonte no construtor
    }
    
    private ImageIcon loadingGif;
    private boolean isLoadingComplete = false;
    private Timer timer;
    private long loadingStartTime;
    private static final long LOADING_TIME = 6000; // Tempo total de carregamento em milissegundos
    private int gifX; // Variável de instância para a posição X do GIF
    private int gifY; // Variável de instância para a posição Y do GIF

    private Random random = new Random();
    private String currentPhrase;
    private static final String[] PHRASES = {
        "Agarrar-se as paredes pode te salvar.",
        "Os habitantes do subterrâneo são perigosos, não confie neles.",
        "Você pode pular enquanto estiver caindo.",
        "A grande cidade Vitoriana foi construída à 200 anos após o Colapso.",
        "Colete almas suficientes para comprar novas habilidades."
    };

    private float alpha = 0f; // Variável para controlar a opacidade da frase
    private final float FADE_INCREMENT = 0.01f; // Incremento da opacidade por atualização
    private Font traianFont; // Variável para armazenar a fonte Trajan Pro

    private String getRandomPhrase() {
        int index = random.nextInt(PHRASES.length);
        return PHRASES[index];
    }

    

    private void loadFont() {
        try {
            // Caminho para a fonte Trajan Pro
            traianFont = Font.createFont(Font.TRUETYPE_FONT, new File(
                    "C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\TrajanPro-Regular.ttf"));
            traianFont = traianFont.deriveFont(Font.PLAIN, 20); // Definindo o tamanho da fonte
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
    }

    protected void startLoading() {
        if(GameState.state == GameState.LOADING){
        reset();
        isLoadingComplete = false; 
        
        loadingStartTime = System.currentTimeMillis();
        currentPhrase = getRandomPhrase();
        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                isLoadingComplete = true;
                GameState.state = GameState.PLAYING;
            }
        }, LOADING_TIME);
    }
    }
    
    public void finishLoading() {
    game.getPlaying().finishLoadScreen();
}


    @Override
    public void draw(Graphics g) {
        
        // Desenha uma tela preta
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, Game.GAME_WIDHT, Game.GAME_HEIGHT);
        g.setColor(Color.WHITE);

        // Desenha o GIF no centro da tela
        gifX = (Game.GAME_WIDHT - loadingGif.getIconWidth()) / 2;
        gifY = (Game.GAME_HEIGHT - loadingGif.getIconHeight()) / 2;
        g.drawImage(loadingGif.getImage(), gifX, gifY, null);
        

        drawLoadingBar(g);
        
        // Define a fonte como Trajan Pro
        g.setFont(traianFont);

        // Define a cor da frase com base na opacidade
        g.setColor(new Color(1.0f, 1.0f, 1.0f, alpha)); // Cor branca com alpha

        // Centraliza a frase
        int phraseWidth = g.getFontMetrics().stringWidth(currentPhrase);
        int phraseX = (Game.GAME_WIDHT - phraseWidth) / 2;

        g.drawString(currentPhrase, phraseX, gifY + 100 + loadingGif.getIconHeight() + 50);
        
        // Incrementa a opacidade para o efeito de fade in
        if (alpha < 1.0f) {
            alpha += FADE_INCREMENT;
            if (alpha > 1.0f) {
                alpha = 1.0f; // Garante que alpha não ultrapasse 1.0
            }
        }
    }

    private void drawLoadingBar(Graphics g) {
        long elapsedTime = System.currentTimeMillis() - loadingStartTime;
        float progress = Math.min(elapsedTime / (float) LOADING_TIME, 1.0f); // Normaliza o progresso (0 a 1)

        // Define a posição e o tamanho da barra de carregamento
        int barWidth = 300;
        int barHeight = 30;
        int x = (Game.GAME_WIDHT - barWidth) / 2;
        int y = gifY + loadingGif.getIconHeight() + 20; // Posição abaixo do GIF

        // Desenha a barra de fundo (preto)
        g.setColor(Color.BLACK);
        g.fillRect(x, y, barWidth, barHeight);

        // Desenha a parte preenchida da barra (branco)
        g.setColor(Color.WHITE); //Branco
        g.fillRect(x, y, (int) (barWidth * progress), barHeight);
    }
    
    public void reset() {
    // Redefine as variáveis ao estado inicial
    isLoadingComplete = false;
    loadingStartTime = 0; // Reinicia o tempo de início para a barra de carregamento
    alpha = 0f; // Resetar a opacidade da frase
    currentPhrase = getRandomPhrase(); // Seleciona uma nova frase aleatória
    
    // Reinicia o timer
    if (timer != null) {
        timer.cancel(); // Cancela o timer anterior, se existir
    }
    timer = new Timer(); // Cria um novo Timer
}

    @Override
    public void update() {
    }
    
    public boolean IsLoadingComplete(){
        return isLoadingComplete;
    }

    @Override
    public void keyPressed(java.awt.event.KeyEvent e) {
        // Não faz nada durante a tela de carregamento
    }

    @Override
    public void keyReleased(java.awt.event.KeyEvent e) {
        // Não faz nada durante a tela de carregamento
    }

    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        // Não faz nada durante a tela de carregamento
    }

    @Override
    public void mousePressed(java.awt.event.MouseEvent e) {
        // Não faz nada durante a tela de carregamento
    }

    @Override
    public void mouseReleased(java.awt.event.MouseEvent e) {
        // Não faz nada durante a tela de carregamento
    }

    @Override
    public void mouseMoved(java.awt.event.MouseEvent e) {
        // Não faz nada durante a tela de carregamento
    }
}

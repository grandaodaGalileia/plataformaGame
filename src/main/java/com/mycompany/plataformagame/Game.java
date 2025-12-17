package com.mycompany.plataformagame;

import Audio.AudioPlayer;
import GameStates.GameState;
import static GameStates.GameState.LOADING;
import static GameStates.GameState.MENU;
import static GameStates.GameState.PLAYING;
import static GameStates.GameState.QUIT;
import GameStates.GameStatistics;
import GameStates.LoadingScreen;
import GameStates.LoginScreen;
import GameStates.Menu;
import GameStates.Playing;
import GameStates.TelaScore;
import conecta.Estatisticas;
import conecta.conectar;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import utilz.LoadSave;
//import telasJogo.TelaScore;

public class Game implements Runnable {

    private GameJanela gameJanela;
    private GamePanel gamePanel;
    private TelaScore telaScore;
    private Thread gameThread;
    private final int FPS_SET = 120;
    private final int UPS_SET = 200;
    private boolean optionsOpened = false;

    private Playing playing;
    private Menu menu;
    private TelaScore score;
    private LoadingScreen loadingScreen;
    private LoginScreen loginScreen;
    private AudioPlayer audioPlayer;
    private GameStatistics statistics;
    private Estatisticas estatisticas;
    private conectar dbConexao;
    private int usuarioId;

    private boolean estatisticasCarregadas = false;

    public final static int TILES_DEFAULT_SIZE = 32;
    public final static float SCALE = 2.5f;
    public final static int TILES_IN_WIDHT = 18;
    public final static int TILES_IN_HEIGHT = 10;
    public final static int TILES_SIZE = (int) (TILES_DEFAULT_SIZE * SCALE);
    public final static int GAME_WIDHT = TILES_SIZE * TILES_IN_WIDHT;
    public final static int GAME_HEIGHT = TILES_SIZE * TILES_IN_HEIGHT;

    public Game() {
        System.out.println("Inicializando jogo...");
        initClasses();
        loginScreen = new LoginScreen(this);
        loadingScreen = new LoadingScreen(this,
                "C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\gif_carregamento.gif");
        menu = new Menu(this, "C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\backgrond_menu.gif",
                "C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\backgrond_menu.gif", statistics);
        dbConexao = new conectar();
        estatisticas = dbConexao.obterEstatisticas(usuarioId);
        playing = new Playing(this, gamePanel);
        telaScore = new TelaScore(this, statistics, estatisticas);
        gamePanel = new GamePanel(this);
        gameJanela = new GameJanela(gamePanel);
        gamePanel.setFocusable(true);
        gamePanel.requestFocus();
        gamePanel.setLayout(null); // Para garantir o layout absoluto
        gamePanel.add(loginScreen);

        gamePanel.setFocusable(true);
        gamePanel.requestFocus();

        loginScreen.setBounds(0, 0, GAME_WIDHT, GAME_HEIGHT);

        this.statistics = new GameStatistics();

        gamePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (GameState.state == GameState.OPTIONS) {
                    score.mousePressed(e);
                }
            }
        });

        gamePanel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                if (GameState.state == GameState.OPTIONS) {
                    score.mouseMoved(e);
                }
            }
        });

        startGameLoop();
    }

    private void initClasses() {
        audioPlayer = new AudioPlayer();
        score = new TelaScore(this, statistics, estatisticas);
        playing = new Playing(this, gamePanel);
    }

    private void startGameLoop() {
        gameThread = new Thread(this);
        gameThread.start(); // Inicia a thread

    }

    public void update() {
        switch (GameState.state) {
            case MENU:
                loginScreen.setVisible(false);
                menu.update();
                resetOptionsOpened();
                estatisticasCarregadas = false;
                break;
            case LOADING:
                loadingScreen.update();
                estatisticasCarregadas = false;
                break;
            case PLAYING:
                loginScreen.setVisible(false);
                playing.update();
                estatisticasCarregadas = false;
                break;
            case LOGIN:
                loginScreen.setVisible(true);
                estatisticasCarregadas = false;
                break;
            case OPTIONS:
                if (!estatisticasCarregadas) {
                    telaScore.carregarEstatisticas(usuarioId);
                    estatisticasCarregadas = true;
                }
                break;
            case QUIT:
            default:
                System.exit(0);
                break;
        }
    }

    public void resetOptionsOpened() {
        optionsOpened = false; // Chame isso quando quiser fechar a janela e reabrir se necessário
    }

    public void render(Graphics g) {
        switch (GameState.state) {
            case MENU:
                menu.draw(g);
                break;
            case LOADING:
                loadingScreen.draw(g);
                break;
            case PLAYING:
                playing.draw(g);
                break;
            case LOGIN:
                break;
            case OPTIONS:
                telaScore.draw(g);
            default:
                break;
        }
    }

    @Override
    public void run() { //Loop do game pra gerar suavidade

        double timePerFrame = 1000000000.0 / FPS_SET;
        double timePerUpdate = 1000000000.0 / UPS_SET;
        long previousTime = System.nanoTime();

        int frames = 0;
        int updates = 0;
        long lastCheck = System.currentTimeMillis();

        double deltaU = 0;
        double deltaF = 0;

        while (true) {
            long currentTime = System.nanoTime();

            deltaU += (currentTime - previousTime) / timePerUpdate;
            deltaF += (currentTime - previousTime) / timePerFrame;
            previousTime = currentTime;

            if (deltaU >= 1) {
                update();
                updates++;
                deltaU--;
            }

            if (deltaF >= 1) {
                gamePanel.repaint();
                frames++;
                deltaF--;
            }

            if (System.currentTimeMillis() - lastCheck >= 1000) {
                lastCheck = System.currentTimeMillis();
                System.out.println("FPS: " + frames + " | UPS: " + updates);
                frames = 0;
                updates = 0;
            }
        }
    }

    public void windowFocusLost() {  //metodo para parar o personagem caso a tela seja minimizada
        if (GameState.state == GameState.PLAYING) {
            playing.getPlayer().resetDirBooleans();
        }
    }

    public LoadingScreen getLoadingScreen() {
        return loadingScreen;
    }

    public void setLoadingScreen(LoadingScreen loadingScreen) {
        this.loadingScreen = loadingScreen;
    }

    public Menu getMenu() {
        return menu;
    }

    public Playing getPlaying() {
        return playing;
    }

    public TelaScore getTelaScore() {
        return score;
    }

    public AudioPlayer getAudioPlayer() {
        return audioPlayer;
    }

    public GameStatistics getStatistics() {
        return this.statistics;
    }

    public void setStatistics(GameStatistics statistics) {
        this.statistics = statistics;
    }

    public void setUsuarioId(int usuarioId) {
        this.usuarioId = usuarioId;
    }

    public int getUsuarioId() {
        return usuarioId;
    }

    public Estatisticas getEstatisticas() {
        return estatisticas;
    }

    public conectar getDbConexao() {
        if (dbConexao == null) {
            dbConexao = new conectar(); // Garante que a conexão será criada se for nula
        }
        return dbConexao;
    }

}

package GameStates;

import conecta.conectar;
import com.mycompany.plataformagame.Game;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.border.LineBorder;
import utilz.LoadSave;

public class LoginScreen extends JPanel {

    private final Game game;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JLabel titleLabel, usernameLabel, passwordLabel;
    private JLabel messageLabel;
    private JButton loginButton;
    private JButton registerButton;
    private Image backgroundImage;
    private Font traianFont;
    private BufferedImage imageLogin;
    private ImageIcon MenuGif;

    public LoginScreen(Game game) {
        this.game = game;
        setLayout(null);
        loadImgs();
        loadFont();

        titleLabel = new JLabel("Título do Jogo");
        titleLabel.setFont(traianFont.deriveFont(48f));
        titleLabel.setBounds(0, -100, Game.GAME_WIDHT, 50);
        titleLabel.setHorizontalAlignment(JLabel.CENTER);
        titleLabel.setForeground(Color.WHITE);
        add(titleLabel);

        messageLabel = new JLabel();
        messageLabel.setFont(traianFont.deriveFont(16f));
        messageLabel.setBounds(Game.GAME_WIDHT / 2 - 150, Game.GAME_HEIGHT / 2 + 170, 300, 30);
        messageLabel.setHorizontalAlignment(JLabel.CENTER);
        messageLabel.setForeground(Color.RED); // Mensagem de erro
        add(messageLabel);

        usernameLabel = new JLabel("Nome de usuário:");
        usernameLabel.setFont(traianFont);
        usernameLabel.setBounds(Game.GAME_WIDHT / 2 - 150, Game.GAME_HEIGHT / 2 - 50, 300, 30);
        usernameLabel.setForeground(Color.WHITE);
        add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(Game.GAME_WIDHT / 2 - 150, Game.GAME_HEIGHT / 2 - 20, 300, 30); // Aumentado
        add(usernameField);

        passwordLabel = new JLabel("Senha:");
        passwordLabel.setFont(traianFont);
        passwordLabel.setBounds(Game.GAME_WIDHT / 2 - 150, Game.GAME_HEIGHT / 2 + 20, 300, 30);
        passwordLabel.setForeground(Color.WHITE);
        add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(Game.GAME_WIDHT / 2 - 150, Game.GAME_HEIGHT / 2 + 50, 300, 30); // Aumentado
        add(passwordField);

        loginButton = createStyledButton("Login");
        loginButton.setBounds(Game.GAME_WIDHT / 2 - 80, Game.GAME_HEIGHT / 2 + 100, 160, 40); // Aumentado
        loginButton.setFont(traianFont.deriveFont(20f)); // Fonte maior
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                System.out.println("Botão clicado");

                int authResult = authenticate(username, password);
                if (authResult > 0) { // Login bem-sucedido
                    game.setUsuarioId(authResult); // Salva o ID do usuário no objeto Game
                    GameState.state = GameState.MENU; // Troca para o estado MENU
                } else if (authResult == 0) {
                    messageLabel.setText("Credenciais inválidas.");
                    messageLabel.setForeground(Color.WHITE);
                } else if (authResult == -1) {
                    messageLabel.setText("Usuário não encontrado. Por favor, registre-se.");
                    messageLabel.setForeground(Color.WHITE);
                }

                messageLabel.setFont(traianFont.deriveFont(20f));
                messageLabel.setBounds(Game.GAME_WIDHT / 2 - 300, Game.GAME_HEIGHT / 2 + 200, 600, 30);
            }
        });
        add(loginButton);

        registerButton = createStyledButton("Registrar");
        registerButton.setBounds(Game.GAME_WIDHT / 2 - 80, Game.GAME_HEIGHT / 2 + 150, 160, 40);
        registerButton.setFont(traianFont.deriveFont(20f)); // Fonte maior
        registerButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText();
                String password = new String(passwordField.getPassword());
                System.out.println("Botão de registro clicado");

                if (!username.isEmpty() && !password.isEmpty()) {
                    if (registerUser(username, password)) {
                        messageLabel.setText("Usuário cadastrado com sucesso!");
                        messageLabel.setForeground(Color.WHITE);
                    } else {
                        messageLabel.setText("Falha ao cadastrar usuário! Nome já em uso ou erro no banco de dados.");
                        messageLabel.setForeground(Color.WHITE);
                    }
                } else {
                    messageLabel.setText("Preencha todos os campos para se registrar!");
                    messageLabel.setForeground(Color.WHITE);
                }
                messageLabel.setFont(traianFont.deriveFont(20f));
                messageLabel.setBounds(Game.GAME_WIDHT / 2 - 300, Game.GAME_HEIGHT / 2 + 200, 600, 30);
            }
        });
        add(registerButton);
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        button.setBackground(Color.WHITE);
        button.setForeground(Color.BLACK);
        button.setBorder(new LineBorder(Color.BLACK, 2, true)); // Borda arredondada
        button.setFocusPainted(false);
        return button;
    }

    private boolean registerUser(String username, String password) {
        conectar conexao = new conectar();
        try {
            conexao.cadastrarUsuarioComEstatisticas(username, password);
            return true; // Cadastro bem-sucedido
        } catch (Exception e) {
            e.printStackTrace();
            return false; // Erro no cadastro
        }
    }

    private void loadFont() {
        try {
            traianFont = Font.createFont(Font.TRUETYPE_FONT, new File(
                    "C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\TrajanPro-Regular.ttf"));
            traianFont = traianFont.deriveFont(Font.PLAIN, 20);
        } catch (FontFormatException | IOException e) {
            e.printStackTrace();
        }
    }

    private void loadImgs() {
        backgroundImage = LoadSave.GetSpriteAtlas(LoadSave.MENU_BACKGROUND);
        imageLogin = LoadSave.GetSpriteAtlas(LoadSave.LOGIN_TITULO);
        MenuGif = new ImageIcon("C:\\Users\\Douglas\\Documents\\plataformaGame(NovosBlocosNaoSolidos)\\plataformaGame\\src\\main\\resources\\backgrond_menu.gif");
    }

    private int authenticate(String username, String password) {
        conectar conexao = new conectar();
        if (conexao.verificaUsuario(username)) { // Método para verificar se o usuário existe
            if (conexao.BuscaLogin(username, password)) {
                return conexao.getUsuarioId(username); // Login bem-sucedido
            } else {
                return 0; // Senha incorreta
            }
        } else {
            return -1; // Usuário não encontrado
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(MenuGif.getImage(), 0, 0, Game.GAME_WIDHT, Game.GAME_HEIGHT, null);
        g.drawImage(imageLogin, 0, 0, Game.GAME_WIDHT, (int)(Game.GAME_HEIGHT/1.5), null);
    }
}

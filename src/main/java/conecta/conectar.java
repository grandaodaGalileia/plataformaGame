
package conecta;
import com.mycompany.plataformagame.Game;
import java.sql.*;

public class conectar {
    // Static indica que o atributo será "estático", ou seja, não mudará

    private static String localBD = "localhost";
    private static String LINK = "jdbc:mysql://" + localBD + ":3306/jogo";
    // LINK é o endereço, onde eta o banco de dados
    private static final String usuario = "root";
    private static final String senha = "";
    //Final indica que o atributo é uma constante
    private Estatisticas estatisticasAtuais;
    private static Connection conexao_MySql;
    
    public Connection connectionMySql() {
    try {
        if (conexao_MySql == null || conexao_MySql.isClosed()) {
            conexao_MySql = DriverManager.getConnection(LINK, usuario, senha);
            System.out.println("Conexão recriada com sucesso.");
        }
    } catch (SQLException e) {
        throw new RuntimeException("Erro ao conectar ao banco de dados.", e);
    }
    return conexao_MySql;
}

    public void consulta(Connection con) {
        try {
            Statement instancia = con.createStatement();
            // Statement (instancia) é uma sessão de conexão no banco. Ex: Executei uma ação e fiz a consulta no banco,tudo isso foi feito em uma sessão
            ResultSet rs = instancia.executeQuery("select login,senha from usuarios");
            System.out.println("Consulta ao banco:");
            while (rs.next()) {
                System.out.println("login: " + rs.getString(1) + " - Senha:" + rs.getString(2));
            }
            con.close();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public boolean BuscaLogin(String login, String senha) {
        Connection con = connectionMySql();
        boolean x = false;
        String sql = "select login, senha from usuarios where login = ? and senha = ?";
        PreparedStatement preparedInstancia;
        try {
            preparedInstancia = con.prepareStatement(sql);
            preparedInstancia.setString(1, login);
            preparedInstancia.setString(2, senha);
            ResultSet rs = preparedInstancia.executeQuery();
            while (rs.next()) {

                String login1 = rs.getString("Login");
                String senha2 = rs.getString("Senha");
                System.out.println("Name: " + login1);
                System.out.println("Email: " + senha2);
                x = true;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return x;
    }

    public String dataBaseSelect(int cod) {
        Connection con = connectionMySql();
        String x = "";
        String sql = "select login, senha, cod from aluno " + "where cod = ?";
        PreparedStatement preparedInstancia;
        try {
            preparedInstancia = con.prepareStatement(sql);
            preparedInstancia.setInt(1, cod);
            ResultSet rs = preparedInstancia.executeQuery();
            while (rs.next()) {
                int code = rs.getInt("cod");
                String name = rs.getString("nome");
                String email = rs.getString("email");
                System.out.println("Cod: " + code);
                System.out.println("Name: " + name);
                System.out.println("Email: " + email);
                x = name;
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
        return x;
    }

    public void cadastrarUsuarioComEstatisticas(String login, String senha) {
    Connection con = connectionMySql();
    String sqlUsuario = "INSERT INTO usuarios (login, senha) VALUES (?, ?)";
    String sqlEstatisticas = "INSERT INTO estatisticas (usuario_id, dano_recebido, dano_causado, cura_realizada, inimigos_abatidos, almas_coletadas, mortes) "
                             + "VALUES (?, 0, 0, 0, 0, 0, 0)";
    try (PreparedStatement psUsuario = con.prepareStatement(sqlUsuario, Statement.RETURN_GENERATED_KEYS)) {
        // Inserir usuário
        psUsuario.setString(1, login);
        psUsuario.setString(2, senha);
        psUsuario.executeUpdate();

        // Obter o ID do usuário inserido
        ResultSet rs = psUsuario.getGeneratedKeys();
        if (rs.next()) {
            int usuarioId = rs.getInt(1);

            // Inserir estatísticas para o usuário recém-criado
            try (PreparedStatement psEstatisticas = con.prepareStatement(sqlEstatisticas)) {
                psEstatisticas.setInt(1, usuarioId);
                psEstatisticas.executeUpdate();
            }
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
}

    
    public boolean verificaUsuario(String login) {
    Connection con = connectionMySql();
    String sql = "SELECT login FROM usuarios WHERE login = ?";
    try (PreparedStatement preparedInstancia = con.prepareStatement(sql)) {
        preparedInstancia.setString(1, login);
        ResultSet rs = preparedInstancia.executeQuery();
        return rs.next(); // Retorna true se encontrou o usuário
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return false; // Retorna false caso haja um problema
}

    public void atualizarEstatisticas() {
    if (estatisticasAtuais == null) {
        System.out.println("Nenhuma estatística carregada para atualizar.");
        return;
    }

    String query = "UPDATE estatisticas SET dano_recebido = ?, dano_causado = ?, cura_realizada = ?, "
                 + "inimigos_abatidos = ?, almas_coletadas = ?, mortes = ? WHERE usuario_id = ?";
    try (Connection con = connectionMySql();
         PreparedStatement stmt = con.prepareStatement(query)) {
        
        stmt.setInt(1, estatisticasAtuais.getDanoRecebido());
        stmt.setInt(2, estatisticasAtuais.getDanoCausado());
        stmt.setInt(3, estatisticasAtuais.getCuraRealizada());
        stmt.setInt(4, estatisticasAtuais.getInimigosAbatidos());
        stmt.setInt(5, estatisticasAtuais.getAlmasColetadas());
        stmt.setInt(6, estatisticasAtuais.getMortes());
        stmt.setInt(7, estatisticasAtuais.getUsuarioId());
        stmt.executeUpdate();

        System.out.println("Estatísticas atualizadas no banco para o usuário " + estatisticasAtuais.getUsuarioId());
    } catch (SQLException e) {
        e.printStackTrace();
    }
}




    
   public Estatisticas obterEstatisticas(int usuarioId) {
    // Verifica se já existem estatísticas carregadas para este usuário
    if (estatisticasAtuais == null || estatisticasAtuais.getUsuarioId() != usuarioId) {
        Connection con = connectionMySql();
        String sql = "SELECT * FROM estatisticas WHERE usuario_id = ?";
        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, usuarioId);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                estatisticasAtuais = new Estatisticas(
                    rs.getInt("dano_recebido"),
                    rs.getInt("dano_causado"),
                    rs.getInt("cura_realizada"),
                    rs.getInt("inimigos_abatidos"),
                    rs.getInt("almas_coletadas"),
                    rs.getInt("mortes")
                );
                estatisticasAtuais.setUsuarioId(usuarioId); // Ajuste para incluir ID
            } else {
                // Caso não haja registro, inicializa as estatísticas com valores zerados
                System.out.println("Nenhum registro encontrado para o usuário com ID: " + usuarioId);
                estatisticasAtuais = new Estatisticas(0, 0, 0, 0, 0, 0);
                estatisticasAtuais.setUsuarioId(usuarioId);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    return estatisticasAtuais;
}


public class ConnectionFactory {
    private static Connection connection;

    public static Connection getConnection() {
        if (connection == null) {
            try {
                connection = DriverManager.getConnection(LINK, usuario, senha);
            } catch (SQLException e) {
                throw new RuntimeException("Erro ao conectar ao banco", e);
            }
        }
        return connection;
    }
}

    public void closeConnectionMySQL(Connection con) {
        try {
            if (con != null) {
                con.close();
                System.out.println("Fechamento OK");
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ocorreu um problema para encerrar a conexão com o BD.", e);
        }
    }
    
    public int getUsuarioId(String username) {
    Connection con = connectionMySql();
    String sql = "SELECT id FROM usuarios WHERE login = ?";
    try (PreparedStatement preparedInstancia = con.prepareStatement(sql)) {
        preparedInstancia.setString(1, username);
        ResultSet rs = preparedInstancia.executeQuery();
        if (rs.next()) {
            return rs.getInt("id");
        }
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return -1; // Retorna -1 caso o usuário não seja encontrado ou ocorra um erro
}
}


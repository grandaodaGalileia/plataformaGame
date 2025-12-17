
package telasJogo;
import conecta.conectar;
import java.sql.Connection;
import java.util.Scanner;



public class Runner {
    public static void main(String[] args) {   
    conectar obj = new conectar();
    Connection conexao = obj.connectionMySql();
    //classe de conexão default para banco de dados no Java
    System.out.println("Digite o código a buscar no banco:");
    Scanner sc = new Scanner (System.in);
    int code = sc.nextInt();
    String x = obj.dataBaseSelect(code);
    System.out.println(x);
    //obj.dataBaseInsert("Marcelo Ferreira","marcelo123@gmail.com", 3);
    //obj.closeConnectionMySql(conexao);
}
}

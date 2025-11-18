import java.sql.*;
import java.util.Scanner;

public class sistemaestacionamento {
    private static final String URL = "jdbc:mysql://localhost:3306/sistemaestacionamento?useSSL=false&serverTimezone=UTC";
    private static final String USER = "seu_usuario";
    private static final String PASS = "sua_senha";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS);
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Conectado ao banco: " + conn.getCatalog());

            String insertSql = "INSERT INTO tbl_carros (modelo_carro, dono_carro) VALUES (?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insertSql)) {
                while (true) {
                    System.out.print("Modelo do carro (ENTER para sair): ");
                    String modelo = scanner.nextLine().trim();
                    if (modelo.isEmpty()) break;

                    System.out.print("Nome do dono (max 22 chars): ");
                    String dono = scanner.nextLine();
                    if (dono.length() > 22) dono = dono.substring(0, 22);

                    ps.setString(1, modelo);
                    ps.setString(2, dono);
                    ps.executeUpdate();

                    System.out.println("Registro inserido.");
                    mostrarTodos(conn);
                }
            }
            System.out.println("Programa finalizado.");
        } catch (SQLException e) {
            System.err.println("Erro de conexão ou SQL: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void mostrarTodos(Connection conn) throws SQLException {
        String select = "SELECT id_placa, modelo_carro, dono_carro FROM tbl_carros";
        try (Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(select)) {

            System.out.println("Registros em tbl_carros:");
            while (rs.next()) {
                int id = rs.getInt("id_placa");
                String modelo = rs.getString("modelo_carro");
                String dono = rs.getString("dono_carro");
                System.out.printf("%d | %s | %s%n", id, modelo, dono);
            }
            System.out.println("----");
        }
    }
}

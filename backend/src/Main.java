import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Main {
    private static final String URL = "jdbc:mysql://localhost:3306/box_manager";
    private static final String USER = "root";
    private static final String PASS = "";

    public static void main(String[] args) {
        System.out.println("Iniciando el servidor de BoxManager...");
        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            System.out.println("¡Conexión a la base de datos MySQL establecida con éxito!");
        } catch (SQLException e) {
            System.out.println("Atención: No se pudo conectar a la base de datos.");
            System.out.println("Detalle del error: " + e.getMessage());
        }
    }
}

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class ConexionBD {

    // Metodo para conectarse a la base de datos
    public static Connection conectar() {
        Connection conexion = null;

        try {
            // URL de conexión
            String url = "jdbc:mysql://localhost:3310/intergym";
            String usuario = "root";
            String contrasena = "";

            conexion = DriverManager.getConnection(url, usuario, contrasena);
            System.out.println("✅ Conexión exitosa a la base de datos");

        } catch (SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }

        return conexion;
    }

    // Metodo para mostrar todos los usuarios desde la base de datos
    public static void mostrarUsuarios() {
        Connection conexion = conectar();

        if (conexion != null) {
            try {
                // Consulta SQL
                String sql = "SELECT id, nombre_usuario, email, contrasena FROM usuarios";
                Statement stmt = conexion.createStatement();
                ResultSet rs = stmt.executeQuery(sql);

                // Mostrar los resultados
                System.out.println("📋 Lista de usuarios:");
                while (rs.next()) {
                    int id = rs.getInt("id");
                    String nombre_usuario = rs.getString("nombre_usuario");
                    String email = rs.getString("email");
                    String contrasena = rs.getString("contrasena");

                    System.out.println("ID: " + id + " | Nombre: " + nombre_usuario + " | Email: " + email + " | Contraseña: " + contrasena);
                }

                // Cerrar conexión
                rs.close();
                stmt.close();
                conexion.close();
            } catch (Exception e) {
                System.out.println("❌ Error al obtener usuarios: " + e.getMessage());
            }
        }
    }
}

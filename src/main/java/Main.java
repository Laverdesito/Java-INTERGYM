import java.sql.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Connection conexion = ConexionBD.conectar();

        if (conexion == null) {
            System.out.println("No se puede continuar sin conexión a la base de datos.");
            return;
        }

        int opcion;
        do {
            System.out.println("\n=== MENÚ CRUD INTERGYM ===");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Mostrar usuarios");
            System.out.println("3. Actualizar usuario");
            System.out.println("4. Eliminar usuario");
            System.out.println("0. Salir");
            System.out.print("Selecciona una opción: ");
            while (!sc.hasNextInt()) {
                System.out.println("Por favor ingresa un número.");
                sc.next();
            }
            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> crearUsuario(conexion, sc);
                case 2 -> mostrarUsuarios(conexion);
                case 3 -> actualizarUsuario(conexion, sc);
                case 4 -> eliminarUsuario(conexion, sc);
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);

        try {
            conexion.close();
        } catch (SQLException ignored) {}
        sc.close();
    }

    // CREATE
    private static void crearUsuario(Connection conexion, Scanner sc) {
        sc.nextLine(); // limpiar buffer
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Correo: ");
        String correo = sc.nextLine().trim();

        if (nombre.isEmpty() || correo.isEmpty()) {
            System.out.println("⚠️ Nombre y correo son obligatorios.");
            return;
        }

        String sql = "INSERT INTO usuarios (nombre, correo) VALUES (?, ?)";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, correo);
            stmt.executeUpdate();
            System.out.println("✅ Usuario registrado correctamente.");
        } catch (SQLException e) {
            System.out.println("❌ Error al registrar: " + e.getMessage());
        }
    }

    // READ
    private static void mostrarUsuarios(Connection conexion) {
        String sql = "SELECT * FROM usuarios";
        try (Statement stmt = conexion.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("\n=== LISTA DE USUARIOS ===");
            boolean hay = false;
            while (rs.next()) {
                hay = true;
                System.out.println("ID: " + rs.getInt("id") +
                        " | Nombre: " + rs.getString("nombre") +
                        " | Correo: " + rs.getString("correo"));
            }
            if (!hay) System.out.println("No hay usuarios registrados.");
        } catch (SQLException e) {
            System.out.println("❌ Error al mostrar: " + e.getMessage());
        }
    }

    // UPDATE
    private static void actualizarUsuario(Connection conexion, Scanner sc) {
        System.out.print("ID del usuario a actualizar: ");
        while (!sc.hasNextInt()) {
            System.out.println("Por favor ingresa un ID numérico.");
            sc.next();
        }
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Nuevo nombre: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Nuevo correo: ");
        String correo = sc.nextLine().trim();

        if (nombre.isEmpty() || correo.isEmpty()) {
            System.out.println("⚠️ Nombre y correo son obligatorios.");
            return;
        }

        String sql = "UPDATE usuarios SET nombre=?, correo=? WHERE id=?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.setString(2, correo);
            stmt.setInt(3, id);
            int filas = stmt.executeUpdate();
            if (filas > 0) System.out.println("✅ Usuario actualizado correctamente.");
            else System.out.println("⚠️ No se encontró el usuario con ID " + id + ".");
        } catch (SQLException e) {
            System.out.println("❌ Error al actualizar: " + e.getMessage());
        }
    }

    // DELETE
    private static void eliminarUsuario(Connection conexion, Scanner sc) {
        System.out.print("ID del usuario a eliminar: ");
        while (!sc.hasNextInt()) {
            System.out.println("Por favor ingresa un ID numérico.");
            sc.next();
        }
        int id = sc.nextInt();

        String sql = "DELETE FROM usuarios WHERE id=?";
        try (PreparedStatement stmt = conexion.prepareStatement(sql)) {
            stmt.setInt(1, id);
            int filas = stmt.executeUpdate();
            if (filas > 0) System.out.println("🗑️ Usuario eliminado correctamente.");
            else System.out.println("⚠️ No se encontró el usuario con ID " + id + ".");
        } catch (SQLException e) {
            System.out.println("❌ Error al eliminar: " + e.getMessage());
        }
    }
}

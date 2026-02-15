import java.sql.*;

// Escribir la libreira;  // importar la libreria
    public class Main {
    public static void main(String[] args) {
        // Declarar las Variables de conexión

        String url = "jdbc:mysql://localhost:3306/prueba";
        String user = "root";
        String pass = "";
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        // 1. Load Driver (Optional for newer JDBC versions)

        try { // Manejo de Errores Try catch
            // 2. Establecer la conexión e Imprimir
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("Conexión exitosa!");

            // 3. Create Statement
            st = con.createStatement();

            // 4. Execute Query (ELIMINACIÓN)
            System.out.println();
            String sqlDelete = "DELETE FROM estudiantes WHERE id = 6";
            st.executeUpdate(sqlDelete);
            System.out.println("Registro eliminado");

            // 5. Consulta final
            rs = st.executeQuery("SELECT * FROM estudiantes");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " : " + rs.getString("nombre") + " " + rs.getString("correo") + " " + rs.getString("telefono"));
            }

            // 6. Close resources
            // Cerrar el Resultado de la Consulta
            // Cerra el statement
            // Cerrar la conexion a la base de datos e Imprimir
            rs.close();
            st.close();
            con.close();
            System.out.println();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}








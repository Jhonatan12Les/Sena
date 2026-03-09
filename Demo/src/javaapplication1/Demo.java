package javaapplication1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Logger;
import java.util.logging.Level;

public class Demo {

    private static final Logger logger =
            Logger.getLogger(Demo.class.getName());

    public static void main(String[] args) {

        String usuario = "root";
        String pass = "";
        String url = "jdbc:mysql://localhost:3306/demo";

        Connection conexion = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            logger.log(Level.INFO, "Driver cargado correctamente");

            conexion = DriverManager.getConnection(url, usuario, pass);
            logger.log(Level.INFO, "Conexión exitosa");

            st = conexion.createStatement();

           // Insercion de datos
            String insertSQL = 
                "INSERT INTO usuarios (nombre_user, pass_user) VALUES ('PRUEBA','PRUEBA123')";
            st.executeUpdate(insertSQL);

            logger.log(Level.INFO, "Usuario insertado correctamente");

            //Actualizar 
                
            String updateSQL = 
            "UPDATE usuarios SET nombre_user = 'STEVEN' WHERE id_user = 2";

            st.executeUpdate(updateSQL);
    
            logger.log(Level.INFO, "Usuario actualizado correctamente");
            
            //Eliminar
            
            String deleteSQL =
            "DELETE FROM usuarios WHERE id_user = 2";

            st.executeUpdate(deleteSQL);

            logger.log(Level.INFO, "Usuario eliminado correctamente");

            // Leer la consulta
            rs = st.executeQuery("SELECT * FROM usuarios");

            System.out.println("===== LISTA DE USUARIOS =====");

            while (rs.next()) {
                System.out.println("-----------------------------");
                System.out.println("ID: " + rs.getInt("id_user"));
                System.out.println("Usuario: " + rs.getString("nombre_user"));
                System.out.println("Password: " + rs.getString("pass_user"));
            }

        } catch (ClassNotFoundException e) {
            logger.log(Level.SEVERE, "Error al cargar el driver", e);

        } catch (SQLException e) {
            logger.log(Level.SEVERE, "Error en la base de datos", e);

        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (conexion != null) conexion.close();
            } catch (SQLException e) {
                logger.log(Level.SEVERE, "Error al cerrar conexión", e);
            }
        }
    }
}
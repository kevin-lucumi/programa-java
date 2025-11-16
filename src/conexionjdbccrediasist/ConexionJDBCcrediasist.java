/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package conexionjdbccrediasist;

/**
 *
 * @author Kevin
 */
import com.mysql.cj.protocol.Resultset;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
public class ConexionJDBCcrediasist {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        String usuario ="root";
        String password ="";
        String url = "jdbc:mysql://localhost:3306/crediasist";
        Connection conexion;
        Statement statement;
        ResultSet rs;
                
        try {
            // TODO code application logic here
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException ex) {
            System.getLogger(ConexionJDBCcrediasist.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        try {
            conexion = DriverManager.getConnection(url,usuario,password);
            statement = conexion.createStatement();
          
            // ------------------ INSERTAR ------------------
            statement.executeUpdate(
    "INSERT INTO usuario(nombre, apellidos, tip_docum, num_docum, num_celular, correo_elect, ciudad, direccion) " + "VALUES('Kevin','lucumi','C.C','9087654321','3465096840','k.l@hotmail.com','cali','bonilla')");
            
            // ------------------ CONSULTAR ------------------
            rs = statement.executeQuery("SELECT * FROM usuario");
            rs.next();
            do{
                System.out.println(rs.getInt("id_usuario"));
            }while(rs.next());
            
            // ------------------ ACTUALIZAR ------------------
            statement.executeUpdate("UPDATE usuario SET nombre='Juan', apellidos='Ramirez', ciudad='Bogota' WHERE id_usuario=1");
            System.out.println("Usuario actualizado correctamente.");

            // ------------------ ELIMINAR ------------------
            statement.executeUpdate("DELETE FROM usuario WHERE id_usuario=11");
            System.out.println("Usuario eliminado correctamente.");
            
        } catch (SQLException ex) {
            System.getLogger(ConexionJDBCcrediasist.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
}

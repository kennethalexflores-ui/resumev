package proyecto;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
public class claseConexión {
 Connection ccnKF = null;
Statement stKF = null;
public  claseConexión(){
        try 
            { 
                   //En esta parte tenemos que cambiar la ruta en la que se encuentra nuestra base de datos de acces  
                    String rutafile = "C:\\Users\\DELL\\Documents\\Basededatos.accdb";
                String Url = "jdbc:ucanaccess://" + rutafile;
                ccnKF = DriverManager.getConnection(Url);  //Linea que carga el driver

                stKF = ccnKF.createStatement();//Linea que crea la conexion
            } catch (SQLException e) 
                {
                    JOptionPane.showMessageDialog(null, "CONEXION ERRONEA " + e);  
                }
    }
      public Connection getConnection(){
        return ccnKF;
    }
}




import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Db {
    public static Connection connectdb() {
        Connection conn ;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/atuconn", "root", "");
            System.out.println("Connection successful!");
            return conn;
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Db.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex){
            Logger.getLogger(Db.class.getName()).log(Level.SEVERE, "Error closing connection", ex);

        }
       return null;
    }
    
    
}

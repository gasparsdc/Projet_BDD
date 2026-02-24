// Client.java
import javax.naming.InitialContext;
import javax.naming.NamingException;
import gsdc.GestionLivre;

public class Client {
    public static void main(String[] args) {
        try {
            GestionLivre gl = (GestionLivre) new InitialContext().lookup("gsdc.GestionLivre");
            gl.supprimerLivre("444");
            System.out.println("OK.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
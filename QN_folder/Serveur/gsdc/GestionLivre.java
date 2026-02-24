package gsdc;
import jakarta.ejb.Remote;

@Remote
public interface GestionLivre {
    void nouveauLivre(String isbn, String titre);
    void supprimerLivre(String isbn);
    //void emprunter(String isbn);
    //void rendre(String isbn);
}
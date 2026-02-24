package gsdc;
import jakarta.persistence.*;

@Entity
public class Livre {
    @Id public String isbn;
    public String titre;
    public int dispo = 1;
    public Livre() {}
    public Livre(String isbn, String titre) {
        this.isbn = isbn;
        this.titre = titre;
    }
}

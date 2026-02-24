// Serveur/gsdc/GestionLivreBean.java
package gsdc;

import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Stateless
public class GestionLivreBean implements GestionLivre {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void nouveauLivre(String isbn, String titre) {
        if (em.find(Livre.class, isbn) != null) return;
        em.persist(new Livre(isbn, titre));
    }
    
    @Override
    public void supprimerLivre(String isbn) {
        Livre l = em.find(Livre.class, isbn);
        if (l != null) em.remove(l);
    }
    /*
    @Override
    public void emprunter(String isbn) {
        if (em.find(Livre.class, isbn) == null)
            throw new IllegalStateException("Livre introuvable: " + isbn);
    }

    @Override
    public void rendre(String isbn) {
        if (em.find(Livre.class, isbn) == null)
            throw new IllegalStateException("Livre introuvable: " + isbn);
    }*/
}

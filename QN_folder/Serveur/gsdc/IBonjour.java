// chemin : Serveur/gsdc/IBonjour.java
package gsdc;

import jakarta.ejb.Remote;

/**
 * Interface distante pour un EJB Stateless de salutation.
 */
@Remote
public interface IBonjour {
    /**
     * Retourne un message de salutation pour le nom fourni.
     * @param nom le nom de la personne à saluer
     * @return un message "Bonjour, <nom> !"
     */
    String salut(String nom);
    String re_salut();
}

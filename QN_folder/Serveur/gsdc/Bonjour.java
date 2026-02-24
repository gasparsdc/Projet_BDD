// chemin : Serveur/gsdc/Bonjour.java
package gsdc;

import jakarta.ejb.Stateful;

@Stateful(name = "Bonjour")
public class Bonjour implements IBonjour {

    private String dernierNom; // état conversationnel mémorisé par l'instance de bean

    @Override
    public String salut(String nom) {
        if (nom == null || nom.isBlank()) {
            nom = "inconnu";
        }
        this.dernierNom = nom.trim();
        return "Bonjour, " + this.dernierNom + " !";
    }

    @Override
    public String re_salut() {
        String nom = (this.dernierNom == null || this.dernierNom.isBlank()) ? "inconnu" : this.dernierNom;
        return "Re-bonjour, " + nom + " !";
    }
}

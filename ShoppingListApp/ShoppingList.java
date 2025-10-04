package ShoppingListApp;

import java.util.ArrayList;
import java.util.List;

/**
 * Gestionnaire d'une liste de courses.
 */
public class ShoppingList {
    private final List<String> items = new ArrayList<>();

    /**
     * Ajoute un article à la liste.
     * @param item nom de l'article
     */
    public void add(String item) {
        if (item == null || item.trim().isEmpty()) {
            System.out.println("Nom d'article invalide !");
            return;
        }
        items.add(item.trim());
        System.out.println("'" + item + "' ajouté.");
    }

    /**
     * Supprime un article s'il existe.
     * @param item nom de l'article
     * @return true si l'article a été supprimé
     */
    public boolean remove(String item) {
        if (item == null || item.trim().isEmpty()) {
            System.out.println("Nom d'article invalide !");
            return false;
        }
        boolean ok = items.remove(item.trim());
        if (ok) {
            System.out.println("'" + item + "' supprimé.");
        } else {
            System.out.println("'" + item + "' introuvable.");
        }
        return ok;
    }

    /**
     * Vérifie la présence d'un article.
     * @param item nom de l'article
     * @return true si l'article est dans la liste
     */
    public boolean contains(String item) {
        if (item == null || item.trim().isEmpty()) {
            System.out.println("Nom d'article invalide !");
            return false;
        }
        boolean present = items.contains(item.trim());
        if (present) {
            System.out.println("'" + item + "' est dans la liste.");
        } else {
            System.out.println("'" + item + "' n'est pas dans la liste.");
        }
        return present;
    }

    /** Affiche tous les articles numérotés. */
    public void display() {
        System.out.println("\nVotre liste de courses :");
        if (items.isEmpty()) {
            System.out.println("(vide)");
        } else {
            for (int i = 0; i < items.size(); i++) {
                System.out.printf("%2d. %s%n", i + 1, items.get(i));
            }
        }
    }
}

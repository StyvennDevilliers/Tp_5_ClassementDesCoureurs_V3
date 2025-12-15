package btsciel;

import java.io.Serializable;


/**
 * Représente une personne avec des informations de base : nom, prénom et genre.
 * <p>
 * Cette classe est conçue pour être étendue (ex. {@link Coureur}) afin d'ajouter
 * des attributs spécifiques. Elle implémente {@link Serializable} pour
 * permettre la sérialisation des instances.
 * </p>
 *
 * <h4>Champs</h4>
 * <ul>
 *   <li>{@code nom} : le nom de la personne.</li>
 *   <li>{@code prenom} : le prénom de la personne.</li>
 *   <li>{@code genre} : le genre de la personne (voir {@link Genre}).</li>
 * </ul>
 *
 * @author StyvennDevilliers
 * @version 1.0
 */
public class Personne implements Serializable{
    /** Nom de la personne. */
    private  String nom;

    /** Prénom de la personne. */
    private  String prenom;

    /** Genre de la personne (F/M). */
    private  Genre genre;


    /**
     * Retourne le nom de la personne.
     *
     * @return le nom, ou {@code null} si non défini.
     */
    public String getNom() {
        return nom;
    }


    /**
     * Définit le nom de la personne.
     *
     * @param nom le nom à définir (non null recommandé).
     */
    public  void setNom(String nom) {
        this.nom = nom;
    }


    /**
     * Retourne le prénom de la personne.
     *
     * @return le prénom, ou {@code null} si non défini.
     */
    public String getPrenom() {
        return prenom;
    }


    /**
     * Définit le prénom de la personne.
     *
     * @param prenom le prénom à définir (non null recommandé).
     */
    public  void setPrenom(String prenom) {
        this.prenom = prenom;
    }


    /**
     * Retourne le genre de la personne.
     *
     * @return le {@link Genre}, ou {@code null} si non défini.
     */
    public Genre getGenre() {
        return genre;
    }


    /**
     * Définit le genre de la personne.
     *
     * @param genre le {@link Genre} à définir (F/M).
     */
    public  void setGenre(Genre genre) {
        this.genre = genre;
    }
}

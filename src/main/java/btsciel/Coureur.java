package btsciel;


import java.time.LocalTime;


/**
 * Représente un coureur avec son genre, nom, prénom, catégorie et temps enregistré.
 * <p>
 * Cette classe étend {@code Personne} et ajoute des informations spécifiques à la course :
 * <ul>
 *   <li>{@link Genre} : genre du coureur (F/M)</li>
 *   <li>{@link Categorie} : catégorie sportive (M1..M9, ELITE_1, ELITE_2)</li>
 *   <li>{@link LocalTime} : temps chronométré au format HH:mm:ss</li>
 * </ul>
 * </p>
 */
public class Coureur extends Personne  {

    /** Temps chronométré du coureur (HH:mm:ss). */
    private  LocalTime temps;

    /** Catégorie sportive du coureur (M1..M9, ELITE_1, ELITE_2). */
    private  Categorie categorie;


    /**
     * Retourne le temps chronométré du coureur.
     *
     * @return le {@link LocalTime} représentant le temps (HH:mm:ss), ou {@code null} si non défini.
     */
    public LocalTime getTemps() {
        return temps;
    }


    /**
     * Définit le temps chronométré du coureur.
     *
     * @param temps le temps à définir (HH:mm:ss).
     */
    public  void setTemps(LocalTime temps) {
        if (temps == null) {
            throw new IllegalArgumentException("Le temps du coureur ne peut pas être null.");
        }
        this.temps = temps;
    }


    /**
     * Retourne la catégorie sportive du coureur.
     *
     * @return la {@link Categorie} du coureur, ou {@code null} si non définie.
     */
    public Categorie getCategorie() {
        return categorie;
    }


    /**
     * Définit la catégorie sportive du coureur.
     *
     * @param categorie la catégorie à affecter (ex. {@link Categorie#M3}).
     */
    public  void setCategorie(Categorie categorie) {
        if (categorie == null) {
            throw new IllegalArgumentException("La catégorie du coureur ne peut pas être null.");
        }
        this.categorie = categorie;
    }


    /**
     * Construit un coureur avec ses attributs principaux.
     * <p>
     * Les champs hérités de {@code Personne} sont initialisés via les
     * accesseurs dédiés (genre, nom, prénom), puis le temps et la catégorie sont renseignés.
     * </p>
     *
     * @param genre     le {@link Genre} du coureur (F/M).
     * @param nom       le nom du coureur.
     * @param prenom    le prénom du coureur.
     * @param categorie la {@link Categorie} du coureur.
     * @param temps     le {@link LocalTime} représentant le temps (HH:mm:ss).
     */
    public Coureur(Genre genre,String nom ,String prenom ,Categorie categorie,LocalTime temps ) {
        if (genre == null) throw new IllegalArgumentException("Le genre ne peut pas être null.");
        if (nom == null || nom.isBlank()) throw new IllegalArgumentException("Le nom ne peut pas être vide.");
        if (prenom == null || prenom.isBlank()) throw new IllegalArgumentException("Le prénom ne peut pas être vide.");
        if (categorie == null) throw new IllegalArgumentException("La catégorie ne peut pas être null.");
        if (temps == null) throw new IllegalArgumentException("Le temps ne peut pas être null.");

        setGenre(genre);
        setNom(nom);
        setPrenom(prenom);
        setTemps(temps);
        setCategorie(categorie);
    }

}

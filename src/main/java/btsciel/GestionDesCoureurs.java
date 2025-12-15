package btsciel;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;

import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;


/**
 * La classe {@code GestionDesCoureurs} gère une collection de coureurs pour une course.
 * <p>
 * Elle offre des fonctionnalités pour :
 * <ul>
 *   <li>Charger et sauvegarder les coureurs depuis/vers un fichier binaire (sérialisation).</li>
 *   <li>Ajouter, supprimer et consulter les coureurs.</li>
 *   <li>Trier les coureurs par différents critères (nom, prénom, catégorie).</li>
 *   <li>Calculer des différences de temps entre coureurs.</li>
 *   <li>Afficher la liste des coureurs dans un format tabulaire.</li>
 * </ul>
 * </p>
 * @author StyvennDevilliers
 * @version 1.0
 */

public class GestionDesCoureurs {


    /**
     * Liste des coureurs gérée par la classe.
     * <p>
     * Cette liste est statique et partagée par toutes les méthodes.
     * Elle est initialisée vide et remplie via {@link #lectureFichier()} ou {@link #addCoureur(Coureur)}.
     * </p>
     */
    private static ArrayList<Coureur> coureurs = new ArrayList<>();

    /**
     * Chemin du fichier binaire utilisé pour la création des coureurs.
     * <p>
     * Par défaut : {@code "course.bin"} dans le répertoire courant.
     * </p>
     */
    private static final Path path = Paths.get("coureurs.json");

    /**
     * Liste initiale des coureurs gérée par la classe.
     * <p>
     * Cette liste est statique et partagée par toutes les méthodes.
     * Elle est initialisée vide et remplie via {@link #lectureFichier()} ou {@link #addCoureur(Coureur)}.
     * </p>
     */
    private static final ArrayList<Coureur> coureurs_initial = new ArrayList<>();


    /**
     * Retourne la liste interne des coureurs.
     *
     * @return la liste interne {@code coureurs}.
     */
    public static ArrayList<Coureur> getCoureurs() {
        return coureurs;
    }

    /**
     * Retourne la liste interne des coureurs initiale.
     *
     * @return la liste interne {@code coureurs_initial}.
     */
    public static ArrayList<Coureur> getCoureursInitial() {
        return coureurs_initial;
    }


    /**
     * Trie la liste des coureurs par <b>nom</b> en ordre croissant (A → Z).
     */
    public static void sortNomCroissant(){
        coureurs.sort(Comparator.comparing(Coureur::getNom));
    }


    /**
     * Trie la liste des coureurs par <b>nom</b> en ordre décroissant (Z → A).
     */
    public static void sortNomDecroissant() {
        coureurs.sort(Comparator.comparing(Coureur::getNom).reversed());
    }


    /**
     * Trie la liste des coureurs par <b>prénom</b> en ordre décroissant (Z → A).
     */
    public static void sortPrenomDecroissant() {
        coureurs.sort(Comparator.comparing(Coureur::getPrenom).reversed());
    }


    /**
     * Trie la liste des coureurs par <b>prénom</b> en ordre croissant (A → Z).
     */
    public static void sortPrenomCroissant() {
        coureurs.sort(Comparator.comparing(Coureur::getPrenom));
    }


    /**
     * Trie la liste des coureurs par <b>catégorie/classement</b> en ordre croissant.
     */
    public static void sortClassementCroissant() {
        coureurs.sort(Comparator.comparing(Coureur::getCategorie));
    }


    /**
     * Trie la liste des coureurs par <b>catégorie/classement</b> en ordre décroissant.
     */
    public static void sortClassementDecroissant() {
        coureurs.sort(Comparator.comparing(Coureur::getCategorie).reversed());
    }


    /**
     * Ajoute un coureur à la liste.
     *
     * @param coureur l'objet {@code Coureur} à ajouter.
     * @throws NullPointerException si {@code coureur} est {@code null}.
     */
    public static void addCoureur(Coureur coureur) {
        coureurs.add(coureur);
    }


    /**
     * Supprime un coureur de la liste à partir de son numéro.
     *
     * @param numero le numéro du coureur à supprimer.
     * @throws IndexOutOfBoundsException si {@code numero} est inférieur à 1
     *                                   ou supérieur à la taille de la liste.
     */
    public static void deleteCoureur(int numero) {
        coureurs.remove(numero-1);
    }


    /**
     * Sauvegarde la liste des coureurs dans un fichier binaire nommé "courseFinal.bin".
     * @throws IOException si une erreur d'entrée/sortie survient lors de la création du flux
     *                     ou de l'écriture des objets dans le fichier.
     */
    public static void saveCoureur() throws IOException {
        FileWriter fileWriter = new FileWriter("courseFinal.json");
        Gson gson = new GsonBuilder().registerTypeAdapter(LocalTime.class, new LocalDateAdapter()).create();
        gson.toJson(coureurs, fileWriter);
        fileWriter.close();
    }



    /**
     * Calcule la différence de temps entre deux coureurs et la retourne au format {@code "HH:mm:ss"}.
     * @param numero1 le numéro du premier coureur dans la liste
     * @param numero2 le numéro du second coureur dans la liste
     * @return une chaîne représentant la différence de temps au format {@code "HH:mm:ss"}.
     *         Si le second temps est antérieur au premier, la chaîne est préfixée par {@code "-"}.
     *
     * @throws IndexOutOfBoundsException si {@code numero1} ou {@code numero2} ne correspond pas à un index valide.
     * @throws NullPointerException si l'un des objets {@code Coureur} ou de leurs temps est {@code null}.
     */
    public static String getDifference(int numero1 , int numero2) {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");
        Coureur coureur1 = coureurs.get(numero1-1);
        Coureur coureur2 = coureurs.get(numero2-1);
        LocalTime temp1 = coureur1.getTemps();
        LocalTime temp2 = coureur2.getTemps();
        if (temp2.isAfter(temp1)){
            Duration duration = Duration.between(temp1, temp2);
            long difference = duration.toSeconds();
            return dtf.format(LocalTime.ofSecondOfDay(difference));
        }else{
            Duration duration = Duration.between(temp2, temp1);
            long difference = duration.toSeconds();
            return "-" + dtf.format(LocalTime.ofSecondOfDay(difference));
        }
    }


    /**
     * Lit les objets depuis un fichier binaire et les ajoute à la liste
     *
     * @throws IOException              si une erreur d'E/S survient pendant l'ouverture ou la lecture du flux.
     * @throws ClassNotFoundException   si la classe de l'objet désérialisé n'est pas trouvée.
     */
    private void lectureFichier() throws IOException, ClassNotFoundException {
        if (Files.exists(path)) {
            FileReader fr = new FileReader(path.toFile());
            Type type = new TypeToken<ArrayList<Coureur>>(){}.getType();
            Gson gson = new GsonBuilder().registerTypeAdapter(LocalTime.class, new LocalDateAdapter()).create();
            coureurs = gson.fromJson(fr,type);
        }else{
            throw new FileNotFoundException("file not found");
        }
    }


    /**
     * Construit une instance de {@code GestionDesCoureurs} et initialise la liste
     * des coureurs en la remplissant depuis le fichier binaire
     *
     * @throws IOException            si une erreur d'E/S survient lors de l'ouverture/lecture du fichier.
     * @throws ClassNotFoundException si la classe d'un objet désérialisé n'est pas disponible.
     *
     * @see #lectureFichier()
     */
    public GestionDesCoureurs() throws IOException, ClassNotFoundException {
        lectureFichier();
    }

}

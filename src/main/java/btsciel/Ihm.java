package btsciel;


import clavier.In;

import java.io.EOFException;
import java.io.IOException;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Ihm {

    /**
     * Formateur de temps utilisé pour afficher les différences entre coureurs.
     * <p>
     * Format : {@code "HH:mm:ss"}.
     * </p>
     */
    static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("HH:mm:ss");


    /**
     * Point d'entrée du programme de gestion des coureurs.
     * <p>
     * Cette méthode :
     * <ul>
     *   <li>Charge les coureurs depuis le fichier binaire via {@link GestionDesCoureurs}.</li>
     *   <li>Affiche un menu interactif permettant :
     *       <ul>
     *         <li>d'afficher la liste des coureurs,</li>
     *         <li>de trier par nom, prénom ou catégorie (croissant/décroissant),</li>
     *         <li>d'ajouter, supprimer ou modifier un coureur,</li>
     *         <li>de sauvegarder la liste,</li>
     *         <li>de calculer la différence de temps entre deux coureurs,</li>
     *         <li>de quitter le programme.</li>
     *       </ul>
     *   </li>
     * </ul>
     * </p>
     *
     * <h4>Comportement</h4>
     * <ul>
     *   <li>Les saisies sont effectuées via {@code In.readInteger()} et {@code In.readString()}.</li>
     *   <li>Les erreurs de lecture du fichier sont gérées par des blocs {@code try/catch}.</li>
     *   <li>Le programme boucle tant que l'utilisateur ne choisit pas l'option de sortie.</li>
     * </ul>
     *
     * @param args arguments de la ligne de commande (non utilisés).
     */
    public static void main(String[] args) {
        boolean boucle = true;
        try {
            new GestionDesCoureurs();
        } catch (EOFException e) {
            System.err.println("Fin du fichier");
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("Erreur lors de la lecture " + e.getMessage());
        }
        while(boucle) {
            try {
                affichage();
                System.out.println("""
                        
                        ------------------Classement des Coureurs---------------------
                        1   Afficher la liste initial
                        2   Afficher par ordre alphabetique de leur nom croissant (Attention a liste de base est deja trier de base)
                        3   Afficher par ordre alphabetique de leur nom décroissant
                        4   Afficher par ordre alphabetique de leur prénom croissant
                        5   Afficher par ordre alphabetique de leur prénom décroissant
                        6   Afficher par ordre de classement croissant
                        7   Afficher par ordre de classement décroissant
                        8   Ajouter un coureur
                        9   Supprimer un coureur
                        10  Modifier un coureur
                        11  Sauvegarder la liste des coureurs
                        12  Afficher la difference en 2 coureurs
                        13  Fin programme
                        --------------------------------------------------------------
                        
                        """);
                switch (In.readInteger()) {
                    case 1:
                        ArrayList <Coureur> coureurs_initial = GestionDesCoureurs.getCoureursInitial();
                        System.out.println("\n");
                        System.out.printf("%-5s\t%-10s %-10s\t%-12s\t%-7s\t%-10s%-10s\n","Numero","Genre","Nom","Prenom","Categorie","Temps","Delai");
                        for (int i = 0; i < GestionDesCoureurs.getCoureurs().size(); i++) {
                            System.out.printf("%-5s\t%-10s %-10s\t%-12s\t%-7s\t\t%-10s\n",i+1,coureurs_initial.get(i).getGenre(),coureurs_initial.get(i).getNom(),coureurs_initial.get(i).getPrenom(),coureurs_initial.get(i).getCategorie(),dtf.format(coureurs_initial.get(i).getTemps()));
                        }
                        break;
                    case 2:
                        GestionDesCoureurs.sortNomCroissant();
                        affichage();
                        break;
                    case 3:
                        GestionDesCoureurs.sortNomDecroissant();
                        affichage();
                        break;
                    case 4:
                        GestionDesCoureurs.sortPrenomCroissant();
                        affichage();
                        break;
                    case 5:
                        GestionDesCoureurs.sortPrenomDecroissant();
                        affichage();
                        break;
                    case 6:
                        GestionDesCoureurs.sortClassementCroissant();
                        affichage();
                        break;
                    case 7:
                        GestionDesCoureurs.sortClassementDecroissant();
                        affichage();
                        break;
                    case 8:
                        ArrayList<Coureur> coureurs = GestionDesCoureurs.getCoureurs();

                        System.out.println("De quel genre est le joueur ?");
                        System.out.println("Options:");
                        for(Genre g : Genre.values())
                            System.out.println(g);
                        String genre = In.readString().toUpperCase();
                        System.out.println("Résultat:");
                        System.out.println(genre);

                        System.out.println("Quel est le nom du joueur ?");
                        String nom = In.readString().toUpperCase();
                        System.out.println("Résultat:");
                        System.out.printf("%-5s\t%-10s\n",genre,nom);

                        System.out.println("Quel est le prenom du joueur ?");
                        String prenom = In.readString().trim();
                        prenom = prenom.substring(0, 1).toUpperCase() + prenom.substring(1).toLowerCase();
                        System.out.println("Résultat:");
                        System.out.printf("%-5s\t%-10s  %-10s\t\n",genre,nom,prenom);

                        System.out.println("Quel est la categorie du joueur ?");
                        System.out.println("Options:");
                        for(Categorie c : Categorie.values())
                            System.out.println(c);
                        String classement = In.readString().trim();
                        classement = classement.substring(0, 1).toUpperCase() + classement.substring(1);
                        System.out.println("Résultat:");
                        System.out.printf("%-10s %-10s\t%-12s\t%-7s\n",genre,nom,prenom,classement);

                        System.out.println("Quel est le temps du joueur ? (en secondes et maximum 86399)");
                        String temps = In.readString();

                        Coureur coureur = new Coureur(Genre.valueOf(genre.trim()),nom.trim(),prenom.trim(),Categorie.valueOf(classement),LocalTime.ofSecondOfDay(Integer.parseInt(temps.trim())));
                        GestionDesCoureurs.addCoureur(coureur);
                        System.out.println("Résultat Final:");
                        System.out.printf("%-5s\t%-10s %-10s\t%-12s\t%-7s\t\t%-10s\n",coureurs.indexOf(coureur),coureur.getGenre(),coureur.getNom(),coureur.getPrenom(),coureur.getCategorie(),dtf.format(coureur.getTemps()));
                        break;
                    case 9:
                        affichage();
                        System.out.println("\nQuel est le numero/ligne du joueur que vous voulez supprimer ?");
                        int numero = In.readInteger();
                        GestionDesCoureurs.deleteCoureur(numero);
                        break;
                    case 10:
                        affichage();
                        boolean stop = false;
                        do {
                            System.out.println("Quel est le numero/ligne du joueur que vous voulez modifier ?");
                            int numeroedit = In.readInteger();
                            ArrayList<Coureur> coureurs2 = GestionDesCoureurs.getCoureurs();
                            Coureur coureur2 = coureurs2.get(numeroedit - 1);
                            System.out.printf("%-10s\t%-10s  %-10s\t%-14s\t\t\t%-10s\t%-10s\n", numeroedit, coureur2.getGenre(), coureur2.getNom(), coureur2.getPrenom(), coureur2.getCategorie(), dtf.format(coureur2.getTemps()));
                            System.out.println("""
                            
                                Que voulez vous modifier ?
                            1   Genre
                            2   Nom
                            3   Prenom
                            4   Categorie
                            5   Temps
                            6   Fin
                            
                            """);
                            int modification = In.readInteger();
                            switch (modification) {
                                case 1:
                                    System.out.println("Quel est le nouveau genre du coureur ?");
                                    String ge;
                                    int i = 1;
                                    for (Genre g : Genre.values()) {
                                        System.out.printf("%-5s%-5s\n", i, g);
                                        i++;
                                    }
                                    int genre2 = In.readInteger();
                                    switch (genre2) {
                                        case 1:
                                            ge = "F";
                                            break;
                                        case 2:
                                            ge = "M";
                                            break;
                                        default:
                                            ge = "F";
                                    }
                                    coureur2.setGenre(Genre.valueOf(ge));
                                    break;
                                case 2:
                                    System.out.println("Quel est le nouveau nom du coureur ?");
                                    String nom2 = In.readString().trim().toUpperCase();
                                    coureur2.setNom(nom2);
                                    break;
                                case 3:
                                    System.out.println("Quel est le nouveau prenom du coureur ?");
                                    String prenom2 = In.readString().trim();
                                    prenom2 = prenom2.substring(0, 1).toUpperCase() + prenom2.substring(1).toLowerCase();
                                    coureur2.setPrenom(prenom2);
                                    break;
                                case 4:
                                    System.out.println("Quel est la nouvelle categorie du coureur ?");
                                    String classement2;
                                    int j = 1;
                                    for (Categorie c : Categorie.values()) {
                                        System.out.printf("%-5s%-5s\n", j, c);
                                        j++;
                                    }
                                    int categorie = In.readInteger();
                                    switch (categorie) {
                                        case 1:
                                            classement2 = "M1";
                                            break;
                                        case 2:
                                            classement2 = "M2";
                                            break;
                                        case 3:
                                            classement2 = "M3";
                                            break;
                                        case 4:
                                            classement2 = "M4";
                                            break;
                                        case 5:
                                            classement2 = "M5";
                                            break;
                                        case 6:
                                            classement2 = "M6";
                                            break;
                                        case 7:
                                            classement2 = "M7";
                                            break;
                                        case 8:
                                            classement2 = "M8";
                                            break;
                                        case 9:
                                            classement2 = "M9";
                                            break;
                                        case 10:
                                            classement2 = "ELITE_1";
                                            break;
                                        case 11:
                                            classement2 = "ELITE_2";
                                            break;
                                        default:
                                            classement2 = "M1";
                                    }
                                    coureur2.setCategorie(Categorie.valueOf(classement2));
                                    break;
                                case 5:
                                    System.out.println("Quel est le nouveau temps du coureur ? (en secondes)");
                                    String temps2 = In.readString().trim();
                                    coureur2.setTemps(LocalTime.ofSecondOfDay(Integer.parseInt(temps2)));
                                    break;
                                case 6:
                                    coureur2 = coureurs2.get(numeroedit - 1);
                                    stop = true;
                                    break;
                                default:
                                    coureur2 = coureurs2.get(numeroedit - 1);
                            }
                            System.out.printf("\n%-10s\t%-10s  %-10s\t%-14s\t\t\t%-10s\t%-10s\n", numeroedit, coureur2.getGenre(), coureur2.getNom(), coureur2.getPrenom(), coureur2.getCategorie(), dtf.format(coureur2.getTemps()));
                        }while (!stop);
                        break;
                    case 11:
                        GestionDesCoureurs.saveCoureur();
                        break;
                    case 12:
                        affichage();
                        System.out.println("Donnez le numero du premier coureur a comparer.");
                        int numero1 = In.readInteger();
                        System.out.println("Donnez le numero du deuxieme coureur a comparer.");
                        int numero2 = In.readInteger();
                        System.out.println("Difference : " + GestionDesCoureurs.getDifference(numero1,numero2));
                        break;
                    case 13:
                        boucle = false;
                        break;
                    default:
                        System.out.println("Erreur de saisie.");
                }
            } catch (Exception e) {
                System.out.println("Erreur lors de la lecture " + e.getMessage());
            }
        }
    }


    /**
     * Affiche dans la console un tableau formaté listant les coureurs avec leurs informations principales.
     * <h4>Colonnes</h4>
     * <ul>
     *   <li><b>Numero</b> : index d'affichage (i + 1)</li>
     *   <li><b>Genre</b> : {@code Coureur#getGenre()}</li>
     *   <li><b>Nom</b> : {@code Coureur#getNom()}</li>
     *   <li><b>Prenom</b> : {@code Coureur#getPrenom()}</li>
     *   <li><b>Categorie</b> : {@code Coureur#getCategorie()}</li>
     *   <li><b>Temps</b> : {@code Coureur#getTemps()} formaté</li>
     *   <li><b>Delai</b> : différence affichée si disponible (ex. via {@code getDifference(...)})</li>
     * </ul>
     */
    public static void affichage(){
        ArrayList <Coureur> coureurs = GestionDesCoureurs.getCoureurs();
        System.out.println("\n");
        System.out.printf("%-5s\t%-10s %-10s\t%-12s\t%-7s\t%-10s\n","Numero","Genre","Nom","Prenom","Categorie","Temps");
        for (int i = 0; i < GestionDesCoureurs.getCoureurs().size(); i++) {
            System.out.printf("%-5s\t%-10s %-10s\t%-12s\t%-7s\t\t%-10s\n",i+1,coureurs.get(i).getGenre(),coureurs.get(i).getNom(),coureurs.get(i).getPrenom(),coureurs.get(i).getCategorie(),dtf.format(coureurs.get(i).getTemps()));
        }
    }
}

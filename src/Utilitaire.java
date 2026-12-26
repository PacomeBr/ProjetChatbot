import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Utilitaire {

        private static final int NBMOTS_FORME = 5; // nombre maximal de mots-outils pris en compte pour les formes dans l'étape 2

        static public ArrayList<String> lireMotsOutils(String nomFichier) {
                //{}=>{résultat = le vecteur des mots outils construit à partir du fichier nomFichier}
                ArrayList<String> motsOutils = new ArrayList<>();
                try {
                        FileInputStream file = new FileInputStream(nomFichier);
                        Scanner scanner = new Scanner(file);

                        while (scanner.hasNextLine()) {
                                String ligne = scanner.nextLine();
                                motsOutils.add(ligne);
                        }

                        scanner.close();
                } catch (IOException e) {
                        e.printStackTrace();
                }
                return motsOutils;
        }

        static public ArrayList<String> lireReponses(String nomFichier) {
                //{}=>{résultat = le vecteur des réponses construit à partir du fichier nomFichier}
                ArrayList<String> reponses = new ArrayList<>();

                try {
                        FileInputStream file = new FileInputStream(nomFichier);
                        Scanner scanner = new Scanner(file);

                        while (scanner.hasNextLine()) {
                                String ligne = scanner.nextLine();
                                reponses.add(ligne);
                        }

                        scanner.close();
                } catch (IOException e) {
                        e.printStackTrace();
                }
                return reponses;
        }

        static public ArrayList<String> lireQuestionsReponses(String nomFichier) {
                //{}=>{résultat = le vecteur des questions/réponses construit à partir du fichier nomFichier}
                ArrayList<String> questionsReponses = new ArrayList<>();

                try {
                        FileInputStream file = new FileInputStream(nomFichier);
                        Scanner scanner = new Scanner(file);

                        while (scanner.hasNextLine()) {
                                String ligne = scanner.nextLine();
                                questionsReponses.add(ligne);
                        }

                        scanner.close();
                } catch (IOException e) {
                        e.printStackTrace();
                }
                return questionsReponses;


        }

        public static void ecrireFichier(String nomFichier, String chaineAEcrire) {
                //{}=>{la chaîne  chaineAEcrire est écrite après saut de ligne à la suite du fichier nomFichier}
                // true = mode append ? écrit à la suite sans effacer ce qui existe
                try (BufferedWriter writer = new BufferedWriter(new FileWriter(nomFichier, true))) {
                        writer.newLine();
                        writer.write(chaineAEcrire);// ajoute un retour à la ligne
                } catch (IOException e) {
                        e.printStackTrace();
                }
        }


        static private ArrayList<String> decoupeEnMots(String contenu) {
                //{}=>{résultat = le vecteur des mots de la chaîne contenu après pré-traitements divers}
                String chaine = contenu.toLowerCase();
                chaine = chaine.replace('\n', ' ');
                chaine = chaine.replace('?', ' ');
                chaine = chaine.replace('-', ' ');
                chaine = chaine.replace('\'', ' ');
                chaine = chaine.replace('.', ' ');
                chaine = chaine.replace(',', ' ');
                chaine = chaine.replace(':', ' ');
                chaine = chaine.replace(';', ' ');
                chaine = chaine.replace('\'', ' ');
                chaine = chaine.replace('"', ' ');
                chaine = chaine.replace("'", " ");
                chaine = chaine.replace('(', ' ');
                chaine = chaine.replace(')', ' ');
                chaine = chaine.replace('«', ' ');
                chaine = chaine.replace('»', ' ');
                chaine = chaine.replace('’', ' ');
                chaine = chaine.replace('‑', ' ');


                String[] tabchaine = chaine.split(" ");
                ArrayList<String> resultat = new ArrayList<>();

                for (int i = 0; i < tabchaine.length; ++i) {
                        if (!tabchaine[i].equals("")) {
                                resultat.add(tabchaine[i]);
                        }
                }

                return resultat;
        }


        static private boolean existeChaine(ArrayList<String> mots, String mot) {
                //{}=>  {recherche séquentielle de mot dans mots
                // résultat =  true si trouvé et false sinon }
                int i = 0; // Itérateur
                while (i < mots.size() && mots.get(i).compareTo(mot) != 0) { // tant qu'on est pas à la fin
                        //et qu'on a pas trouvé le mot
                        i++; // Avancer
                }
                return i < mots.size(); // Si on s'est arreté avant la fin ca a été trouvé, sinon non
        }


        static private boolean existeChaineDicho(ArrayList<String> lesChaines, String chaine) {
                //{lesChaines (triée dans l'ordre lexicographique)}=>  {recherche dichotomique de chaine dans lesChaines
                // résultat =  true si trouvé et false sinon }
                if (lesChaines.isEmpty()) { //si le vecteur de chaine est vide on retourne false
                        return false;
                } else if (lesChaines.get(lesChaines.size()-1).compareTo(chaine) < 0) { // si le dernier élément des chaines est inferieur (dans l'ordre lexicographique) on retourne false
                        return false;
                } else { //sinon faire une recherche dichotomique
                        int inf = 0, sup = lesChaines.size() - 1;
                        while (inf < sup) {
                                int m = (inf + sup) / 2;
                                if (lesChaines.get(m).compareTo(chaine) >= 0) {
                                        sup = m;
                                } else {
                                        inf = m + 1;
                                }
                        }
                        return lesChaines.get(sup).compareTo(chaine) == 0;
                }
        }

        static public boolean entierementInclus(ArrayList<String> mots, String question) {
                //{mots est trié dans l'ordre lexicographique}=>
                // résultat = true si tous les mots de questions sont dans mots, false sinon
                // remarque : utilise decoupeEnMots et existeChaineDicho}
                ArrayList<String> motsQuestion = decoupeEnMots(question); // Le vecteur de tous les mots de la question
                int i = 0; // Itérateur
                while (i < motsQuestion.size() && existeChaineDicho(mots, motsQuestion.get(i))) { // Tant qu'on n'est pas bout
                        // et que le mot actuel de la
                        // question est dans mots
                        i++; // Avancer
                }
                return i == motsQuestion.size(); // Si on est arrivé au bout, c'est que question est intégralement dans mots,
                // sinon non.
        }


        static private int rechercherChaine(ArrayList<String> lesChaines, String chaine) {
                // {}=>{résultat = l'indice de chaine dans lesChaines si trouvé et -1 sinon }
                int i = 0; //Itérateur
                //recherche séquentielle (vecteur non trié)
                while (i < lesChaines.size() && lesChaines.get(i).compareTo(chaine) != 0) { // tant qu'on n'est pas au bout du vecteur
                        // et que l'on pas trouvé la chaine
                        i++; //avancer
                }
                if (i < lesChaines.size()) { // si on n'est pas au bout du vecteur, on a trouvé, retourner son indice
                        return i;
                } else { // Sinon, non, retourner -1
                        return -1;
                }
        }


        static public void integrerNouvelleQuestionReponse(String question, String reponse, ArrayList<String> formes, Index indexFormes, ArrayList<String> motsOutils, Thesaurus thesaurus) {
                //{la forme de reponse n'existe pas ou n'est pas associée à question dans indexFormes}=>{la forme de reponse est ajoutée à la fin de formes si elle n'y est pas déjà
                // et indexFormes est mis à jour pour tenir compte de cette nouvelle question-réponse
                // remarque 1 : utilise calculForme, rechercherChaine, decoupeEnMots, existeChaineDicho, ajouterSortieAEntree, rechercherSortiePourEntree
                // remarque 2 : seuls les NBMOTS_FORME premiers mots-outils de la question sont pris en compte}
                String formeReponse = calculForme(reponse, motsOutils, thesaurus); // Forme de la réponse
                int indiceForme = Utilitaire.rechercherChaine(formes, formeReponse); // Son indice dans le vecteur formes

                if (indiceForme == -1) { // Si la forme n'est pas présente
                        // Insertion triée pour maintenir l'ordre alphabétique
                        int pos = 0;
                        while (pos < formes.size() && formes.get(pos).compareTo(formeReponse) < 0) { // Tant qu'on n'est pas au bout
                                // Ou là où on doit insérer
                                pos++; // Avancer
                        }
                        formes.add(pos, formeReponse); // Ajouter la forme dans le vecteur, à la bonne place
                        indiceForme = pos; // indice de l'insertion
                }

                // Mise à jour de l'index des formes
                ArrayList<String> motsQuestion = decoupeEnMots(question);
                int i = 0; // Itérateur
                int compteurOutils = 0; // Compteur des mots outils de la réponse

                while (i < motsQuestion.size() && compteurOutils < NBMOTS_FORME) { // Tant qu'on a des mots
                        // Et qu'on peut encore prendre en compte des mots outils
                        String mot = motsQuestion.get(i); // Le mot actuel
                        if (estUnNombre(mot)) mot = "NUM"; // Gérer le cas des nombres dans la forme
                        if (existeChaineDicho(motsOutils, mot)) { // Si c'est un mot outil
                                String outilPositionnee = mot + "_" + compteurOutils; // le mot outil positionné (ex: a_0)
                                indexFormes.ajouterSortieAEntree(outilPositionnee, indiceForme); // ajouter la sortie à l'entrée dans l'index
                                compteurOutils++;
                        }
                        i++; //  Avancer
                }
        }


        static public void IntegrerNouvelleReponse(String reponse, ArrayList<String> reponses, Index indexContenu, ArrayList<String> motsOutils, Thesaurus thesaurus) {
                //{reponse n'est pas présent dans reponses}=>{reponse est ajoutée à la fin de reponses et indexContenu est mis à jour pour tenir compte de cette nouvelle réponse
                // remarque : utilise decoupeEnMots, existeChaineDicho, ajouterSortieAEntree, rechercherSortiePourEntree
                reponses.add(reponse); // Ajouter réponse à la fin du vecteur reponses
                int indiceNouvelleReponse = reponses.size() - 1; // l'indice de cette nouvelle réponse
                ArrayList<String> mots = decoupeEnMots(reponse); // Le vecteur de ses mots

                int i = 0;
                while (i < mots.size()) { // Parcours des mots de la réponse
                        String motActuel = mots.get(i);
                        if (estUnNombre(motActuel)) motActuel = "NUM"; // Gérer le cas des nombres dans la forme
                        if (!existeChaineDicho(motsOutils, motActuel)) { // Si ce n'est pas un mot outils
                                motActuel = thesaurus.rechercherSortiePourEntree(motActuel); // Prise en compte du thésaurus
                                indexContenu.ajouterSortieAEntree(motActuel, indiceNouvelleReponse); // Mettre à jour l'index.
                        }
                        i++;
                }
        }

        static public Index constructionIndexReponses(ArrayList<String> reponses, ArrayList<String> motsOutils, Thesaurus thesaurus) {
                //{}=>{résultat = un index dont les entrées sont les mots des réponses (reponses) absents de motsOutils.
                // et les sorties sont les indices (dans reponses) des réponses les contenant.
                // remarque : utilise existeChaineDicho, decoupeEnMots et ajouterSortieAEntree }
                Index index = new Index();
                int numLigne = 0; // Intérateur
                while (numLigne < reponses.size()) { // Regarder les réponses, ligne après ligne
                        ArrayList<String> ligneActuelle = decoupeEnMots(reponses.get(numLigne)); //
                        int numMotDansLigne = 0;
                        while (numMotDansLigne < ligneActuelle.size()) { // Parcourir la ligne
                                String motActuel = ligneActuelle.get(numMotDansLigne);
                                motActuel = thesaurus.rechercherSortiePourEntree(motActuel);
                                if (!existeChaineDicho(motsOutils, motActuel)) { // Si le mot actuel n'est pas un mot outils
                                        index.ajouterSortieAEntree(motActuel, numLigne); // L'ajouter à l'index
                                }
                                numMotDansLigne++; // Avancer dans la ligne
                        }
                        numLigne++; // Avancer dans le fichier
                }
                return index;
        }


        static void trierChaines(ArrayList<String> v) {
                //{}=>{v est trié dans l'ordre lexicographique }
                int j; // pour faire descendre la bulle
                boolean onAPermute = true; // pour rentrer au moins une fois dans l'itération
                int i = 0;
                // v[0..i-1] trié et v[0..i-1] ≤ v[i..v.size()-1) [invariant]
                while (onAPermute) { // traiter (trier) tant que v[i .. v.size()-1] non trié
                        // 1) faire descendre la bulle du dernier (v.size()-1) jusqu’à i
                        j = v.size() - 1; // commencer la descente au dernier
                        onAPermute = false; // onAPermute passe à true si au moins une permutation
                        while (j > i) { // descente complète jusqu’à i+1 (traite v[i])
                                // si le courant (j) est strictement plus petit que le précédent ...
                                if (v.get(j).compareTo(v.get(j - 1)) < 0) { // ... permuter
                                        String temporaire = v.get(j);
                                        v.set(j, v.get(j - 1));
                                        v.set(j - 1, temporaire);
                                        onAPermute = true; // dire que l'on a permuté (v[i .. v.size()-1] non        //trié)
                                }
                                j = j - 1; // 2) décrémenter j pour la descente de bulle
                        }
                        // v[0..i] trié et v[0..i] ≤ v[i+1..v.size()-1)
                        i = i + 1; // avancer dans v pour trier
                        // v[0..i-1] trié et v[0..i-1] ≤ v[i .. v.size()-1) [invariant]
                }
                // onAPermute = false (v[i .. v.size()-1 trié)
                // v[0..i-1] trié, v[i..v.size()-1) trié et v[0..i-1] ≤ v[i..v.size()-1) => v trié
        }


        static ArrayList<Integer> maxOccurences(ArrayList<Integer> v, int seuil) {
                //{v trié} => {résultat = vecteur des entiers dont le nombre d'occurences
                // est maximal et au moins égal au seuil. Si le nombre d'occurences maximal est inférieur au seuil , un vecteur vide est retourné.
                // Par exemple, si V est [3,4,5,5,5,6,6,8,8,8,12,16,16,20]
                // si seuil<=3 alors le résultat est [5,8].
                // si le seuil>3 alors le résultat est []}
                ArrayList<Integer> occurences = new ArrayList<>(); // vecteur des entiers étant présent assez de fois
                int i = 0;
                while (i < v.size() - seuil + 1) { // Parcourir le vecteur jusqu'à seuil avant la fin.
                        if (v.get(i).compareTo(v.get(i + seuil - 1)) == 0) { // Si l'entier actuel est le même que celui seuil plus loin
                                occurences.add(v.get(i)); // On doit le sauvegarder
                        }
                        i++;
                }
                return occurences;
        }

        static ArrayList<Integer> fusion(ArrayList<Integer> v1, ArrayList<Integer> v2) {
                //{v1 et v2 triés}=>{résultat = vecteur trié fusionnant v1 et v2 sans supprimer les répétitions
                // par exemple si v1 est [4,8,8,10,25] et v2 est [5,8,9,25]
                // le résultat est [4,5,8,8,8,9,10,25,25]}
                ArrayList<Integer> vecteurFusione = new ArrayList<>();
                int indV1 = 0;
                int indV2 = 0;

                // fusionner les deux vecteurs tant qu’un des deux n’est pas vide
                while (indV1 < v1.size() & indV2 < v2.size()) {
                        if (v1.get(indV1) < v2.get(indV2)) { // Trouver le plus petit et l'ajouter, puis augmenter son indice
                                vecteurFusione.add(v1.get(indV1));
                                indV1++;
                        } else {
                                vecteurFusione.add(v2.get(indV2));
                                indV2++;
                        }
                }

                // ajouter ensuite les éléments du vecteur v1 non présent
                while (indV1 < v1.size()) {
                        vecteurFusione.add(v1.get(indV1));
                        indV1++;
                }

                // ajouter ensuite les éléments du vecteur v2 non présent
                while (indV2 < v2.size()) {
                        vecteurFusione.add(v2.get(indV2));
                        indV2++;
                }

                // retourner le vecteur résultat
                return vecteurFusione;
        }


        static String calculForme(String chaine, ArrayList<String> motsOutils, Thesaurus thesaurus) {
                //{}=>{résultat = la concaténation des NBMOTS_FORME premiers mots-outils de chaine séparés par des blancs
                // remarque 1 : utilise decoupeMots et existeChaineDicho
                // remarque 2 : la limitation de la taille des formes permet d'accepter des réponses terminant par des précisions }
                ArrayList<String> motsDansChaine = decoupeEnMots(chaine);
                String result = "";
                int nbMot = 0;
                int i = 0; // itérateur
                while (i < motsDansChaine.size() && nbMot < NBMOTS_FORME) { // Tant qu'il reste des mots dans la chaine
                        // et qu'on en a pas récupérer NBMOTS_FORME
                        String motCourant = motsDansChaine.get(i);
                        motCourant = thesaurus.rechercherSortiePourEntree(motCourant); // Prise en compte des synonymes
                        motCourant = motCourant.toLowerCase();
                        if (estUnNombre(motCourant)) { // verifie si le motsCourant est un nombre
                                motCourant = "NUM";
                        }
                        if (existeChaineDicho(motsOutils, motCourant)) { // Si le mot courant est un mot outil
                                result += motCourant + " "; // Ajouter le mot courant dans la forme
                                nbMot++;
                        }
                        i++; //on avance
                }
                return result;
        }

        static public ArrayList<String> constructionTableFormes(ArrayList<String> reponses, ArrayList<String> motsOutils, Thesaurus thesaurus) {
                //{}=>{résultat = le vecteur de toutes les formes de réponses dans reponses.
                // remarque : utilise calculForme et existeChaine }
                ArrayList<String> tableFormes = new ArrayList<>();
                int i = 0; //itérateur
                while (i < reponses.size()) { // Parcours complete
                        String formeCourante = calculForme(reponses.get(i), motsOutils, thesaurus);
                        if (!existeChaine(tableFormes, formeCourante)) { // Si la forme courante n'existe pas dans la tableForme
                                tableFormes.add(formeCourante); // L'ajouter dans la table
                        }
                        i++;// on avance
                }
                trierChaines(tableFormes); // Trier la table
                return tableFormes;
        }

        static public Index constructionIndexFormes(ArrayList<String> questionsReponses, ArrayList<String> formes, ArrayList<String> motsOutils, Thesaurus thesaurus) {
                //{}=>{résultat = un index dont les entrées sont les "mots-outils positionnés" des questions (par exemple l'entrée pour un "Qui" en première position sera "qui_0")
                // et les sorties sont les indices (dans formes) des formes de réponses répondant aux questions contenant le mot-outil à cette position.
                // remarque 1 : utilise calculForme, rechercherChaine, decoupeEnMots, rechercherEntree, existeChaineDicho et ajouterSortieAEntree
                // remarque 2 : utilisez les méthodes indexOf et substring de String pour décomposer la question-réponse en question et réponse
                // remarque 3 : seuls les NBMOTS_FORME premiers mots-outils de la question sont pris en compte}
                Index index = new Index();
                int i = 0; //itérateur
                while (i < questionsReponses.size()) { // recherche complète
                        String ligneActuelle = questionsReponses.get(i);
                        int indiceSeparateur = ligneActuelle.indexOf("?");

                        String question = ligneActuelle.substring(0, indiceSeparateur);
                        String reponse = ligneActuelle.substring(indiceSeparateur + 1);
                        String formeReponse = calculForme(reponse, motsOutils, thesaurus);
                        int indiceForme = rechercherChaine(formes, formeReponse);
                        if (indiceForme >= 0) { //si la forme de la réponse est présente dans le vecteur des formes
                                ArrayList<String> motsQuestion = decoupeEnMots(question);
                                int nbMotsOutilsTrouves = 0;
                                int j = 0; // itérateur
                                while (j < motsQuestion.size() && nbMotsOutilsTrouves < NBMOTS_FORME) { // Tant qu'il reste des mots à la question
                                        // Et qu'on peut encore en prendre
                                        String motActuel = motsQuestion.get(j);
                                        motActuel = thesaurus.rechercherSortiePourEntree(motActuel); // Prise en compte des synonymes
                                        motActuel = motActuel.toLowerCase();
                                        if (existeChaineDicho(motsOutils, motActuel)) { // si le mot actuel est un mot outil
                                                String entree = motActuel + "_" + nbMotsOutilsTrouves;
                                                index.ajouterSortieAEntree(entree, indiceForme); // L'ajouter dans l'index
                                                nbMotsOutilsTrouves++;
                                        }
                                        j++; // on avance
                                }
                        }
                        i++; // on avance
                }
                return index;
        }

        static public ArrayList<Integer> constructionReponsesCandidates(String question, Index IndexReponses, ArrayList<String> motsOutils, Thesaurus thesaurus) {
                //{}=>{résultat = vecteur des identifiants de réponses contenant l'ensemble des mots non outils de la question.
                // remarque 1 : utilise decoupeEnMots, existeChaineDicho, rechercherSorties, fusion et maxOccurences
                // remarque 2 : maxOccurences est appelé en passant le nombre de mots non outils de la question comme valeur de seuil.
                // remarque 3 : on aurait pu calculer directement une intersection au lieu d'une fusion et se passer de maxOccurences mais on
                // souhaite pouvoir garder la possibilité d'assouplir par la suite la contrainte sur la présence de l'intégralité
                // des mots de la question dans la réponse }
                ArrayList<String> motsQuestion = decoupeEnMots(question);
                ArrayList<String> motsNonOutils = new ArrayList<>();
                int i = 0; // itérateur
                while (i < motsQuestion.size()) { // Parcours complet
                        String motCourant = motsQuestion.get(i);
                        motCourant = thesaurus.rechercherSortiePourEntree(motCourant); // Prise en compte des synonymes
                        if (!existeChaineDicho(motsOutils, motCourant)) { // Si le mot actuel n'est pas un mot outil
                                motsNonOutils.add(motCourant);
                        }
                        i++; // on avance
                }
                if (motsNonOutils.isEmpty()) { // Si on a pas de mot non outil
                        return new ArrayList<Integer>();
                } else {
                        ArrayList<Integer> indicesReponses = new ArrayList<>(); // Vecteur des indices des réponses
                        int j = 0; //itérateur
                        while (j < motsNonOutils.size()) { // Parcours complet
                                indicesReponses = fusion(indicesReponses, IndexReponses.rechercherSorties(motsNonOutils.get(j))); // Ajouter la sortie actuelle au vecteur
                                j++; // on avance
                        }

                        return maxOccurences(indicesReponses, motsNonOutils.size()); // Ne garder que les réponses qui contiennent tous les mots de la question
                }
        }


        static public boolean estUnNombre(String s) {
                //{s est non vide}=>{résultat = true si s ne contient que des caractères représentant des chiffres (>='0'&<='9') et false sinon}
                int i = 0; // itérateur
                boolean estUnNombre = true;
                while (i < s.length()) { // recherche complète de la chaine s
                        char caractereCourant = s.charAt(i); // Récupérer le i-ème caractère
                        if (!Character.isDigit(caractereCourant)) { // Si ce n'est pas un chiffre
                                estUnNombre = false;
                        }
                        i++; // on avance
                }
                return estUnNombre;
        }


        static public ArrayList<Integer> selectionReponsesCandidates(String question,
                                                                     ArrayList<Integer> candidates,
                                                                     Index IndexFormes,
                                                                     ArrayList<String> reponses,
                                                                     ArrayList<String> formesReponses,
                                                                     ArrayList<String> motsOutils,
                                                                     Thesaurus thesaurus) {
                //{}=>{résultat = vecteur des identifiants de réponses (parmi les candidates) dont la forme est cohérente
                // avec la question.
                // remarque 1 : utilise decoupeEnMots, existeChaineDicho, rechercherSorties, fusion, maxOccurences, calculForme
                // remarque 2 : l'algorithme procède en 2 temps. D'abord il trouve les formes de réponses qui répondent à la question.
                // puis ajoute au résultat l'identifiant des réponses candidates qui respectent au moins une de ces formes.
                // remarque 3 : pour trouver les formes de réponses qui répondent à la question, on utilise l'index des formes, et on sélectionne
                // en appelant maxOccurences (avec seuil = nombre des mots-outils de la question) celles associées dans l'index à tous les mots-outils de la question.
                // remarque 4 : seuls les NBMOTS_FORME premiers mots-outils de la question sont pris en compte}
                ArrayList<String> motsQuestion = decoupeEnMots(question);
                ArrayList<Integer> formesPossibles = new ArrayList<>();
                int nbMotsOutilsQuestion = 0;
                int i = 0; // itérateur
                while (i < motsQuestion.size() && nbMotsOutilsQuestion < NBMOTS_FORME) { // Tant qu'il reste des mots dans la question
                        // Et qu'on peut encore en prendre
                        String motActuel = motsQuestion.get(i);
                        motActuel = thesaurus.rechercherSortiePourEntree(motActuel); // Prise en compte des synonymes
                        if (existeChaineDicho(motsOutils, motActuel)) { // Si c'est un mot outil
                                String entree = motActuel + "_" + nbMotsOutilsQuestion; // Créer la forme positionnée
                                ArrayList<Integer> sorties = IndexFormes.rechercherSorties(entree); // Sorties du mot courant
                                formesPossibles = fusion(formesPossibles, sorties); // Ajouter ces sorties à celles présente (garder le trie)
                                nbMotsOutilsQuestion++;
                        }
                        i++;
                }

                // Garder que les formes qui comportent TOUS les mots-outils de la question
                ArrayList<Integer> formesSelectionnees = maxOccurences(formesPossibles, nbMotsOutilsQuestion);

                // Filtrer les réponses candidates selon ces formes
                ArrayList<Integer> resultat = new ArrayList<>();
                i = 0; // itérateur
                while (i < candidates.size()) { // Parcours complet des candidates
                        int indiceReponse = candidates.get(i); // indice dans reponse de la candidate courante
                        String reponseCourant = reponses.get(indiceReponse);
                        String formeReponse = calculForme(reponseCourant, motsOutils, thesaurus);


                        int indiceFormeRep = rechercherChaine(formesReponses, formeReponse); // Indice de la forme de la réponse dans la table des formes

                        // Si cet indice fait partie des formes sélectionnées, on garde la réponse
                        if (formesSelectionnees.contains(indiceFormeRep)) {
                                resultat.add(indiceReponse);
                        }
                        i++;
                }
                return resultat;
        }

        static public boolean reponseExiste(String reponse,
                                            Index indexReponses,
                                            ArrayList<String> reponses,
                                            ArrayList<String> motsOutils,
                                            Thesaurus thesaurus) {
                //{}=>{résultat = true si la reponse est présente dans reponses et false sinon.
                // remarque 1 : utilise decoupeEnMots, rechercherSortiePourEntree, existeChaineDicho, rechercherSorties, fusion, maxOccurences
                // remarque 2 : Le vecteur reponses n'est pas trié. Afin d'éviter le coûteux parcours séquentiel du
                // vecteur, on utilise indexReponses pour trouver les réponses contenant tous les mots non outils de la
                // reponse, puis on vérifie si l'une d'entre elle est identique à reponse.}
                boolean trouve = false;
                ArrayList<String> motsTout = decoupeEnMots(reponse);
                ArrayList<String> motsNonOutils = new ArrayList<>();

                int i = 0; // itérateur
                while (i < motsTout.size()) { // Parcours complet des mots de la réponse
                        String motActuel = motsTout.get(i);
                        if (!existeChaineDicho(motsOutils, motActuel)) { // Si ce n'est pas un mot outil
                                motsNonOutils.add(motActuel); // On le garde
                        }
                        i++; // Avancer
                }

                if (motsNonOutils.isEmpty()) { // Si il n'y a que des mots outils
                        trouve = false;
                } else { // Sinon
                        // On cherche les indices des réponses contenant ces mots
                        ArrayList<Integer> indicesReponses = new ArrayList<>();
                        int j = 0; // itérateur
                        while (j < motsNonOutils.size()) { // Parcours complet des mots non outil de la réponse
                                String motActuel = motsNonOutils.get(j);
                                motActuel = thesaurus.rechercherSortiePourEntree(motActuel); // Prise en compte des synonymes
                                ArrayList<Integer> sorties = indexReponses.rechercherSorties(motActuel);
                                indicesReponses = fusion(indicesReponses, sorties);
                                j++; // on avance
                        }

                        // On ne garde que les réponses qui contiennent TOUS les mots non outils
                        ArrayList<Integer> indicesCandidates = maxOccurences(indicesReponses, motsNonOutils.size());

                        // Vérifier si la réponse est identique
                        i = 0;
                        while (i < indicesCandidates.size() && !trouve) { // Tant qu'il reste des candidates
                                // et qu'on a pas trouvé
                                int indiceCandidate = indicesCandidates.get(i); // L'indice de cette candidate
                                if (reponse.equalsIgnoreCase(reponses.get(indiceCandidate))) { // Si la candidate est identique à réponse
                                        trouve = true;
                                }
                                i++;
                        }
                }
                return trouve;
        }


        static public boolean formeQuestionReponseExiste(String question,
                                                         String reponse,
                                                         Index indexFormes,
                                                         ArrayList<String> formesReponses,
                                                         ArrayList<String> motsOutils,
                                                         Thesaurus thesaurus) {
                //{}=>{résultat = * true si la forme de reponse est présente dans formesReponses
                // et qu'elle est accessible à partir des mots de la question en utilisant indexFormes.
                //                * false sinon.
                // remarque 1 : utilise decoupeEnMots, rechercherSortiePourEntree, existeChaineDicho, rechercherSorties, fusion, maxOccurences, calculForme
                // remarque 2 : Le vecteur formesReponses n'est pas trié. Afin d'éviter le coûteux parcours séquentiel du
                // vecteur, et afin de vérifier l'accessibilité à partir des mots de la question en utilisant indexFormes,
                // on utilise indexFormes pour trouver les formes indexées par les mots-outils de la
                // question, puis on vérifie si l'une de ces formes est identique à la forme de reponse.
                // remarque 3 : seuls les NBMOTS_FORME premiers mots-outils de question sont pris en compte}
                String formeReponse = calculForme(reponse, motsOutils, thesaurus);

                ArrayList<String> motsQuestion = decoupeEnMots(question);
                ArrayList<Integer> indicesSorties = new ArrayList<>();
                int i = 0; // itérateur
                int compteurOutils = 0;

                // Récupère les formes associées aux mots-outils de la question
                while (i < motsQuestion.size() && compteurOutils < NBMOTS_FORME) { // Tant qu'il reste des mots dans la question
                        // Et qu'on peut encore en prendre.
                        String mot = motsQuestion.get(i);
                        if (estUnNombre(mot)) { // si le mot est un nombre
                                mot = "NUM";
                        }

                        if (existeChaineDicho(motsOutils, mot)) { // Si c'est un mot outils
                                String entreePositionnee = mot + "_" + compteurOutils; // Créer la forme positionnée de l'entrée
                                ArrayList<Integer> sorties = indexFormes.rechercherSorties(entreePositionnee); // Les sorties de l'entrée actuelle
                                indicesSorties = fusion(indicesSorties, sorties); // Ajouter ces sorties à la liste des sorties, en gardant le tri
                                compteurOutils++;
                        }
                        i++; // on avance
                }

                // Vérifier si la sortie comporte tous les mots outils de la question
                ArrayList<Integer> indicesSortiesSelectionnees = maxOccurences(indicesSorties, compteurOutils);
                i = 0; //itérateur
                boolean trouve = false;
                while (i < indicesSortiesSelectionnees.size() && !trouve) { // Tant qu'il reste des sorties
                        // Et qu'on a pas trouve
                        String formeCourante = formesReponses.get(indicesSortiesSelectionnees.get(i));
                        if (formeReponse.equals(formeCourante)) { //verifie si la forme reponse courante est présente dans le vecteur formesReponses
                                trouve = true;
                        }
                        i++; // on avance
                }
                return trouve;
        }
}

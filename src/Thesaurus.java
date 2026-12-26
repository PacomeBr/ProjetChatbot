import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Thesaurus {

        private class EntreeSortie implements Comparable<EntreeSortie> {
                private final String entree; // un mot
                private final String sortie; // sa forme canonique

                public EntreeSortie(String entree, String sortie) {
                        this.entree = entree;
                        this.sortie = sortie;
                }

                public int compareTo(EntreeSortie o) {
                        return this.entree.compareTo(o.entree);
                }
        }

        private final ArrayList<EntreeSortie> table;

        public Thesaurus(String nomFichier) {
                //{}=>{ constructeur créant et initialisant l'attribut table à partir du contenu du fichier dont le nom est passé en paramètre, puis triant la table
                // en utilisant la méthode compareTo d'EntreeSortie
                // remarque 1 : utilise ajouterEntreeSortie et trierEntreesSorties
                // remarque 2 : pour la lecture du fichier, inspirez-vous de lireMotsOutils de Utilitaire
                // remarque 3 : pour les traitements de la chaîne lue, utilisez les méthodes indexOf,substring de String
                table = new ArrayList<>();
                // Lecture du fichier
                ArrayList<String> fichier = new ArrayList<>();
                try {
                        FileInputStream file = new FileInputStream(nomFichier);
                        Scanner scanner = new Scanner(file);

                        while (scanner.hasNextLine()) {
                                String ligne = scanner.nextLine();
                                fichier.add(ligne);
                        }

                        scanner.close();
                } catch (IOException e) {
                        e.printStackTrace();
                }

                // Parcourir le fichier
                int i = 0;
                while (i < fichier.size()) {
                        String ligne = fichier.get(i);  // La ligne actuelle
                        int indiceSep = ligne.indexOf(':'); // Trouver l'indice du séparateur;
                        String entree = ligne.substring(0, indiceSep);  // L'entrée de la ligne
                        String sortie = ligne.substring(indiceSep + 1); // La sortie de la ligne
                        ajouterEntreeSortie(entree, sortie); // Ajouter l'EntreeSortie à la table.
                        i++; // Avancer
                }
                trierEntreesSorties(table);
        }

        public void ajouterEntreeSortie(String entree, String sortie) {
                //{}=>{ajoute à la fin de la table une nouvelle EntreeSortie avec les attributs entree et sortie}
                table.add(new EntreeSortie(entree, sortie));
        }


        public String rechercherSortiePourEntree(String entree) {
                // {l'attribut table du thesaurus est trié sur l'attribut entree des Entree-Sortie}=>
                // {résultat = la forme canonique associée à entree dans le thésaurus si l'entrée entree existe,
                // entree elle-même si elle n'existe pas. La recherche doit être dichotomique.
                // remarque : utilise compareTo de EntreeSortie }
                int inf, sup, m;
                EntreeSortie fauxEntreeSortie = new EntreeSortie(entree, "");
                if (table.get(table.size() - 1).compareTo(fauxEntreeSortie) < 0) { // table[v.size()-1] < entree
                        return entree;
                } else { // table[v.size()-1] ≥ entree
                        inf = 0;
                        sup = table.size() - 1;
                        // table[0 .. -1] < entree ≤ table[table.size()-1 .. table.size()-1] -> invariant vérifié
                        while (inf < sup) {
                                // table[0 .. inf-1] < entree ≤ table[sup .. v.size()-1] -> invariant vérifié
                                m = (inf + sup) / 2;
                                if (table.get(m).compareTo(fauxEntreeSortie) >= 0) { // table[m] ≥ entree
                                        sup = m; // poursuivre la recherche à gauche sur [inf..m-1]
                                } else { // table[m] < entree
                                        inf = m + 1; // poursuivre la recherche à droite sur [m+1..sup-1]
                                }
                                // tabl[0 .. inf-1] < entree ≤ table[sup .. table.size()-1] -> invariant vérifié
                        }
                        // négation de la condition d'itération : inf = sup
                        // table[0 .. sup-1] < entree ≤ table[sup .. table.size()-1] -> invariant
                        // production du résultat
                        if (table.get(sup).compareTo(fauxEntreeSortie) == 0) {
                                return table.get(sup).sortie; // entree trouvée
                        } else {
                                return entree; // entree pas trouvée
                        }
                }
        }

        static void trierEntreesSorties(ArrayList<EntreeSortie> v) {
                //{} => {trie v sur la base de la méthode compareTo de EntreeSortie}
                int i = 0;
                // v[0..i-1] trié et v[0..i-1] ≤ v[i..v.size()-1) [invariant]
                while (i < v.size() - 1) { // traiter (trier) jusqu’à l’avant dernier
                        // 1) trouver l'indice du plus petit dans v[i..v.size()-1]
                        int indMin = i; // initialisation indMin au premier de la zone à traiter
                        int j = i + 1; // commencer la recherche au suivant
                        while (j < v.size()) { // chercher jusqu’au dernier indice, parcours complet
                                if (v.get(j).compareTo(v.get(indMin)) < 0) { // courant plus petit de v[indmin]
                                        indMin = j; // mise à jour de indmin
                                }
                                j = j + 1; // avancer pour la recherche de indmin
                        }
                        // 2) si indMin != i permuter
                        if (indMin != i) {
                                EntreeSortie temporaire = v.get(i);
                                v.set(i, v.get(indMin));
                                v.set(indMin, temporaire);
                        }
                        // v[0..i] trié et v[0..i] ≤ v[i+1..v.size()-1)
                        // affichage du vecteur courant but pédagogique
                        i = i + 1; // 3) avancer dans v pour trier
                        // v[0..i-1] trié et v[0..i-1] ≤ v[i .. v.size()-1) [invariant]
                }
                // i = v.size()-1
                // v[0..v.size()-2] trié et v[0..v.size()-2] ≤ v[v.size()-1..v.size()-1) => v trié
        }

}

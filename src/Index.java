import java.util.ArrayList;

public class Index {

        // un index est un vecteur d'EntreeIndex
        private class EntreeIndex {

                // une EntreeIndex associe un vecteur trié d'entiers (sorties) à une String (entree)
                private final String entree;
                private final ArrayList<Integer> sorties;

                public ArrayList<Integer> getSorties() {
                        return sorties;
                }


                //constructeur
                public EntreeIndex(String entree) {
                        this.entree = entree;
                        sorties = new ArrayList<>();
                }


                public int rechercherSortie(Integer sortie) {
                        //{}=>{recherche dichotomique de sortie dans sorties (triée dans l'ordre croissant)
                        // résultat = l'indice de sortie dans sorties si trouvé, - l'indice d'insertion si non trouvé }
                        if (sorties.isEmpty()) { // Si le vecteur sorties est vide
                                return -1; // -0 = 0, il n'y aurait donc aucune façon de différencier si la sortie a été
                                // trouvée en première position ou si elle doit y être insérée. D'où -1.
                        } else if (sorties.get(sorties.size() - 1).compareTo(sortie) < 0) { // Si le dernier est inférieur à sortie
                                return -(sorties.size() + 1); // sortie devrait être insérée 1 élément
                                // après la fin du vecteur.
                        } else { // Dans tous les autres cas (on cherche sortie)
                                int inf = 0; // Borne inférieur de la recherche dichotomique
                                int sup = sorties.size() - 1;// Borne supérieur de la recherche dichotomique

                                while (inf < sup) {
                                        int m = (inf + sup) / 2; // Le milieu de la plage de recherche
                                        if (sorties.get(m).compareTo(sortie) >= 0) { // Si sorties[m] >= sortie, chercher à gauche
                                                sup = m;
                                        } else { // Sinon, chercher à droite
                                                inf = m + 1;
                                        }
                                }
                                // inf >= sup

                                if (sorties.get(sup).compareTo(sortie) == 0) { // Si on a trouvé sortie, retourner son indice
                                        return sup;
                                } else { // Sinon, retourner -indice de son insertion
                                        return -(sup + 1);
                                }
                        }
                }


                public void ajouterSortie(Integer sortie) {
                        //{}=>{insère sortie à la bonne place dans sorties (triée dans l'ordre croissant)
                        // remarque : utilise rechercherSortie de EntreeIndex }
                        if (sorties.size() == 0) { // Si le vecteur sorties est vide
                                this.sorties.add(sortie); // On ajoute simplement la sortie dans le vecteur
                        } else { // Sinon
                                int indiceInsertion = rechercherSortie(sortie); // On regarde si la sortie est dans le vecteur ou non
                                if (indiceInsertion <= 0) { // Si elle n'y est pas (on connait -l'indice où elle devrait être)
                                        this.sorties.add(-indiceInsertion - 1, sortie); // Insérer la sortie à sa place
                                }
                        }
                }

                @Override
                public String toString() {
                        return entree + "=>" + sorties;
                }
        }

        //Un vecteur d'EntreeIndex trié sur l'attribut entree (String) des EntreeIndex
        private final ArrayList<EntreeIndex> table;

        //constructeur
        public Index() {
                table = new ArrayList<>();
        }


        public int rechercherEntree(String entree) {
                //{}=>  {recherche dichotomique de entree dans table (triée dans l'ordre lexicographique des attributs entree des EntreeIndex) }
                //résultat =  l'indice de entree dans table si trouvé et -l'indice d'insertion sinon }
                if (table.isEmpty()) { // Si le vecteur table est vide
                        return -1; // -0 = 0, il n'y aurait donc aucune façon de différencier si la sortie a été
                        // trouvée en première position ou si elle doit y être insérée. D'où -1.
                } else if (table.get(table.size() - 1).entree.compareTo(entree) < 0) { // Si le dernier est inférieur à entree
                        return -(table.size() + 1); // entree devrait être insérée 1 élément
                        // après la fin du vecteur.
                } else { // Dans tous les autres cas
                        int inf = 0; // Borne inférieure de la recherche dichotomique
                        int sup = table.size() - 1; // Borne supérieure de la recherche dichotomique
                        while (inf < sup) {
                                int m = (inf + sup) / 2; // Le milieu de la plage de recherche
                                if (table.get(m).entree.compareTo(entree) >= 0) { // Si table[m] >= entree, chercher à gauche
                                        sup = m;
                                } else { // Sinon, chercher à droite
                                        inf = m + 1;
                                }
                        }
                        // inf >= sup

                        if (table.get(sup).entree.compareTo(entree) == 0) { // Si on a trouvé entree, retourner son indice
                                return sup;
                        } else {
                                return -(sup + 1); // Sinon, retourner -indice de son insertion
                        }
                }
        }


        public void ajouterSortieAEntree(String entree, Integer sortie) {
                // {}=>{ajoute l'entier sortie dans les sorties associées à l'entrée entree
                // si l'entrée entree n'existe pas elle est créée.
                // ne fait rien si sortie était déjà présente dans ses sorties.
                // remarque : utilise la fonction rechercherEntree de Index et la procedure ajouterSortie de EntreeIndex}
                int indice = rechercherEntree(entree); // entree existe-t-elle ?

                if (indice >= 0) { // Si oui
                        EntreeIndex entreeIndex = table.get(indice); // L'entree de l'index
                        // éviter les doublons dans les sorties
                        int indiceSortie = entreeIndex.rechercherSortie(sortie); // La sortie existe-t-elle déjà ?
                        if (indiceSortie < 0) { // Si non
                                entreeIndex.ajouterSortie(sortie);
                        }
                } else { // Si l'entree n'existe pas
                        // Trouver l'indice d'insertion (dichotomiquement)
                        int inf = 0;
                        int sup = table.size();
                        while (inf < sup) {
                                int m = (inf + sup) / 2;
                                if (table.get(m).entree.compareTo(entree) >= 0) {
                                        sup = m;
                                } else {
                                        inf = m + 1;
                                }
                        }
                        // Créer la nouvelle entrée
                        EntreeIndex nouvelleEntree = new EntreeIndex(entree);
                        nouvelleEntree.ajouterSortie(sortie);
                        table.add(inf, nouvelleEntree); // L'insérer à la bonne position.
                }
        }


        public ArrayList<Integer> rechercherSorties(String entree) {
                // {}=>{résultat = les sorties associées à l'entrée entree
                // si l'entrée entree n'existe pas, une ArrayList vide est retournée.
                // remarque : utilise la fonction rechercherEntree de Index}
                if (rechercherEntree(entree) >= 0) { // Si l'entree existe, rentourner son vecteur sorties.
                        return table.get(rechercherEntree(entree)).getSorties();
                } else { // Sinon, retourner un vecteur vide.
                        return new ArrayList<Integer>();
                }
        }

        public void afficher() {
                // {}=>{affiche la table de l'index}
                for (int i = 0; i < table.size(); i++) {
                        System.out.println(this.table.get(i));
                }
        }
}

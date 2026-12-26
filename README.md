# Projet Chatbot 

Un chatbot en ligne de commande conçu pour répondre rapidement à des questions de **culture générale** réalisé en groupe de 2 personnes.

Contrairement aux IA génératives, ce projet repose sur des mécanismes algorithmiques classiques et l'utilisation d'**index** pour assurer des recherches rapides dans une base de questions-réponses prédéfinies, tout en intégrant des notions de traitement du langage naturel.

## Fonctionnalités

- **Recherche rapide par index :** Parcours optimisé des bases de questions et de réponses prédéfinies[cite: 8].
- **Gestion du thésaurus (synonymes & fautes de frappe) :** Utilisation d'un fichier texte permettant d'associer des formulations équivalentes et d'absorber certaines erreurs de saisie[cite: 8].
- **Gestion du contexte :** Possibilité d'enchaîner des questions courtes liées à la réponse précédente (ex. : *Où ?*, *Quand ?*, *Qui ?*)[cite: 8].
- **Apprentissage dynamique :** Lorsque le chatbot ne connaît pas une réponse, l'utilisateur peut la lui enseigner directement en session pour enrichir sa base de connaissances[cite: 8].

## Exemples d'utilisation

**1. Synonymes (Thésaurus)**
```text
> J'attends tes questions de culture générale.
> Comment s'appellent les habitants de Grenoble ?
> Les habitants de Grenoble s'appellent les Grenoblois.
> Comment se nomment les habitants de Grenoble ?
> Les habitants de Grenoble s'appellent les Grenoblois.
```
**2. Apprendre (Thésaurus)**
```text
> En quelle année est sorti le premier iphone ?
> Je ne sais pas.
> je vais te l'apprendre.
> Je t'écoute. 
> Le premier iphone est sorti en 2007.

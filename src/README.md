# Exercice 6 : Les Champs Statiques en Java
## Objectifs
- Apprendre à utiliser le mot-clé `static`.
- Observer que les variables statiques sont partagées entre toutes les instances.
- Vérifier que les variables non-statiques sont propres à chaque objet.

## Fonctionnement
Le code crée une classe `Personne` avec deux compteurs :
1. **`nbInstances` (static)** : Incrémenté à chaque création, il ne revient jamais à zéro.
2. **`nbLocal` (non-statique)** : Incrémenté à chaque création, mais chaque nouvel objet possède sa propre copie (initialisée à 0).



## Réponse à la Question 9
**Question :** Quelle valeur le code affichera-t-il pour `(nbLocal, nbInstances)` après 4 créations ?

**Réponse :** `(1, 4)`
- **1** : Le compteur local de la 4ème personne
- **4** : Le total cumulé dans la variable partagée.
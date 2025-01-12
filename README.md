

# Analyseur de texte et optimisateur de disposition clavier

## Auteurs
- Sékou Cissé
- Jules Péris

## Description

Le projet a pour objectif d'évaluer l'efficacité et le confort d'un agencement de clavier en utilisant des mouvements de doigts spécifiques pour les touches. Il analyse différents types de mouvements qui se produisent lors de la frappe de certaines combinaisons de touches (unigrammes, bigrammes et trigrammes). Les types de mouvements comprennent :

- **SAME_FINGER** : Utilisation du même doigt pour deux touches consécutives.
- **LATERAL_STRETCH** : Étirement latéral des doigts.
- **SCISSORS** : Mouvement en ciseaux.
- **HAND_ALTERNATION** : Alternance entre les mains.
- **INWARD_ROLL** et **OUTWARD_ROLL** : Roulement du doigt vers l'intérieur ou l'extérieur.
- **BAD_REDIRECT** et **REDIRECT** : Types de redirections de doigts basées sur l'utilisation de l'index.
- **SAME_FINGER_SKIPGRAM** : Même doigt utilisé avec une touche intermédiaire.

Ce projet peut être utilisé pour optimiser les agencements de clavier en fonction des critères de confort, d'efficacité et de répartition des mouvements.

## Fonctionnalités

### 1. **Évaluation des Mouvement Unigrammes (UniGram)**
   - Calcul de la distance entre une touche et la position de repos du doigt.
   - Exemple : Distance entre la position de la touche et la position du doigt de repos.

### 2. **Évaluation des Mouvement Bigrammes (BiGram)**
   - Analyse des mouvements entre deux touches consécutives.
   - Calcul des différents types de mouvements (comme `SAME_FINGER`, `LATERAL_STRETCH`, etc.) en fonction des positions des touches.

### 3. **Évaluation des Mouvement Trigrammes (TriGram)**
   - Analyse des mouvements entre trois touches consécutives.
   - Calcul des types de mouvements spécifiques aux trigrammes, tout en tenant compte des modificateurs (`maj`, `opt`).

### 4. **Gestion des Modificateurs**
   - Les touches de type `maj` (majuscule) et `opt` (option) sont prises en compte comme des modificateurs et ne sont pas traitées comme des touches normales.
   - Cela permet d'éviter l'analyse des mouvements comme s'il s'agissait de simples frappes de touches.

## Installation

Clonez ce repository sur votre machine locale :

```bash
git clone https://moule.informatique.univ-paris-diderot.fr/cisses/cisse-peris-projet-cpoo5-24-25.git
```

Accédez ensuite au répertoire du projet et lancez le:

```bash
cd cisse-peris-projet-cpoo5-24-25
./gradlew build
./gradlew run
```

### Dépendances

Assurez-vous d'avoir les dépendances suivantes :

- **Java** (version 21 ou plus)

## Utilisation

### Évaluation d'un Layout

Vous pouvez fournir des jsons pour fournir vos clavier dans `resources/IN/KeyboardLayout`

### Donner un corpus :

Ajoutez des corpus dans `resources/IN/corpus`



## Récuperer les ngrams :

Récuperer les en CSV dans `resources/OUT/Ngram`





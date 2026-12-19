# Simulateur de montre connectée

Application de bureau en Java permettant de personnaliser et de prévisualiser une montre connectée. Projet universitaire réalisé en binôme à l’UPJV.

![Aperçu du simulateur](./docs/apercu.png)

## Fonctionnalités

- Modifier l’apparence du cadran et ses éléments visuels.
- Afficher l’heure, la date et des informations comme la batterie ou la fréquence cardiaque.
- Organiser le code autour du modèle, de l’interface Swing et des échanges avec les fichiers.

## Technologies

Java · Programmation orientée objet · Swing

## Organisation

- `src/montre/model` contient les modèles et les éléments du cadran.
- `src/montre/view` contient les composants de l’interface.
- `src/montre/io` regroupe les échanges avec les fichiers.
- `src/montre/Main.java` est le point d’entrée.

## Exécution

Installer un JDK, puis lancer ces commandes depuis la racine du dépôt sous Linux ou macOS.

```sh
sh compile.sh
sh run.sh
```

Sous Windows, compiler les fichiers Java dans un répertoire de sortie et lancer la classe `montre.Main` avec le JDK.

## Cadre du projet

Le travail a été réalisé en binôme dans le cadre de la licence informatique à l’UPJV.

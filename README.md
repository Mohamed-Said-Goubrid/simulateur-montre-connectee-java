# Simulateur de montre connectée personnalisable

## Essayer le simulateur

[Ouvrir la page du simulateur](https://mohamed-said-goubrid.github.io/simulateur-montre-connectee-java/)

### Windows 64 bits

[Télécharger la version autonome](./applications/simulateur-montre-windows-x64.zip?raw=1). Extraire entièrement l’archive, ouvrir le dossier `SimulateurMontre`, puis lancer `SimulateurMontre.exe`. L’environnement Java est inclus.

### Linux et macOS

[Télécharger le fichier Java](./applications/simulateur-montre.jar?raw=1). Avec Java 17 ou une version ultérieure installé, ouvrir un terminal dans le dossier du fichier puis lancer `java -jar simulateur-montre.jar`.


Application de bureau en Java Swing, réalisée en binôme dans le cadre d’un projet universitaire à l’UPJV. Elle permet de composer un cadran, de prévisualiser son rendu et de conserver une configuration.

![Aperçu du simulateur](./docs/apercu.png)

## Fonctionnalités

- Personnaliser la forme, le fond et le mode d’affichage de l’heure.
- Ajouter des éléments comme la date, la batterie, la fréquence cardiaque, la température ou du texte.
- Positionner les éléments optionnels dans la zone de dessin.
- Choisir une source de temps et prévisualiser le résultat.
- Enregistrer et recharger une configuration.

## Organisation du code

| Élément | Rôle |
| --- | --- |
| `src/montre/model` | Modèle du cadran, styles et éléments affichés |
| `src/montre/view` | Fenêtre Swing, zone de dessin et interactions |
| `src/montre/io` | Enregistrement et chargement des configurations |
| `src/montre/Main.java` | Point d’entrée de l’application |

La séparation entre modèle, affichage et entrées-sorties facilite l’évolution des composants.

## Compilation et lancement

Installer un JDK, puis lancer depuis la racine du dépôt sous Linux ou macOS.

```sh
sh compile.sh
sh run.sh
```

Sous PowerShell avec le JDK installé

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
$files = Get-ChildItem -Path src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac -encoding UTF-8 -d bin $files
java -cp bin montre.Main
```

## Rapport du projet

Le [rapport complet](./docs/rapport-montre.pdf) présente le contexte, les choix de modélisation, les classes, l’interface, les résultats et les pistes d’amélioration. La copie publique masque les numéros étudiants de la couverture.

Le [diaporama du projet](./docs/diaporama-montre.pdf) présente aussi les objectifs, l’architecture et la démonstration.

## Compétences mobilisées

Java · Programmation orientée objet · Swing · Encapsulation · Abstraction · Organisation en packages

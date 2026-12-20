# Simulateur de montre connectée

![Aperçu du simulateur](./docs/apercu.png)

## Le projet

Nous avons réalisé en binôme une application de bureau qui simule l’écran d’une montre connectée. Elle permet de composer un cadran et de voir les changements directement dans la fenêtre. La date, la batterie, le rythme cardiaque et la température affichés servent à la simulation.

## Ce qu’on peut faire

- Choisir un cadran analogique, numérique ou mixte, puis modifier sa forme et son fond.
- Afficher ou masquer la date, la batterie, le rythme cardiaque et la température.
- Ajouter du texte et déplacer les éléments à la souris.
- Utiliser l’heure de l’ordinateur ou choisir une heure de départ.
- Enregistrer une configuration et la rouvrir dans l’application.

## Exemple d’utilisation

On peut choisir un cadran numérique, afficher la date et la batterie, puis déplacer ces éléments pour qu’ils restent lisibles. En enregistrant la configuration, on peut la rouvrir pour reprendre la personnalisation.

## Organisation du code

L’application est écrite en Java avec Swing. Le modèle garde le style du cadran et les éléments affichés. La fenêtre regroupe les réglages, tandis que le panneau de la montre dessine le cadran et gère le déplacement des éléments. Les fichiers d’enregistrement permettent de retrouver une configuration.

## Organisation des sources

- `src/montre/model/` contient le cadran, ses styles et les éléments affichés.
- `src/montre/view/MainFrame.java` construit la fenêtre de réglage.
- `src/montre/view/WatchPanel.java` dessine la montre et gère le déplacement à la souris.
- `src/montre/io/WatchIO.java` enregistre et recharge les configurations.
- `src/montre/Main.java` démarre l’application.

## Essayer l’application

[Ouvrir la page de lancement](https://mohamed-said-goubrid.github.io/simulateur-montre-connectee-java/)

### Windows 64 bits

1. Télécharger [l’archive Windows](./applications/simulateur-montre-windows-x64.zip?raw=1).
2. Extraire toute l’archive.
3. Ouvrir `SimulateurMontre` et lancer `SimulateurMontre.exe`.

Java est inclus dans cette version.

### Linux ou macOS

Télécharger [simulateur-montre.jar](./applications/simulateur-montre.jar?raw=1). Avec Java 17 ou plus récent, lancer le fichier depuis son dossier.

```sh
java -jar simulateur-montre.jar
```

## Compiler les sources

Avec un JDK installé, depuis la racine du dépôt sous Linux ou macOS

```sh
sh compile.sh
sh run.sh
```

Sous Windows, on peut compiler dans PowerShell

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
$files = Get-ChildItem -Path src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac -encoding UTF-8 -d bin $files
java -cp bin montre.Main
```

## Documents

- [Rapport du projet](./docs/rapport-montre.pdf) — modélisation, classes et interface.
- [Diaporama](./docs/diaporama-montre.pdf) — étapes du projet.

Les numéros étudiants sont masqués sur la couverture du rapport public.

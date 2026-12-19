# Simulateur de montre connectée

Avec ce projet réalisé en binôme à l’UPJV, nous avons créé une application de bureau en Java Swing. Elle permet de composer un cadran de montre et de voir le résultat dans la fenêtre.

![Aperçu du simulateur](./docs/apercu.png)

## Ce qu’on peut faire

- Choisir la forme du cadran, son fond et l’affichage de l’heure.
- Ajouter la date, la batterie, la fréquence cardiaque, la température ou du texte.
- Déplacer les éléments dans le cadran avec la souris.
- Choisir la source de l’heure et prévisualiser le résultat.
- Enregistrer une configuration et la rouvrir plus tard.

## Essayer la montre

[Voir la page de lancement](https://mohamed-said-goubrid.github.io/simulateur-montre-connectee-java/)

### Sur Windows 64 bits

1. [Télécharger l’archive](./applications/simulateur-montre-windows-x64.zip?raw=1).
2. Extraire toute l’archive.
3. Ouvrir `SimulateurMontre`, puis lancer `SimulateurMontre.exe`.

Java est déjà inclus dans cette version.

### Sur Linux ou macOS

Télécharger [simulateur-montre.jar](./applications/simulateur-montre.jar?raw=1). Avec Java 17 ou une version plus récente, lancer cette commande depuis le dossier du fichier.

```sh
java -jar simulateur-montre.jar
```

## Comment le code est organisé

- `src/montre/model` contient le cadran, ses styles et les éléments qu’on peut y ajouter.
- `src/montre/view` contient la fenêtre Swing et le dessin du cadran.
- `src/montre/io` s’occupe de l’enregistrement et du chargement des configurations.
- `src/montre/Main.java` démarre l’application.

## Compiler les sources

Avec un JDK installé, depuis la racine du dépôt sous Linux ou macOS

```sh
sh compile.sh
sh run.sh
```

Sous Windows, on peut aussi compiler dans PowerShell

```powershell
New-Item -ItemType Directory -Force bin | Out-Null
$files = Get-ChildItem -Path src -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
javac -encoding UTF-8 -d bin $files
java -cp bin montre.Main
```

## Documents

Le [rapport](./docs/rapport-montre.pdf) explique la modélisation, les classes et l’interface. Le [diaporama](./docs/diaporama-montre.pdf) reprend les étapes du projet.

Les numéros étudiants sont masqués sur la couverture du rapport public.

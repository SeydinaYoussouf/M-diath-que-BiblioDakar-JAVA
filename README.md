# Médiathèque BiblioDakar

TP de programmation orientée objet en Java : gestion d'une médiathèque qui prête des livres et des DVD.

## Concepts utilisés
- Classe abstraite (`Document`) et interface (`Empruntable`, avec méthode `default`)
- Héritage (`Livre` et `Dvd` héritent de `Document`)
- Polymorphisme et liaison dynamique (`calculerPrix()`)
- Surcharge (`Dvd.calculerPrix(int nbJours)`) et redéfinition (`toString`, `equals`)
- Attribut et méthode `static` (compteur de documents), constante `final`
- Collections : `List<Document>` / `ArrayList`

## Structure
```
src/
├── Empruntable.java   # interface
├── Document.java      # classe abstraite
├── Livre.java
├── Dvd.java
└── Main.java          # programme principal
```

## Tarifs de location
| Type | Prix |
|------|------|
| Livre | 200 F |
| DVD | 500 F (+100 F si durée > 120 min) |

## Lancer le projet
```bash
cd src
javac *.java
java Main
```

## Auteur
Ton Nom - LIC Learning, cours POO Java

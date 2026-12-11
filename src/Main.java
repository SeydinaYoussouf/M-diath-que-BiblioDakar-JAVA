import javax.print.Doc;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public void main(String[] args) {

//        Q 13
        List<Document> liste = new ArrayList<>();
        liste.add(new Livre("L01","Une si longue lettre",1979, "Mariama Bâ",165 ));
        liste.add(new Livre("L02","L'Aventure ambiguë",1961, "Cheikh Hamidou Kane",190 ));
        liste.add(new Dvd("D01","Atlantique",2019, "Mati Diop",105 ));
        liste.add(new Dvd("D02","Tey",2012, "Alain Gomis",130 ));

//        Q 14
        int prixTotal = 0;
        for(Document d: liste){
            System.out.println(d + " : " + d.calculerPrix() + " F");
            prixTotal += d.calculerPrix();
        }
        System.out.println("Prix Total: " + prixTotal + " F");
//    Q 15
        liste.get(0).emprunter();
        liste.get(0).emprunter();
        System.out.println("L01 dispo: " + liste.get(0).estDisponible()); // false deja pris !

//        Q 16
        for(Document d : liste){
            if(d instanceof Livre){
                Livre l = (Livre) d;
                System.out.println(l.getTitre() + " : " + l.getAuteur());            }
        }

//            Q 17
//        4 : la première ligne s'exécute avant le new Livre("L01", "Autre", ...)
//        true : equals ne compare que le code, et les deux livres ont le code "L01".

//        Q 18
//        c est le polymorphisme: java regarde le type de l'objet si c est un livre ou dvd

//        - b) car on risque d'oublier si on avait plusieurs classes hors que dvd et livre, le +facile est de mettre dans les nouvelles
//        classe que calulerPrix() et le reste de code ne change pas
    }



}

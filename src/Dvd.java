public class Dvd extends Document {

    private String realisateur;
    private int minutes;

    public Dvd(String code, String titre, int annee, String realisateur, int minutes){
        super(code, titre, annee);
        this.realisateur = realisateur;
        this.minutes = minutes;
    }

    @Override
    public int calculerPrix(){
        return 500 + (minutes > 120 ? 100 : 0);
    }


    public int calculerPrix(int nbJours){
        return calculerPrix() * nbJours;
    }

    public int getMinutes() {
        return minutes;
    }

    public String getRealisateur(){
        return realisateur;
    }

    @Override
    public String toString() {
        return super.toString() +" | " + realisateur + ", " + minutes + " min";
    }




}



// /12.1/ Le calculerPrix() de la question 9 est une redéfinition (override) de la méthode abstraite de Document, alors que celui
//      de la question 11 est une surcharge (overload), car sa signature est différente.
//12. 2)Si Livre n'appelle pas super(...), Java insère automatiquement super() sans argument.
//          Document n'a pas de constructeur sans paramètre, donc erreur de compilation.

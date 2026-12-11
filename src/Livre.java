public class Livre extends Document{
    private String auteur;
    private int nbPages;


    public Livre(String code, String titre, int annee, String auteur, int nbPages){
        super(code, titre, annee);
        this.auteur = auteur;
        this.nbPages = nbPages;
    }

    @Override
    public int calculerPrix(){
        return 200;
    }

    public int getNbPages(){
        return nbPages;
    }

    public String getAuteur(){
        return auteur;
    }

    @Override
    public String toString() {
        return super.toString() + " | " + auteur + " , " + nbPages + " p. ";
    }
}

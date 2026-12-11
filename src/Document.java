public abstract class Document implements Empruntable {
    private String code, titre;
    private int annee;
    private boolean emprunte;
    public static final int ANNEE_MIN = 1900;
    private static int nbDocuments = 0;


    // constructeur par defaut
    public Document(String code, String titre, int annee) {
        this.code = code;
        this.titre = titre;
        this.annee = annee;
//        this.emprunte = emprunte;
        nbDocuments++;
    }

    //cons
    public Document(String code, String titre){
        this(code, titre, 2026);
    }

    public void setAnnee(int annee){
        if(annee < ANNEE_MIN || annee > 2026){
            throw new IllegalArgumentException("Annee Invalide! ");
        }
        this.annee = annee;
    }

    public int getAnnee() {
        return annee;
    }


    public abstract int calculerPrix();



    @Override
    public void emprunter() {
        if (emprunte) {
            System.out.println("deja emprunte!!!");
        }else{
            emprunte = true;
        }
    }

    @Override
    public void rendre() {
        emprunte = false;
    }

//    public abstract int calculerPrix();
    public String getTitre(){
        return titre;
    }
    public String getCode(){
        return code;
    }

    @Override
    public boolean estDisponible(){
        return !emprunte;
    }

    public static int getNbDocuments() {
        return nbDocuments;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Document)) return false;
        return code.equals(((Document) o).code);
    }
    @Override
    public String toString() {
        return "[" + code + "] " + titre + " (" + annee + ") - "
                + (estDisponible() ? "disponible" : "emprunte");
    }

}
// Q4: : le code est l'identifiant du document et equals
//      repose dessus, donc il ne doit pas changer après la création. C'est pour ça qu'il n'a pas de setter.


// une Classe est un modele d'implementation et un objet est une instance de la classe
// Peut-on écrire new Document("D1", "Test", 2020)? : NON, car Document ne peut pas etre instanciee


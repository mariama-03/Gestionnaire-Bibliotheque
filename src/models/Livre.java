package models;
import enums.EnumEtatlivre;

public class Livre{
    private int id;
    private String isbn;
    private String titre;
    private String genre;
    private int anneePublication;
    private int auteur_id;

    public Livre(String isbn, String titre, String genre, int anneePublication, int auteur_id) {
        this.isbn             = isbn;
        this.titre            = titre;
        this.genre            = genre;
        this.anneePublication = anneePublication;
        this.auteur_id = auteur_id;
    } 
    public Livre(int id, String isbn, String titre, String genre, int anneePublication, int auteur_id) {
        this.id = id;
        this.anneePublication = anneePublication;
        this.isbn = isbn;
        this.titre = titre;
        this.genre = genre;
    }

    public int getId(){
        return id;
    }

    public void setId(int id){
        this.id = id;
    }

    public int getAnneePublication(){
        return anneePublication;
    }

    public void setAnneePublication(int anneePublication){
        this.anneePublication = anneePublication;
    }

    public String getIsbn(){
        return isbn;
    }

    public void setIsbn(String isbn){
        this.isbn = isbn;
    }

    public String getTitre(){
        return titre;
    }

    public void setTitre(String titre){
        this.titre = titre;
    }

    public String getGenre(){
        return genre;
    }

    public void setGenre(String genre){
        this.genre = genre;
    }
    
    public int getAuteurId(){
        return auteur_id;
    }
    public void setAuteurId(int auteur_id){
        this.auteur_id = auteur_id;
    } 

    public int getNombreExemplaires() throws java.sql.SQLException {
        return requetes.ExemplaireDB.countByLivre(this.id);
    }

    public String toString(){
        return String.format("[Livre #%d] \"%s\" (ISBN: %s, %d) - auteur_id:%d",id, titre, isbn, anneePublication, auteur_id);

    }
    
}
package models;


public class Livre{
    private int id;
    private String isbn;
    private String titre;
    private String genre;
    private int anneePublication;

    public Livre(String isbn, String titre, String genre, int anneePublication) {
        this.isbn             = isbn;
        this.titre            = titre;
        this.genre            = genre;
        this.anneePublication = anneePublication;
    } 
    public Livre(int id, String isbn, String titre, String genre, int anneePublication) {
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
    

    public int getNombreExemplaires() throws java.sql.SQLException {
        return requetes.ExemplaireDB.countByLivre(this.id);
    }

    public String toString(){
        return String.format("[Livre #%d] \"%s\" (ISBN: %s, %d)",id, titre, isbn, anneePublication);

    }
    
}
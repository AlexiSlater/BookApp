package bookapp;


public class Books {
    private String title;
    private String author;
    private String ISBN;

    public Books(String title, String author, String ISBN) {
        this.title = title;
        this.author = author;
        this.ISBN = ISBN;
    }

    public void book(){
    }


    public String getTitle(){
        return title;
    }

    public void setTitle(String name){
        this.title = title;
    }

    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public String getISBN(){
        return ISBN;
    }

    public void setISBN(String ISBN){
        this.ISBN = ISBN;
    }

    @Override
    public String toString(){
        return title + " - " + author + "(" + ISBN + ")";
    }
}


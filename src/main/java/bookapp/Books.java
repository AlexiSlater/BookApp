package bookapp;


public class Books {
    private String title;
    private String author;

    public Books(String title, String author) {

    }

    public void books(){
    }

    public void Person(String name, String email){
        this.title = title;
        this.author = author;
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

    @Override
    public String toString(){
        return title + " (" + author + ")";
    }
}


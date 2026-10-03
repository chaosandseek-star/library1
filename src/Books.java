import java.util.ArrayList;

public class Books {
    private String Title;
    private String Author;
    private int year;
    private boolean Borrowed;

    public Books(String Title, String Author, int year) {
        this.Title = Title;
        this.Author = Author;
        this.year=year;
        this.Borrowed=false;
    }
    public String gettitle(){
        return this.Title;
    }
    public String getAuthor(){
        return this.Author;
    }
    public int getYear(){
        return this.year;
    }
    public boolean getBorrowed(){
        return this.Borrowed;
    }
    public void setBorrowed(){
        this.Borrowed=true;
    }
    public void setreturn(){
        this.Borrowed=false;
    }



}


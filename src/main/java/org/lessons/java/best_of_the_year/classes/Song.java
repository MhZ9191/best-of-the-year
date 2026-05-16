package org.lessons.java.best_of_the_year.classes;

import java.io.Serializable;

public class Song implements Serializable {
    
    private int id;
    private String title;
    private String author;

    public Song(){}

    public Song(int id,String title,String author){
        this.id=id;
        this.title=title;
        this.author=author;
    }

    //GETTER

    public int getId(){
        return this.id;
    }

    public String getTitle(){
        return this.title;
    }

    public String getAuthor(){
        return this.author;
    }

    //SETTER
    public void setId(int id){
        this.id=id;
    }

    public void setTitle(String title){
        this.title=title;
    }

    public void setAuthor(String author){
        this.author=author;
    }
}

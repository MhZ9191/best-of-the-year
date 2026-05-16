package org.lessons.java.best_of_the_year.classes;

import java.io.Serializable;

public class Movie implements Serializable{
    private int id;
    private String title;
    private String image;
    private String description;

    public Movie(){}

    public Movie(int id,String title,String image,String description){
        this.id=id;
        this.title=title;
        this.image=image;
        this.description=description;
    }

    //GETTER
    public int getId(){
        return this.id;
    }

    public String getTitle(){
        return this.title;
    }

    public String getImage(){
        return this.image;
    }

    public String getDescription(){
        return this.description;
    }

    //SETTER
    public void setId(int id){
        this.id=id;
    }

    public void setTitle(String title){
        this.title=title;
    }

    public void setImage(String image){
        this.image=image;
    }

    public void setDescription(String description){
        this.description=description;
    }

    @Override
    public String toString(){
        return String.format("%s",this.title);
    }
}

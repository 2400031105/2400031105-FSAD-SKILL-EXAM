package com.klu.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name="movie")
public class Movie 
{
    @Id
    private int id;

    private String name;

    private String date;

    private String status;

    private double rating;

    public Movie() {}

    public Movie(int id, String name, String date, String status, double rating) 
    {
        this.id = id;
        this.name = name;
        this.date = date;
        this.status = status;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }
}
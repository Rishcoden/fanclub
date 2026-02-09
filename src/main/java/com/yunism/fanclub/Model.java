package com.yunism.fanclub;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "Yuvan")
public class Model {

    @Id
    private int longtime;
    private int peakyear;
    private String song;
    private String bgm;
    private String movie;
    private String fanname;


    public int getLongtime() {
        return longtime;
    }

    public void setLongtime(int longtime) {
        this.longtime = longtime;
    }


    public int getPeakyear() {
        return peakyear;
    }

    public void setPeakyear(int peakyear) {
        this.peakyear = peakyear;
    }


    public String getSong() {
        return song;
    }

    public void setSong(String song) {
        this.song = song;
    }


    public String getBgm() {
        return bgm;
    }

    public void setBgm(String bgm) {
        this.bgm = bgm;
    }


    public String getMovie() {
        return movie;
    }

    public void setMovie(String movie) {
        this.movie = movie;
    }

    public String getFanname() {
        return fanname;
    }

    public void setFanname(String fanname) {
        this.fanname = fanname;
    }
}

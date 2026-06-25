package com.example.icsr;

import java.time.LocalDate;
import java.time.LocalTime;

public class Event {
    private String ETitle;
    private String ECategory;
    private String EDescreption;
    private LocalDate EDate;
    private LocalTime ETime;
    private String ELocation;
    private Integer EticketCapacity;

    public Event(){
        this.ETitle ="";
        this.ECategory = "";
        this.EDescreption = "";
        this.EDate =  LocalDate.of(2024, 0,0);
        this.ETime = LocalTime.of(0, 0);
        this.ELocation = "";
        this.EticketCapacity = 0;
    }

    public Event (String ETitle, String ECategory, String EDescreption, LocalDate EDate,LocalTime ETime, String ELocation, Integer EticketCapacity) {
        this.ETitle = ETitle;
        this.ECategory = ECategory;
        this.EDescreption = EDescreption;
        this.EDate = EDate;
        this.ETime = ETime;
        this.ELocation = ELocation;
        this.EticketCapacity = EticketCapacity;
    }
    public String getETitle() {
        return ETitle;
    }
    public void setETitle(String ETitle) {
        this.ETitle = ETitle;
    }
    public String getECategory () {
        return ECategory;
    }
    public void setECategory (String ECategory) {
        this.ECategory = ECategory;
    }

    public String getEDescreption() {
        return EDescreption;
    }

    public void setEDescreption(String EDescreption) {
        this.EDescreption = EDescreption;
    }
    public LocalDate getEDate () {
        return EDate;
    }

    public void setEDate(LocalDate EDate) {
        this.EDate = EDate;
    }

    public LocalTime getETime() {
        return ETime;
    }

    public void setETime(LocalTime ETime) {
        this.ETime = ETime;
    }
    public String getELocation() {
        return ELocation;
    }

    public void setELocation(String ELocation) {
        this.ELocation = ELocation;
    }
    public Integer getEticketCapacity () {
        return EticketCapacity;
    }

    public void setEticketCapacity(Integer eticketCapacity) {
        EticketCapacity = eticketCapacity;
    }
}

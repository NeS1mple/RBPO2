package ru.mtuci.lab1.model;

public class Hall {
    private Long id;
    private String name;
    private int seatsCount;

    public Hall() {
    }

    public Hall(Long id, String name, int seatsCount) {
        this.id = id;
        this.name = name;
        this.seatsCount = seatsCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getSeatsCount() {
        return seatsCount;
    }

    public void setSeatsCount(int seatsCount) {
        this.seatsCount = seatsCount;
    }
}
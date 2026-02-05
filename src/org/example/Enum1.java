package org.example;

public enum Enum1 {


    CONSTANT1("first constant"),
    CONSTANT2("second constant"),
    CONSTANT3("third constant"),
    CONSTANT4("fourth constant");


    Enum1() {
    }

    private String Description;

    Enum1(String description) {
        Description = description;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    };







}

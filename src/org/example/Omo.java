package org.example;


public enum Omo {


    CONSTANT1("Red"),
    CONSTANT2("Black "),
    ;


    private String Things;

    Omo(String things) {
        Things = things;
    }

    public String getThings() {
        return Things;
    }

    public void setThings(String things) {
        Things = things;
    }
}

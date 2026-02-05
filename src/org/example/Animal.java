package org.example;

public class Animal {


    private String eye;
    private String nose;
    private String height;

    public Animal(String eye, String nose, String height) {
        this.eye = eye;
        this.nose = nose;
        this.height = height;
    }

    public Animal() {
    }

    public String getEye() {
        return eye;
    }

    public void setEye(String eye) {
        this.eye = eye;
    }

    public String getNose() {
        return nose;
    }

    public void setNose(String nose) {
        this.nose = nose;
    }

    public String getHeight() {
        return height;
    }

    public void setHeight(String height) {
        this.height = height;
    }

    public String AnimalSound(){
        return "hello world";
    }




}


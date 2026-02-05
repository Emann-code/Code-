package org.example;

public class Aptech {

    private String jubri = "Adse1";
    private  String rotimi = "adse2";
    private String lawal = "server security";

    public Aptech(String jubri, String rotimi, String lawal) {
        this.jubri = jubri;
        this.rotimi = rotimi;
        this.lawal = lawal;
    }

    public Aptech() {
    }

    public String getJubri() {
        return jubri;
    }

    public void setJubri(String jubri) {
        this.jubri = jubri;
    }

    public String getRotimi() {
        return rotimi;
    }

    public void setRotimi(String rotimi) {
        this.rotimi = rotimi;
    }

    public String getLawal() {
        return lawal;
    }

    public void setLawal(String lawal) {
        this.lawal = lawal;
    }
}


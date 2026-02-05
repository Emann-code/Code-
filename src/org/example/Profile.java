package org.example;

import java.time.LocalDateTime;

public class Profile {
    public static PersonalAcademicInfo PersonalAcademicInfo;
    private String name;
    private String state;
    private String location;
    private Integer age;
    private LocalDateTime date;



    public Profile(String name, String state, String location, Integer age, LocalDateTime date) {
        this.name = name;
        this.state = state;
        this.location = location;
        this.age = age;
        this.date = date;
    }

    public Profile() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public static class PersonalAcademicInfo{

        private String schoolName;
        private String schoolLocation;
        private LocalDateTime starDate;

        public PersonalAcademicInfo(String schoolName, String schoolLocation, LocalDateTime starDate) {
            this.schoolName = schoolName;
            this.schoolLocation = schoolLocation;
            this.starDate = starDate;
        }

        public PersonalAcademicInfo() {
        }

        public String getSchoolName() {
            return schoolName;
        }

        public void setSchoolName(String schoolName) {
            this.schoolName = schoolName;
        }

        public String getSchoolLocation() {
            return schoolLocation;
        }

        public void setSchoolLocation(String schoolLocation) {
            this.schoolLocation = schoolLocation;
        }

        public LocalDateTime getStarDate() {
            return starDate;
        }

        public void setStarDate(LocalDateTime starDate) {
            this.starDate = starDate;
        }
    }



}


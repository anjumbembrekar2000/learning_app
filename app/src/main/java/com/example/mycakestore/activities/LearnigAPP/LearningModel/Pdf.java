package com.example.mycakestore.activities.LearnigAPP.LearningModel;

public class Pdf {
    private String name;
    private String url;

    public Pdf() {
        // Firestore needs this
    }

    public Pdf(String name, String url) {
        this.name = name;
        this.url = url;
    }

    public String getName() {
        return name;
    }

    public String getUrl() {
        return url;
    }
}

package com.example.catalogapp;

public class Cafe {
    private String title;
    private String description;
    private String category;
    private int imageResId;
    private boolean isFavourite;

    public String link;

    public Cafe(String title, String description, String category, String link, int imageResId) {
        this.title = title;
        this.description = description;
        this.category = category;
        this.link = link;
        this.imageResId = imageResId;
        this.isFavourite = false;
    }

    public String getLink() {
        return link;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getCategory() { return category; }
    public int getImageResId() { return imageResId; }

    public boolean isFavourite() { return isFavourite; }
    public void setFavourite(boolean favourite) { isFavourite = favourite; }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Cafe cafe = (Cafe) obj;
        return title.equals(cafe.title); // compare by title
    }

    @Override
    public int hashCode() {
        return title.hashCode();
    }
}

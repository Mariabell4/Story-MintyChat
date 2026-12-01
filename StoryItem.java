package com.example.mintychat;

public class StoryItem {
    private final String nama;
    private final String ikon;
    private final String caption;
    private final boolean adalahMyStory;

    public StoryItem(String nama, String ikon, String caption, boolean adalahMyStory) {
        this.nama = nama;
        this.ikon = ikon;
        this.caption = caption;
        this.adalahMyStory = adalahMyStory;
    }

    public String getNama() {
        return nama;
    }

    public String getIkon() {
        return ikon;
    }

    public String getCaption() {
        return caption;
    }

    public boolean isAdalahMyStory() {
        return adalahMyStory;
    }
}

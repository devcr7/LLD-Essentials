package org.example.behavioral_design_patterns.iterator;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    private final List<String> songs;

    public Playlist() {
        this.songs = new ArrayList<>();
    }

    public PlaylistIterator iterator(String type) {
        switch (type) {
            case "shuffled" -> {
                System.out.println("Shuffled playlist initialised.");
                return new ShuffledPlaylistIterator(this);
            }
            case "fav" -> {
                System.out.println("Favorite playlist initialised.");
                return new FavPlaylistIterator(this);
            }
            default -> {
                System.out.println("Simple playlist initialised.");
                return new SimplePlaylistIterator(this);
            }
        }
    }

    public void addSong(String song) {
        songs.add(song);
    }

    public List<String> getSongs() {
        return songs;
    }
}

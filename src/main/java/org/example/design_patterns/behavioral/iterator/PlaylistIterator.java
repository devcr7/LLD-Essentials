package org.example.design_patterns.behavioral.iterator;

public abstract class PlaylistIterator {
    protected Playlist playlist;
    protected int index;

    protected PlaylistIterator(Playlist playlist, int index) {
        this.playlist = playlist;
        this.index = index;
    }

    public abstract Boolean hasNext();
    public abstract String next();
}

package org.example.design_patterns.behavioral.iterator;

public class SimplePlaylistIterator extends PlaylistIterator {

    public SimplePlaylistIterator(Playlist playlist) {
        super(playlist, 0);
    }

    @Override
    public Boolean hasNext() {
        return index < playlist.getSongs().size();
    }

    @Override
    public String next() {
        return playlist.getSongs().get(index++);
    }
}

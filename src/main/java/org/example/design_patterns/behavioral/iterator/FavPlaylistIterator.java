package org.example.design_patterns.behavioral.iterator;

public class FavPlaylistIterator extends PlaylistIterator {
    public FavPlaylistIterator(Playlist playlist) {
        super(playlist, 0);
    }

    @Override
    public Boolean hasNext() {
        while (index < playlist.getSongs().size()) {
            if (playlist.getSongs().get(index).contains(
                    "Fav")) {
                return true;
            }
            index++;
        }
        return false;
    }

    @Override
    public String next() {
        return playlist.getSongs().get(index++);
    }
}

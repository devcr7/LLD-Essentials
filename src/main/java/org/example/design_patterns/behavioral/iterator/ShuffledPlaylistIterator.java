package org.example.design_patterns.behavioral.iterator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShuffledPlaylistIterator extends PlaylistIterator {
    private List<String> shuffledPlaylist;
    public ShuffledPlaylistIterator(Playlist playlist) {
        super(playlist, 0);
        shuffledPlaylist = new ArrayList<>(playlist.getSongs());
        Collections.shuffle(shuffledPlaylist);
    }

    @Override
    public Boolean hasNext() {
        return index < shuffledPlaylist.size();
    }

    @Override
    public String next() {
        return shuffledPlaylist.get(index++);
    }
}

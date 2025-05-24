package org.example.design_patterns.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel implements Channel{
    private final List<Subscriber> subscribers;
    private String currentVideo;

    public YouTubeChannel() {
        this.subscribers = new ArrayList<>();
    }
    
    @Override
    public void notifySubscribers() {
        for(Subscriber subscriber: subscribers) {
            String message = "Hey " + subscriber.getName() + ", " + currentVideo + " video has been released, please watch!";
            subscriber.update(message);
        }
    }

    @Override
    public void addSubscriber(Subscriber subscriber) {
        System.out.println("Adding " + subscriber.getName() + " as a subscriber.");
        subscribers.add(subscriber);
    }

    @Override
    public void removeSubscriber(Subscriber subscriber) {
        System.out.println("Removing " + subscriber.getName() + " as a subscriber.");
        subscribers.remove(subscriber);
    }

    @Override
    public void uploadVideo(String video) {
        currentVideo = video;
        System.out.println("Uploading "+ video + "...");
        notifySubscribers();
    }
}

package org.example.behavioral_design_patterns.observer;

public interface Channel {
    void uploadVideo(String video);
    void notifySubscribers();
    void addSubscriber(Subscriber subscriber);
    void removeSubscriber(Subscriber subscriber);
}

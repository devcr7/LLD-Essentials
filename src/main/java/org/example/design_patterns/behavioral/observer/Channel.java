package org.example.design_patterns.behavioral.observer;

public interface Channel {
    void uploadVideo(String video);
    void notifySubscribers();
    void addSubscriber(Subscriber subscriber);
    void removeSubscriber(Subscriber subscriber);
}

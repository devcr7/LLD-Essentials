package org.example.behavioral_design_patterns.observer;

public class YouTubeSubscriber extends Subscriber{

    public YouTubeSubscriber(String name, String email) {
        super(name, email);
    }

    @Override
    public void subscribeChannel(Channel channel) {
        channel.addSubscriber(this);
    }

    @Override
    public void unSubscribeChannel(Channel channel) {
        channel.removeSubscriber(this);
    }

    @Override
    public void update(String message) {
        System.out.println(message);
    }
}

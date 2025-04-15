package org.example.behavioral_design_patterns.observer;

public abstract class Subscriber {
    protected final String name;
    protected final String email;

    public abstract void subscribeChannel(Channel channel);
    public abstract void unSubscribeChannel(Channel channel);
    public abstract void update(String message);

    protected Subscriber(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}

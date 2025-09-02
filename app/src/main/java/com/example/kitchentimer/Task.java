// Task.java
package com.example.kitchentimer;

public class Task {
    private String name;
    private long durationInMillis; // Duration in milliseconds

    public Task(String name, long durationInMillis) {
        this.name = name;
        this.durationInMillis = durationInMillis;
    }

    public String getName() {
        return name;
    }

    public long getDurationInMillis() {
        return durationInMillis;
    }
}
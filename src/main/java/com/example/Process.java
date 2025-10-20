package com.example;

public class Process {
    String id;
    int burstTime;
    int waitingTime;
    int turnAroundTime;

    Process(String id, int bt) {
        this.id = id;
        this.burstTime = bt;
    }
}

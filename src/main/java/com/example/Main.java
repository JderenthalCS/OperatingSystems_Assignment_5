package com.example;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Operating Systems: Assignment #5
 * Q4: Compute waiting time and turnaround time for FCFS and SJF.
 */
public class Main {
    public static void main(String[] args) {
        // Q2 burst times for P1–P5 (all arrive at t=0)
        List<Process> base = Arrays.asList(
                new Process("P1", 2),
                new Process("P2", 1),
                new Process("P3", 8),
                new Process("P4", 4),
                new Process("P5", 5)
        );

        // FCFS
        List<Process> fcfsList = copyOf(base);
        runFCFS(fcfsList);
        System.out.println(" FCFS  ");
        printTable(fcfsList);

        // SJF (non-preemptive)
        List<Process> sjfList = copyOf(base);
        runSJF(sjfList);
        System.out.println("\n  (Non-Preemptive)  ");
        printTable(sjfList);
    }

    static List<Process> copyOf(List<Process> src) {
        List<Process> out = new ArrayList<>();
        for (Process p : src) out.add(new Process(p.id, p.burstTime));
        return out;
    }

    // First-Come, First-Served
    static void runFCFS(List<Process> list) {
        int currentTime = 0;
        for (Process p : list) {
            p.waitingTime = currentTime;
            p.turnAroundTime = p.waitingTime + p.burstTime;
            currentTime += p.burstTime;
        }
    }

    // Shortest Job First (Non-Preemptive)
    static void runSJF(List<Process> list) {
        list.sort(Comparator.comparingInt(proc -> proc.burstTime)); // smallest first
        int currentTime = 0;
        for (Process p : list) {
            p.waitingTime = currentTime;
            p.turnAroundTime = p.waitingTime + p.burstTime;
            currentTime += p.burstTime;
        }
    }

    static void printTable(List<Process> list) {
        System.out.println("Process | Waiting Time | Turnaround Time");
        int totalWT = 0, totalTAT = 0;
        for (Process p : list) {
            System.out.printf("%6s  | %12d | %15d%n",
                    p.id, p.waitingTime, p.turnAroundTime);
            totalWT += p.waitingTime;
            totalTAT += p.turnAroundTime;
        }
        System.out.printf("Average Waiting Time: %.2f%n", totalWT / (double) list.size());
        System.out.printf("Average Turnaround Time: %.2f%n", totalTAT / (double) list.size());
    }
}

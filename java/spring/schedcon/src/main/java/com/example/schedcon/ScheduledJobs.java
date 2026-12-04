package com.example.schedcon;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import static com.example.schedcon.Utils.print;
import static com.example.schedcon.Utils.sleepForRandomDuration;

@Component
public class ScheduledJobs {

    @Scheduled(fixedDelay = 2_000, initialDelay = 0)
    public void jobOne() {
        print("1");
        sleepForRandomDuration(5_000);
        print("1-");
    }

    @Scheduled(fixedDelay = 2_000, initialDelay = 500)
    public void jobTwo() {
        print("   2");
        sleepForRandomDuration(5_000);
        print("   2-");
    }

    @Scheduled(fixedDelay = 2_000, initialDelay = 1_000)
    public void jobThree() {
        print("     3");
        sleepForRandomDuration(5_000);
        print("     3-");
    }

    @Scheduled(fixedDelay = 2_000, initialDelay = 1_500)
    public void jobFour() {
        print("         4");
        sleepForRandomDuration(5_000);
        print("         4-");
    }

    @Scheduled(fixedDelay = 2_000, initialDelay = 2_000)
    public void jobFive() {
        print("             5");
        sleepForRandomDuration(5_000);
        print("             5-");
    }
}

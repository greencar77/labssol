package com.example.schedcon;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import static com.example.schedcon.Utils.print;
import static com.example.schedcon.Utils.sleepForRandomDuration;

//@Component
public class VariousTypesJobs {

    @Scheduled(fixedDelay = 20_000)
    public void jobOne() {
        print("1");
        sleepForRandomDuration(5_000);
        print("1-");
    }

//    @Scheduled(fixedDelay = 2_000)
//    public void jobTwo() {
//        print("   2");
//        sleepForRandomDuration(5_000);
//        print("   2-");
//    }
}

package com.project.bit_and_bite.core.logging;

import org.hibernate.SessionFactory;
import org.springframework.stereotype.Component;

//@Component
public class DatabaseConnectionLogger {

    public DatabaseConnectionLogger(SessionFactory sessionFactory) {
        new Thread(() -> {
            while (true) {
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

                System.out.println("Opened connections: " + sessionFactory.getStatistics().getSessionOpenCount());
                System.out.println("Closed connections: " + sessionFactory.getStatistics().getSessionCloseCount());
            }

        }).start();
    }
}

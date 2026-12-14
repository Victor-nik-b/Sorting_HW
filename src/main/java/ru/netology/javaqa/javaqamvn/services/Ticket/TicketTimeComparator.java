package ru.netology.javaqa.javaqamvn.services.Ticket;

import java.time.Duration;
import java.util.Comparator;

public class TicketTimeComparator implements Comparator<Ticket> {

    @Override
    public int compare(Ticket t1, Ticket t2) {
        Duration delta1 = t1.getFlightDuration();
        Duration delta2 = t2.getFlightDuration();
        if (delta1.compareTo(delta2) < 0) {
            return -1;
        } else if (delta1.compareTo(delta2) > 0) {
            return 1;
        } else {
            return 0;
        }
    }
}

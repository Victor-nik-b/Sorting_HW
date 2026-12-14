package ru.netology.javaqa.javaqamvn.services.Ticket;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Objects;

public class Ticket implements Comparable<Ticket> {
    private String origin; // аэропорт откуда
    private String destination; // аэропорт куда
    protected int price; // цена
    private LocalTime deptTime; // время вылета (по москве)
    private LocalTime arrvTime; // время прилёта (по москве)

    public Ticket(String origin, String destination, int price, LocalTime deptTime, LocalTime arrvTime) {
        this.origin = origin;
        this.destination = destination;
        this.price = price;
        this.deptTime = deptTime;
        this.arrvTime = arrvTime;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public int getPrice() {
        return price;
    }

    public LocalTime getDeptTime() {
        return deptTime;
    }

    public LocalTime getArrvTime() {
        return arrvTime;
    }

    public Duration getFlightDuration() { // считаем, что все рейсы начинаются и заканчиваются в один день
        Duration duration = Duration.between(deptTime, arrvTime);
        return duration;
    }

    @Override
    public int compareTo(Ticket o) {
        if (this.price < o.price) {
            return -1;
        } else if (this.price > o.price) {
            return 1;
        } else {
            return 0;
        }
    }

    // Вспомогательные методы для корректной работы equals
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Ticket ticket = (Ticket) o;
        return price == ticket.price && deptTime == ticket.deptTime && arrvTime == ticket.arrvTime && origin.equals(ticket.origin) && destination.equals(ticket.destination);
    }

    @Override
    public int hashCode() {

        return Objects.hash(origin, destination, price, deptTime, arrvTime);
    }

}

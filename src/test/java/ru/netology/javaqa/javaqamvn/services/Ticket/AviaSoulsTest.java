package ru.netology.javaqa.javaqamvn.services.Ticket;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalTime;
import java.util.Comparator;

class AviaSoulsTest {

    // тесты компаратора стоимости билета - больше, меньше, равно
    @Test
    public void shouldCompareTickets1vs2() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));

        int expected = -1;
        int actual = ticket1.compareTo(ticket2);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareTickets2vs1() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));

        int expected = 1;
        int actual = ticket2.compareTo(ticket1);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareTickets1eq3() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40)); // 2:40
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30)); // 2:30
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50)); // 2:20

        int expected = 0;
        int actual = ticket1.compareTo(ticket3);
        Assertions.assertEquals(expected, actual);
    }

/*
 тест поиска по пункту вылета/прилета, сортировки по цене тикета
 несколько тикетов
 один тикет
 ни одного тикета
*/

    @Test
    public void shouldGetSearchResultSortedByPriceAscending() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50));
        Ticket ticket4 = new Ticket("AER", "SVO", 17000, LocalTime.of(11, 10), LocalTime.of(14, 50));
        Ticket ticket5 = new Ticket("ROV", "SVO", 10500, LocalTime.of(10, 30), LocalTime.of(12, 20));
        Ticket ticket6 = new Ticket("MRV", "SVO", 9500, LocalTime.of(18, 30), LocalTime.of(21, 10));
        Ticket ticket7 = new Ticket("AER", "MRV", 7500, LocalTime.of(9, 30), LocalTime.of(11, 0));
        Ticket ticket8 = new Ticket("AER", "MRV", 7500, LocalTime.of(18, 30), LocalTime.of(20, 10));

        AviaSouls tickets = new AviaSouls();
        tickets.add(ticket1);
        tickets.add(ticket2);
        tickets.add(ticket3);
        tickets.add(ticket4);
        tickets.add(ticket5);
        tickets.add(ticket6);
        tickets.add(ticket7);
        tickets.add(ticket8);

        Ticket[] expected = {ticket6, ticket1, ticket3, ticket2};
        Ticket[] actual = tickets.search("MRV", "SVO");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldGetSearchResultForOneTicket() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50));
        Ticket ticket4 = new Ticket("AER", "SVO", 17000, LocalTime.of(11, 10), LocalTime.of(14, 50));
        Ticket ticket5 = new Ticket("ROV", "SVO", 10500, LocalTime.of(10, 30), LocalTime.of(12, 20));
        Ticket ticket6 = new Ticket("MRV", "SVO", 9500, LocalTime.of(18, 30), LocalTime.of(21, 10));
        Ticket ticket7 = new Ticket("AER", "MRV", 7500, LocalTime.of(9, 30), LocalTime.of(11, 0));
        Ticket ticket8 = new Ticket("AER", "MRV", 7500, LocalTime.of(18, 30), LocalTime.of(20, 10));

        AviaSouls tickets = new AviaSouls();
        tickets.add(ticket1);
        tickets.add(ticket2);
        tickets.add(ticket3);
        tickets.add(ticket4);
        tickets.add(ticket5);
        tickets.add(ticket6);
        tickets.add(ticket7);
        tickets.add(ticket8);

        Ticket[] expected = {ticket4};
        Ticket[] actual = tickets.search("AER", "SVO");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldGetSearchResultSortedByPriceAscendingAnotherRoute() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50));
        Ticket ticket4 = new Ticket("AER", "SVO", 17000, LocalTime.of(11, 10), LocalTime.of(14, 50));
        Ticket ticket5 = new Ticket("ROV", "SVO", 10500, LocalTime.of(10, 30), LocalTime.of(12, 20));
        Ticket ticket6 = new Ticket("MRV", "SVO", 9500, LocalTime.of(18, 30), LocalTime.of(21, 10));
        Ticket ticket7 = new Ticket("AER", "MRV", 7500, LocalTime.of(9, 30), LocalTime.of(11, 0));
        Ticket ticket8 = new Ticket("AER", "MRV", 7500, LocalTime.of(18, 30), LocalTime.of(20, 10));

        AviaSouls tickets = new AviaSouls();
        tickets.add(ticket1);
        tickets.add(ticket2);
        tickets.add(ticket3);
        tickets.add(ticket4);
        tickets.add(ticket5);
        tickets.add(ticket6);
        tickets.add(ticket7);
        tickets.add(ticket8);

        Ticket[] expected = {ticket7, ticket8};
        Ticket[] actual = tickets.search("AER", "MRV");
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldGetSearchResultForNoneTicket() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50));
        Ticket ticket4 = new Ticket("AER", "SVO", 17000, LocalTime.of(11, 10), LocalTime.of(14, 50));
        Ticket ticket5 = new Ticket("ROV", "SVO", 10500, LocalTime.of(10, 30), LocalTime.of(12, 20));
        Ticket ticket6 = new Ticket("MRV", "SVO", 9500, LocalTime.of(18, 30), LocalTime.of(21, 10));
        Ticket ticket7 = new Ticket("AER", "MRV", 7500, LocalTime.of(9, 30), LocalTime.of(11, 0));
        Ticket ticket8 = new Ticket("AER", "MRV", 7500, LocalTime.of(18, 30), LocalTime.of(20, 10));

        AviaSouls tickets = new AviaSouls();
        tickets.add(ticket1);
        tickets.add(ticket2);
        tickets.add(ticket3);
        tickets.add(ticket4);
        tickets.add(ticket5);
        tickets.add(ticket6);
        tickets.add(ticket7);
        tickets.add(ticket8);

        Ticket[] expected = {};
        Ticket[] actual = tickets.search("SVO", "MRV");
        Assertions.assertArrayEquals(expected, actual);
    }

    // тесты компаратора длительности полета больше, меньше, равно

    @Test
    public void shouldCompareFlightDuration1vs2() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 20), LocalTime.of(16, 40)); // 2:20
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30)); // 2:30
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50)); // 2:20

        TicketTimeComparator comparator = new TicketTimeComparator();
        int expected = -1;
        int actual = comparator.compare(ticket1, ticket2);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareFlightDuration2vs1() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 20), LocalTime.of(16, 40)); // 2:20
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30)); // 2:30
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50)); // 2:20

        TicketTimeComparator comparator = new TicketTimeComparator();
        int expected = 1;
        int actual = comparator.compare(ticket2, ticket1);
        Assertions.assertEquals(expected, actual);
    }

    @Test
    public void shouldCompareFlightDuration1eq2() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 20), LocalTime.of(16, 40)); // 2:20
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30)); // 2:30
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50)); // 2:20

        TicketTimeComparator comparator = new TicketTimeComparator();
        int expected = 0;
        int actual = comparator.compare(ticket1, ticket3);
        Assertions.assertEquals(expected, actual);
    }

    /* тесты сортировки тикетов по времени полета
    несколько тикетов
    один тикет
    ни одного тикета
    */
    @Test
    public void shouldGetTicketsSortedByFlightTime() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50));
        Ticket ticket4 = new Ticket("AER", "SVO", 17000, LocalTime.of(11, 10), LocalTime.of(14, 50));
        Ticket ticket5 = new Ticket("ROV", "SVO", 10500, LocalTime.of(10, 30), LocalTime.of(12, 20));
        Ticket ticket6 = new Ticket("MRV", "SVO", 9500, LocalTime.of(18, 30), LocalTime.of(21, 10));
        Ticket ticket7 = new Ticket("AER", "MRV", 7500, LocalTime.of(9, 30), LocalTime.of(11, 0));
        Ticket ticket8 = new Ticket("AER", "MRV", 7500, LocalTime.of(18, 30), LocalTime.of(20, 10));

        AviaSouls tickets = new AviaSouls();
        tickets.add(ticket1);
        tickets.add(ticket2);
        tickets.add(ticket3);
        tickets.add(ticket4);
        tickets.add(ticket5);
        tickets.add(ticket6);
        tickets.add(ticket7);
        tickets.add(ticket8);

        Comparator<Ticket> timeComparator = new TicketTimeComparator();
        Ticket[] expected = {ticket3, ticket2, ticket1, ticket6};
        Ticket[] actual = tickets.searchAndSortBy("MRV", "SVO", timeComparator);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldGetSortedByFlightTimeOneTicket() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50));
        Ticket ticket4 = new Ticket("AER", "SVO", 17000, LocalTime.of(11, 10), LocalTime.of(14, 50));
        Ticket ticket5 = new Ticket("ROV", "SVO", 10500, LocalTime.of(10, 30), LocalTime.of(12, 20));
        Ticket ticket6 = new Ticket("MRV", "SVO", 9500, LocalTime.of(18, 30), LocalTime.of(21, 10));
        Ticket ticket7 = new Ticket("AER", "MRV", 7500, LocalTime.of(9, 30), LocalTime.of(11, 0));
        Ticket ticket8 = new Ticket("AER", "MRV", 7500, LocalTime.of(18, 30), LocalTime.of(20, 10));

        AviaSouls tickets = new AviaSouls();
        tickets.add(ticket1);
        tickets.add(ticket2);
        tickets.add(ticket3);
        tickets.add(ticket4);
        tickets.add(ticket5);
        tickets.add(ticket6);
        tickets.add(ticket7);
        tickets.add(ticket8);

        Comparator<Ticket> timeComparator = new TicketTimeComparator();
        Ticket[] expected = {ticket5};
        Ticket[] actual = tickets.searchAndSortBy("ROV", "SVO", timeComparator);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldGetSortedByFlightTimeNoneTicket() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50));
        Ticket ticket4 = new Ticket("AER", "SVO", 17000, LocalTime.of(11, 10), LocalTime.of(14, 50));
        Ticket ticket5 = new Ticket("ROV", "SVO", 10500, LocalTime.of(10, 30), LocalTime.of(12, 20));
        Ticket ticket6 = new Ticket("MRV", "SVO", 9500, LocalTime.of(18, 30), LocalTime.of(21, 10));
        Ticket ticket7 = new Ticket("AER", "MRV", 7500, LocalTime.of(9, 30), LocalTime.of(11, 0));
        Ticket ticket8 = new Ticket("AER", "MRV", 7500, LocalTime.of(18, 30), LocalTime.of(20, 10));

        AviaSouls tickets = new AviaSouls();
        tickets.add(ticket1);
        tickets.add(ticket2);
        tickets.add(ticket3);
        tickets.add(ticket4);
        tickets.add(ticket5);
        tickets.add(ticket6);
        tickets.add(ticket7);
        tickets.add(ticket8);

        Comparator<Ticket> timeComparator = new TicketTimeComparator();
        Ticket[] expected = {};
        Ticket[] actual = tickets.searchAndSortBy("SVO", "ROV", timeComparator);
        Assertions.assertArrayEquals(expected, actual);
    }

    @Test
    public void shouldGetSortedByFlightTimeAnotherRoute() {
        Ticket ticket1 = new Ticket("MRV", "SVO", 12000, LocalTime.of(14, 0), LocalTime.of(16, 40));
        Ticket ticket2 = new Ticket("MRV", "SVO", 13000, LocalTime.of(11, 0), LocalTime.of(13, 30));
        Ticket ticket3 = new Ticket("MRV", "SVO", 12000, LocalTime.of(15, 30), LocalTime.of(17, 50));
        Ticket ticket4 = new Ticket("AER", "SVO", 17000, LocalTime.of(11, 10), LocalTime.of(14, 50));
        Ticket ticket5 = new Ticket("ROV", "SVO", 10500, LocalTime.of(10, 30), LocalTime.of(12, 20));
        Ticket ticket6 = new Ticket("MRV", "SVO", 9500, LocalTime.of(18, 30), LocalTime.of(21, 10));
        Ticket ticket7 = new Ticket("AER", "MRV", 7500, LocalTime.of(9, 30), LocalTime.of(11, 0));
        Ticket ticket8 = new Ticket("AER", "MRV", 7500, LocalTime.of(18, 30), LocalTime.of(20, 10));

        AviaSouls tickets = new AviaSouls();
        tickets.add(ticket1);
        tickets.add(ticket2);
        tickets.add(ticket3);
        tickets.add(ticket4);
        tickets.add(ticket5);
        tickets.add(ticket6);
        tickets.add(ticket7);
        tickets.add(ticket8);

        Comparator<Ticket> timeComparator = new TicketTimeComparator();
        Ticket[] expected = {ticket7, ticket8};
        Ticket[] actual = tickets.searchAndSortBy("AER", "MRV", timeComparator);
        Assertions.assertArrayEquals(expected, actual);
    }

}
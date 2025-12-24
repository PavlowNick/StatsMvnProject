package ru.netology.statsmvnproject.services;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StatsServiceTest {

        long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

        @Test
        public void shouldCalculateSum() {
            StatsService service = new StatsService();
            long expected = 180;

            long actual = service.sum(sales);

            assertEquals(expected, actual);
        }

        @Test
        public void shouldCalculateAverage() {
            StatsService service = new StatsService();
            long expected = 15;

            long actual = service.average(sales);

            assertEquals(expected, actual);
        }

        @Test
        public void shouldFindMaxMonth() {
            StatsService service = new StatsService();
            int expected = 8; // последний месяц с максимумом (20)

            int actual = service.maxSales(sales);

            assertEquals(expected, actual);
        }

        @Test
        public void shouldFindMinMonth() {
            StatsService service = new StatsService();
            int expected = 9; // месяц с минимальными продажами (7)

            int actual = service.minSales(sales);

            assertEquals(expected, actual);
        }

        @Test
        public void shouldCountMonthsBelowAverage() {
            StatsService service = new StatsService();
            int expected = 5;

            int actual = service.monthsBelowAverage(sales);

            assertEquals(expected, actual);
        }

        @Test
        public void shouldCountMonthsAboveAverage() {
            StatsService service = new StatsService();
            int expected = 5;

            int actual = service.monthsAboveAverage(sales);

            assertEquals(expected, actual);
        }
    }

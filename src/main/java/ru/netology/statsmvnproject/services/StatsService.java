package ru.netology.statsmvnproject.services;


public class StatsService {

    // Сумма всех продаж
    public long sum(long[] sales) {
        long total = 0;
        for (long sale : sales) {
            total += sale;
        }
        return total;
    }

    // Среднее значение
    public long average(long[] sales) {
        return sum(sales) / sales.length;
    }

    // Месяц максимальных продаж (последний)
    public int maxSales(long[] sales) {
        int maxMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }
        return maxMonth + 1;
    }

    // Месяц минимальных продаж (последний)
    public int minSales(long[] sales) {
        int minMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }
        return minMonth + 1;
    }

    // Количество месяцев ниже среднего
    public int monthsBelowAverage(long[] sales) {
        long avg = average(sales);
        int count = 0;

        for (long sale : sales) {
            if (sale < avg) {
                count++;
            }
        }
        return count;
    }

    // Количество месяцев выше среднего
    public int monthsAboveAverage(long[] sales) {
        long avg = average(sales);
        int count = 0;

        for (long sale : sales) {
            if (sale > avg) {
                count++;
            }
        }
        return count;
    }
}
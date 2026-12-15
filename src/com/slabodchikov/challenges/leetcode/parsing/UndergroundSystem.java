package com.slabodchikov.challenges.leetcode.parsing;

import java.util.HashMap;
import java.util.Map;

public class UndergroundSystem {

    private final Map<String, Statistics> statistics;
    private final Map<Integer, CheckInRecord> checkInData;

    public UndergroundSystem() {
        statistics = new HashMap<>();
        checkInData = new HashMap<>();
    }

    public void checkIn(int id, String stationName, int t) {
        checkInData.put(id, new CheckInRecord(stationName, t));
    }

    public void checkOut(int id, String stationName, int t) {
        CheckInRecord checkInRecord = checkInData.remove(id);
        String statisticsKey = getStatisticKey(checkInRecord.stationName, stationName);
        Statistics routeStatistics = statistics.get(statisticsKey);
        if (routeStatistics == null) {
            routeStatistics = new Statistics(t - checkInRecord.startTime, 1);
        } else {
            double currentAverage = routeStatistics.averageTime;
            double newAverageTime = ((currentAverage * routeStatistics.numberOfRecords) + t - checkInRecord.startTime)
                    / (routeStatistics.numberOfRecords + 1);
            routeStatistics = new Statistics(newAverageTime, routeStatistics.numberOfRecords + 1);
        }
        statistics.put(statisticsKey, routeStatistics);
    }

    public double getAverageTime(String startStation, String endStation) {
        return statistics.get(getStatisticKey(startStation, endStation)).averageTime;
    }

    private String getStatisticKey(String startStation, String endStation) {
        return String.join("_", startStation, endStation);
    }

    private record Statistics(double averageTime, int numberOfRecords) {
    }

    private record CheckInRecord(String stationName, int startTime) {
    }
}

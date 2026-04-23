package com.lpu.onlinetesttt;

import java.util.HashMap;

public class ActivityAggregator {

    private HashMap<String, Integer> map = new HashMap<>();

    public void addActivity(String userId) {
        map.put(userId, map.getOrDefault(userId, 0) + 1);
    }

    public HashMap<String, Integer> getData() {
        return map;
    }
}

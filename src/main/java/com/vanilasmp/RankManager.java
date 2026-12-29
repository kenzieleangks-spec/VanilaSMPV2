package com.vanilasmp;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class RankManager {

    private final List<Rank> ranks = new ArrayList<>();

    public RankManager(VanilaSMP plugin) {
        var list = plugin.getConfig().getMapList("ranks");
        for (var map : list) {
            String name = String.valueOf(map.get("name"));
            int points = ((Number) map.get("points")).intValue();
            ranks.add(new Rank(name, points));
        }
        ranks.sort(Comparator.comparingInt(r -> r.points));
    }

    public Rank getRank(int points) {
        Rank result = ranks.isEmpty() ? new Rank("Newbie", 0) : ranks.get(0);
        for (Rank r : ranks) {
            if (points >= r.points) result = r;
            else break;
        }
        return result;
    }

    public Rank getNextRank(int points) {
        for (Rank r : ranks) {
            if (points < r.points) return r;
        }
        return null;
    }

    public int getProgressPercent(int points) {
        Rank current = getRank(points);
        Rank next = getNextRank(points);
        if (next == null) return 100;
        int range = next.points - current.points;
        int progress = points - current.points;
        if (range <= 0) return 100;
        return (int) Math.min(100, Math.max(0, (progress * 100L) / range));
    }

    public List<Rank> getRanks() {
        return ranks;
    }

    public static class Rank {
        public final String name;
        public final int points;

        public Rank(String name, int points) {
            this.name = name;
            this.points = points;
        }
    }
}

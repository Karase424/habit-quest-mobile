package com.example.habitquestmobile;

import java.util.List;

public class ProfileModel {
    private String username;
    private int level;
    private int xp;
    private int nextLevelXp;
    private long totalCompleted;
    private List<AchievementModel> achievements;

    public String getUsername() { return username; }
    public int getLevel() { return level; }
    public int getXp() { return xp; }
    public int getNextLevelXp() { return nextLevelXp; }
    public long getTotalCompleted() { return totalCompleted; }
    public List<AchievementModel> getAchievements() { return achievements; }

    public static class AchievementModel {
        private Long id;
        private String name;
        private String description;

        public String getName() { return name; }
        public String getDescription() { return description; }
    }
}

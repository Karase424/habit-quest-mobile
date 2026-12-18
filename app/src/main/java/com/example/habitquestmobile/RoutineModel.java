package com.example.habitquestmobile;

public class RoutineModel {
    private Long id;
    private String title;
    private String scheduleType;
    private int currentStreak;

    private boolean isCompleted = false;

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getScheduleType() { return scheduleType; }
    public int getCurrentStreak() { return currentStreak; }

    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
}

package com.example.viikko9;

import java.util.Calendar;

public class Note {
    public int Id;
    public String title;
    public String content;
    public String timeAndDate;
    public static int counter;

    public Note() {
        counter = 0;
    }

    public Note(String title, String content) {
        this.Id = counter++;
        this.title = title;
        this.content = content;
        this.timeAndDate = getTime();
    }

    private String getTime() {
        Calendar calendar = Calendar.getInstance();
        return String.format("%02d:%02d %02d.%02d.%04d",
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                calendar.get(Calendar.DAY_OF_MONTH),
                calendar.get(Calendar.MONTH) + 1,
                calendar.get(Calendar.YEAR));
    }

}


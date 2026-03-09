package com.epam.engx.cleancode.naming.task6;

public class Formatter {

    private static final String PLUS = "+";
    private static final String PIPE = "|";
    private static final String MINUS = "-";
    private static final String UNDERSCORE = " _ ";


    public String formatKeyValue(String key, String value) {
        String content = key + UNDERSCORE + value;
        String minuses = repeat(content.length());
        return PLUS +  minuses + PLUS + "\n"
                + PIPE + content + PIPE + "\n"
                + PLUS + minuses + PLUS + "\n";
    }

    private String repeat(int times) {
        return Formatter.MINUS.repeat(Math.max(0, times));
    }
}

package com.scheduler.dsa;

public class KMP {
    public static boolean search(String text, String pattern) {
        if (pattern == null || pattern.length() == 0) return true;
        if (text == null || text.length() == 0) return false;

        String t = text.toLowerCase();
        String p = pattern.toLowerCase();

        int[] lps = computeLPSArray(p);
        int i = 0; // index for text
        int j = 0; // index for pattern

        while (i < t.length()) {
            if (p.charAt(j) == t.charAt(i)) {
                j++;
                i++;
            }
            if (j == p.length()) {
                return true; // Match found
                // j = lps[j - 1]; // if we want multiple matches
            } else if (i < t.length() && p.charAt(j) != t.charAt(i)) {
                if (j != 0) {
                    j = lps[j - 1];
                } else {
                    i = i + 1;
                }
            }
        }
        return false;
    }

    private static int[] computeLPSArray(String pattern) {
        int[] lps = new int[pattern.length()];
        int len = 0;
        int i = 1;
        lps[0] = 0;

        while (i < pattern.length()) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = len;
                    i++;
                }
            }
        }
        return lps;
    }
}

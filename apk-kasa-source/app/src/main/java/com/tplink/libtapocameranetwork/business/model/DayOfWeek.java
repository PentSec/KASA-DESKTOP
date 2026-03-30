package com.tplink.libtapocameranetwork.business.model;

/* JADX INFO: loaded from: classes6.dex */
public enum DayOfWeek {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    private static final DayOfWeek[] ENUMS = values();

    public static DayOfWeek of(int i11) {
        if (i11 >= 1 && i11 <= 7) {
            return ENUMS[i11 - 1];
        }
        throw new IllegalArgumentException("Invalid value for DayOfWeek: " + i11);
    }
}

package com.tplinkra.common.date;

import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public enum DayOfWeek {
    SUNDAY(1, "Sunday"),
    MONDAY(2, "Monday"),
    TUESDAY(3, "Tuesday"),
    WEDNESDAY(4, "Wednesday"),
    THURSDAY(5, "Thursday"),
    FRIDAY(6, "Friday"),
    SATURDAY(7, "Saturday");

    public static final DayOfWeekComparator DOW_COMPARATOR = new Comparator<DayOfWeek>() { // from class: com.tplinkra.common.date.DayOfWeekComparator
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(DayOfWeek dayOfWeek, DayOfWeek dayOfWeek2) {
            return dayOfWeek.getId() - dayOfWeek2.getId();
        }
    };
    private String description;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private int f72322id;

    DayOfWeek(int i11, String str) {
        this.f72322id = i11;
        this.description = str;
    }

    public static DayOfWeek fromId(int i11) {
        for (DayOfWeek dayOfWeek : values()) {
            if (dayOfWeek.getId() == i11) {
                return dayOfWeek;
            }
        }
        throw new IllegalArgumentException("DayOfWeek not found for id: " + i11);
    }

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.f72322id;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setId(int i11) {
        this.f72322id = i11;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.description;
    }
}

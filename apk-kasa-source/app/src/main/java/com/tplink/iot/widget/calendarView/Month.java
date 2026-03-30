package com.tplink.iot.widget.calendarView;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
final class Month implements Serializable {
    private int count;
    private int diff;
    private int month;
    private int year;

    Month() {
    }

    int getCount() {
        return this.count;
    }

    int getDiff() {
        return this.diff;
    }

    int getMonth() {
        return this.month;
    }

    int getYear() {
        return this.year;
    }

    void setCount(int i11) {
        this.count = i11;
    }

    void setDiff(int i11) {
        this.diff = i11;
    }

    void setMonth(int i11) {
        this.month = i11;
    }

    void setYear(int i11) {
        this.year = i11;
    }
}

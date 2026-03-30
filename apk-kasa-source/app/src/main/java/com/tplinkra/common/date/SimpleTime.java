package com.tplinkra.common.date;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import z3.a;

/* JADX INFO: loaded from: classes7.dex */
public class SimpleTime {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final DateFormat f72325e = new SimpleDateFormat("HH:mm:ss");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @a(serialize = false)
    private Calendar f72326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f72327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f72328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f72329d;

    public static final class SimpleTimeBuilder {
        private SimpleTimeBuilder() {
        }
    }

    public Calendar getCalendar() {
        return this.f72326a;
    }

    public int getHour() {
        return this.f72327b;
    }

    public int getMinute() {
        return this.f72328c;
    }

    public int getSecond() {
        return this.f72329d;
    }

    public void setHour(int i11) {
        this.f72327b = i11;
    }

    public void setMinute(int i11) {
        this.f72328c = i11;
    }

    public void setSecond(int i11) {
        this.f72329d = i11;
    }

    public String toString() {
        return String.format("%02d:%02d:%02d", Integer.valueOf(this.f72327b), Integer.valueOf(this.f72328c), Integer.valueOf(this.f72329d));
    }
}

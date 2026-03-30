package org.quartz;

import java.text.ParseException;
import java.util.TimeZone;

/* JADX INFO: compiled from: CronScheduleBuilder.java */
/* JADX INFO: loaded from: classes8.dex */
public class b extends i<CronTrigger> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CronExpression f85844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f85845b = 0;

    protected b(CronExpression cronExpression) {
        if (cronExpression == null) {
            throw new NullPointerException("cronExpression cannot be null");
        }
        this.f85844a = cronExpression;
    }

    public static b a(String str) {
        try {
            return b(new CronExpression(str));
        } catch (ParseException e11) {
            throw new RuntimeException("CronExpression '" + str + "' is invalid.", e11);
        }
    }

    public static b b(CronExpression cronExpression) {
        return new b(cronExpression);
    }

    public b c(TimeZone timeZone) {
        this.f85844a.setTimeZone(timeZone);
        return this;
    }

    public b d() {
        this.f85845b = 2;
        return this;
    }

    public b e() {
        this.f85845b = 1;
        return this;
    }
}

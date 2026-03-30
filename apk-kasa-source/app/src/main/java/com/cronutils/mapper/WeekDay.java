package com.cronutils.mapper;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class WeekDay implements Serializable {
    private boolean firstDayZero;
    private int mondayDoWValue;

    class a implements d1.a<Integer, Integer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeekDay f3589a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ WeekDay f3590b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f3591c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f3592d;

        a(WeekDay weekDay, WeekDay weekDay2, int i11, int i12) {
            this.f3589a = weekDay;
            this.f3590b = weekDay2;
            this.f3591c = i11;
            this.f3592d = i12;
        }

        @Override // d1.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Integer apply(Integer num) {
            int i11;
            int mondayDoWValue = this.f3589a.getMondayDoWValue() - this.f3590b.getMondayDoWValue();
            int iIntValue = num.intValue();
            if (mondayDoWValue == 0) {
                return num;
            }
            if (mondayDoWValue < 0) {
                iIntValue = num.intValue() + mondayDoWValue;
                int i12 = this.f3591c;
                int i13 = i12 - iIntValue;
                if (iIntValue < i12) {
                    iIntValue = (this.f3592d + 1) - i13;
                }
            }
            if (mondayDoWValue > 0 && (iIntValue = num.intValue() + mondayDoWValue) > (i11 = this.f3592d)) {
                iIntValue -= i11;
            }
            return Integer.valueOf(iIntValue);
        }
    }

    public WeekDay(int i11, boolean z11) {
        k1.a.a(i11 >= 0, "Monday Day of Week value must be greater or equal to zero");
        this.mondayDoWValue = i11;
        this.firstDayZero = z11;
    }

    private d1.a<Integer, Integer> bothSameStartOfRange(int i11, int i12, WeekDay weekDay, WeekDay weekDay2) {
        return new a(weekDay2, weekDay, i11, i12);
    }

    public int getMondayDoWValue() {
        return this.mondayDoWValue;
    }

    public boolean isFirstDayZero() {
        return this.firstDayZero;
    }

    public int mapTo(int i11, WeekDay weekDay) {
        return (this.firstDayZero && weekDay.isFirstDayZero()) ? bothSameStartOfRange(0, 6, this, weekDay).apply(Integer.valueOf(i11)).intValue() : (this.firstDayZero || weekDay.isFirstDayZero()) ? weekDay.isFirstDayZero() ? mapTo(i11, new WeekDay(weekDay.getMondayDoWValue() + 1, false)) - 1 : mapTo(i11, new WeekDay(weekDay.getMondayDoWValue() - 1, true)) + 1 : bothSameStartOfRange(1, 7, this, weekDay).apply(Integer.valueOf(i11)).intValue();
    }
}

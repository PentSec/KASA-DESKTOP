package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker;

import androidx.annotation.Nullable;
import com.tplinkra.common.listing.DateFilter;
import com.tplinkra.common.utils.Utils;
import org.joda.time.DateTime;
import org.joda.time.Days;

/* JADX INFO: compiled from: TimeRangeFilterPickerViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class e implements com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TimeFilter f11748a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f11749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f11750c;

    /* JADX INFO: compiled from: TimeRangeFilterPickerViewModel.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11751a;

        static {
            int[] iArr = new int[TimeFilter.values().length];
            f11751a = iArr;
            try {
                iArr[TimeFilter.TODAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11751a[TimeFilter.PAST2DAYS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11751a[TimeFilter.PAST14DAYS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11751a[TimeFilter.PAST30DAYS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private TimeFilter e(long j11, long j12) {
        int days = Days.daysBetween(new DateTime(j11), new DateTime(j12)).getDays();
        return days == 0 ? TimeFilter.TODAY : days == 2 ? TimeFilter.PAST2DAYS : days == 14 ? TimeFilter.PAST14DAYS : days == 30 ? TimeFilter.PAST30DAYS : TimeFilter.CUSTOM;
    }

    @Override // com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.e
    public void a(z9.a aVar) {
        DateFilter dateFilter = (DateFilter) aVar.a().get(0);
        long jL = Utils.L(dateFilter.getGte(), 0L);
        long jL2 = Utils.L(dateFilter.getLte(), 0L);
        this.f11748a = e(jL, jL2);
        this.f11749b = jL;
        this.f11750c = jL2;
    }

    public long b() {
        return this.f11750c;
    }

    public long c() {
        return this.f11749b;
    }

    public TimeFilter d() {
        return this.f11748a;
    }

    public void f(long j11) {
        this.f11750c = j11;
    }

    public void g(long j11) {
        this.f11749b = j11;
    }

    public void h(TimeFilter timeFilter) {
        this.f11748a = timeFilter;
        i(timeFilter);
    }

    @Nullable
    public void i(TimeFilter timeFilter) {
        int i11 = a.f11751a[timeFilter.ordinal()];
        DateFilter dateFilterDateRange = i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? null : DateFilter.dateRange("DateFilter", 30) : DateFilter.dateRange("DateFilter", 14) : DateFilter.dateRange("DateFilter", 2) : DateFilter.dateRange("DateFilter", 0);
        if (dateFilterDateRange != null) {
            this.f11749b = dateFilterDateRange.getGte().longValue();
            this.f11750c = dateFilterDateRange.getLte().longValue();
        }
    }
}

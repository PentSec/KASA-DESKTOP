package com.tplink.hellotp.features.activitycenterold.list.filterpickernew.pickers.timerangepicker;

import kotlin.Metadata;
import u7.p;

/* JADX INFO: compiled from: TimeFilter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/activitycenterold/list/filterpickernew/pickers/timerangepicker/TimeFilter;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "TODAY", "PAST2DAYS", "PAST14DAYS", "PAST30DAYS", "CUSTOM", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum TimeFilter {
    TODAY(p.text_today),
    PAST2DAYS(p.activity_center_filter_time_past_2_days),
    PAST14DAYS(p.activity_center_filter_time_past_14_days),
    PAST30DAYS(p.activity_center_filter_time_past_30_days),
    CUSTOM(p.app_wide_notification_settings_custom_time);

    private final int value;

    TimeFilter(int i11) {
        this.value = i11;
    }

    public final int getValue() {
        return this.value;
    }
}

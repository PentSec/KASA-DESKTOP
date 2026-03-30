package com.tplink.iot.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tplink.iot.widget.calendarView.WeekBar;
import com.tplink.kasa_android.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: TPWeekBar.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/tplink/iot/widget/TPWeekBar;", "Lcom/tplink/iot/widget/calendarView/WeekBar;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class TPWeekBar extends WeekBar {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Map<Integer, View> f62788b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TPWeekBar(Context context) {
        super(context);
        kotlin.jvm.internal.j.h(context, "context");
        this.f62788b = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.layout_week_bar, (ViewGroup) this, true);
    }
}

package com.tplink.hellotp.features.devicesettings.smartdimmer.manaualcontrols.manualoffbuffer;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import com.tplink.libtpmediastatistics.SSLClient;
import u7.h;
import u7.i;
import u7.p;
import wd0.a;

/* JADX INFO: loaded from: classes3.dex */
public class TimeSecPickerView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduleWheelView f17387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScheduleWheelView f17388b;

    public TimeSecPickerView(Context context) {
        super(context);
    }

    private void b() {
        this.f17387a.setValueTextSize(20.0f);
        this.f17387a.setItemTextSize(20.0f);
        this.f17388b.setValueTextSize(20.0f);
        this.f17388b.setItemTextSize(20.0f);
        ScheduleWheelView scheduleWheelView = this.f17387a;
        Resources resources = getResources();
        int i11 = h.rule_wheel_time_picker_center;
        scheduleWheelView.setCenterDrawable(resources.getDrawable(i11));
        this.f17388b.setCenterDrawable(getResources().getDrawable(i11));
        this.f17387a.setAdapter(getSecArrayAdapter());
        this.f17388b.setAdapter(getSecTextAdapter());
        this.f17387a.setScrollingRestrictedByBounds(true);
    }

    private a<String> getSecArrayAdapter() {
        String[] strArr = new String[12];
        int i11 = 0;
        while (i11 < 12) {
            int i12 = i11 + 1;
            strArr[i11] = String.format("%01d", Integer.valueOf(i12 * 5)).replace("", SSLClient.WHITE_SPACE).trim();
            i11 = i12;
        }
        return new a<>(strArr);
    }

    private a<String> getSecTextAdapter() {
        return new a<>(new String[]{getResources().getString(p.text_sec)});
    }

    public void a(am.a aVar) {
        this.f17387a.o(aVar);
    }

    public int getSecs() {
        return (this.f17387a.getCurrentItem() + 1) * 5;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f17387a = (ScheduleWheelView) findViewById(i.sec_picker);
        this.f17388b = (ScheduleWheelView) findViewById(i.text_sec);
        b();
    }

    public void setSec(int i11) {
        if (i11 > 60) {
            this.f17387a.setCurrentItem(11);
            return;
        }
        int i12 = (i11 / 5) - 1;
        ScheduleWheelView scheduleWheelView = this.f17387a;
        if (i12 < 0) {
            i12 = 0;
        }
        scheduleWheelView.setCurrentItem(i12);
    }

    public TimeSecPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public TimeSecPickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}

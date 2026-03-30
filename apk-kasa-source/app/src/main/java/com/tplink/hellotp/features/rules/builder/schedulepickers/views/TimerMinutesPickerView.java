package com.tplink.hellotp.features.rules.builder.schedulepickers.views;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.tplink.libtpmediastatistics.SSLClient;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class TimerMinutesPickerView extends RelativeLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduleWheelView f20449a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ScheduleWheelView f20450b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f20451c;

    class a implements View.OnTouchListener {
        a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    }

    public TimerMinutesPickerView(Context context) {
        super(context);
        this.f20451c = 1;
    }

    private void a() {
        this.f20449a.setCurrentItem(this.f20451c - 1);
    }

    private void b() {
        this.f20449a.setValueTextSize(20.0f);
        this.f20449a.setItemTextSize(20.0f);
        this.f20450b.setValueTextSize(20.0f);
        this.f20450b.setItemTextSize(20.0f);
        this.f20449a.setCyclic(false);
        this.f20450b.setCyclic(false);
        this.f20450b.setOnTouchListener(new a());
        ScheduleWheelView scheduleWheelView = this.f20449a;
        Resources resources = getResources();
        int i11 = h.rule_wheel_time_picker_center;
        scheduleWheelView.setCenterDrawable(resources.getDrawable(i11));
        this.f20450b.setCenterDrawable(getResources().getDrawable(i11));
        this.f20449a.setAdapter(getMinsArrayAdapter());
        this.f20450b.setAdapter(getMinTextAdapter());
        this.f20449a.setScrollingRestrictedByBounds(true);
    }

    private wd0.a<String> getMinTextAdapter() {
        return new wd0.a<>(new String[]{getResources().getString(p.set_auto_off_min)});
    }

    private wd0.a<String> getMinsArrayAdapter() {
        String[] strArr = new String[180];
        for (int i11 = 1; i11 < 181; i11++) {
            strArr[i11 - 1] = String.format("%01d", Integer.valueOf(i11)).replace("", SSLClient.WHITE_SPACE).trim();
        }
        return new wd0.a<>(strArr);
    }

    public void c(int i11) {
        if (i11 < 1 || i11 > 180) {
            return;
        }
        this.f20451c = i11;
        a();
    }

    public int getMins() {
        int currentItem = this.f20449a.getCurrentItem() + 1;
        this.f20451c = currentItem;
        return currentItem;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f20449a = (ScheduleWheelView) findViewById(i.min_picker);
        this.f20450b = (ScheduleWheelView) findViewById(i.text_mins);
        b();
    }

    public TimerMinutesPickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f20451c = 1;
    }

    public TimerMinutesPickerView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f20451c = 1;
    }
}

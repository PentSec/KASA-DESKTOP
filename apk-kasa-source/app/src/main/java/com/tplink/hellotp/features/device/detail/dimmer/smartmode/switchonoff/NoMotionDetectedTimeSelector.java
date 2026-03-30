package com.tplink.hellotp.features.device.detail.dimmer.smartmode.switchonoff;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.rules.builder.schedulepickers.views.ScheduleWheelView;
import u7.h;
import u7.i;
import u7.p;
import wd0.a;

/* JADX INFO: loaded from: classes3.dex */
public class NoMotionDetectedTimeSelector extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ScheduleWheelView f13683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f13684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int[] f13685c;

    public NoMotionDetectedTimeSelector(Context context) {
        super(context);
        this.f13685c = new int[]{15, 30, 60, 120, 300, 600, 1200, 1800};
    }

    private void b() {
        this.f13684b = new String[this.f13685c.length];
        for (int i11 = 0; i11 < this.f13685c.length; i11++) {
            if (i11 <= 1) {
                this.f13684b[i11] = getContext().getString(p.dimmer_settings_sec, this.f13685c[i11] + "");
            } else {
                this.f13684b[i11] = getContext().getString(p.dimmer_settings_min, (this.f13685c[i11] / 60) + "");
            }
        }
    }

    private void c() {
        this.f13683a.setValueTextSize(20.0f);
        this.f13683a.setItemTextSize(20.0f);
        this.f13683a.setCyclic(false);
        this.f13683a.setCenterDrawable(getResources().getDrawable(h.rule_wheel_time_picker_center));
        this.f13683a.setAdapter(getTimeArrayAdapter());
        this.f13683a.setScrollingRestrictedByBounds(true);
    }

    private a<String> getTimeArrayAdapter() {
        return new a<>(this.f13684b);
    }

    public void a(am.a aVar) {
        this.f13683a.o(aVar);
    }

    public int getSec() {
        return this.f13685c[this.f13683a.getCurrentItem()];
    }

    public String getTimeText() {
        return this.f13684b[this.f13683a.getCurrentItem()];
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f13683a = (ScheduleWheelView) findViewById(i.time_picker);
        b();
        c();
    }

    public void setSec(int i11) {
        int i12 = 0;
        while (true) {
            if (i12 >= 8) {
                i12 = -1;
                break;
            } else if (i11 == this.f13685c[i12]) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 != -1) {
            this.f13683a.setCurrentItem(i12);
        } else {
            this.f13683a.setCurrentItem(2);
        }
    }

    public NoMotionDetectedTimeSelector(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f13685c = new int[]{15, 30, 60, 120, 300, 600, 1200, 1800};
    }

    public NoMotionDetectedTimeSelector(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f13685c = new int[]{15, 30, 60, 120, 300, 600, 1200, 1800};
    }
}

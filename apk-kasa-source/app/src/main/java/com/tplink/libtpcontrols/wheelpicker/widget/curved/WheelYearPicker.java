package com.tplink.libtpcontrols.wheelpicker.widget.curved;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.libtpcontrols.wheelpicker.view.WheelCurvedPicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WheelYearPicker extends WheelCurvedPicker {
    private static final List<String> B4 = new ArrayList();
    private int A4;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private List<String> f69517x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private int f69518y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private int f69519z4;

    static {
        for (int i11 = 1900; i11 <= 2100; i11++) {
            B4.add(String.valueOf(i11));
        }
    }

    public WheelYearPicker(Context context) {
        super(context);
        this.f69517x4 = B4;
        this.f69518y4 = 1900;
        this.f69519z4 = 2100;
        w();
    }

    private void w() {
        super.setData(this.f69517x4);
        setCurrentYear(Calendar.getInstance().get(1));
    }

    public void setCurrentYear(int i11) {
        int iMin = Math.min(Math.max(i11, this.f69518y4), this.f69519z4);
        this.A4 = iMin;
        setItemIndex(iMin - this.f69518y4);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker, com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setData(List<String> list) {
        throw new RuntimeException("Set data will not allow here!");
    }

    public void setYearRange(int i11, int i12) {
        this.f69518y4 = i11;
        this.f69519z4 = i12;
        this.f69517x4.clear();
        while (i11 <= i12) {
            this.f69517x4.add(String.valueOf(i11));
            i11++;
        }
        super.setData(this.f69517x4);
    }

    public WheelYearPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69517x4 = B4;
        this.f69518y4 = 1900;
        this.f69519z4 = 2100;
        w();
    }
}

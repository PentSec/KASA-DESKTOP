package com.tplink.libtpcontrols.wheelpicker.widget.curved;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.libtpcontrols.wheelpicker.view.WheelCurvedPicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WheelHourPicker extends WheelCurvedPicker {

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private List<String> f69496x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private int f69497y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private static final List<String> f69495z4 = new ArrayList();
    private static final List<String> A4 = new ArrayList();

    static {
        for (int i11 = 0; i11 < 24; i11++) {
            f69495z4.add(String.valueOf(i11));
        }
        for (int i12 = 0; i12 < 24; i12++) {
            String strValueOf = String.valueOf(i12);
            if (strValueOf.length() == 1) {
                strValueOf = "0" + strValueOf;
            }
            A4.add(strValueOf);
        }
    }

    public WheelHourPicker(Context context) {
        super(context);
        this.f69496x4 = f69495z4;
        w();
    }

    private void w() {
        super.setData(this.f69496x4);
        setCurrentHour(Calendar.getInstance().get(11));
    }

    public void setCurrentHour(int i11) {
        int iMin = Math.min(Math.max(i11, 0), 23);
        this.f69497y4 = iMin;
        setItemIndex(iMin);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker, com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setData(List<String> list) {
        throw new RuntimeException("Set data will not allow here!");
    }

    public void setDigitType(int i11) {
        if (i11 == 1) {
            this.f69496x4 = f69495z4;
        } else {
            this.f69496x4 = A4;
        }
        super.setData(this.f69496x4);
    }

    public WheelHourPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69496x4 = f69495z4;
        w();
    }
}

package com.tplink.libtpcontrols.wheelpicker.widget.curved;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.libtpcontrols.wheelpicker.view.WheelCurvedPicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WheelMonthPicker extends WheelCurvedPicker {

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private static final List<String> f69501z4 = new ArrayList();

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private List<String> f69502x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private int f69503y4;

    static {
        for (int i11 = 1; i11 <= 12; i11++) {
            f69501z4.add(String.valueOf(i11));
        }
    }

    public WheelMonthPicker(Context context) {
        super(context);
        this.f69502x4 = f69501z4;
        w();
    }

    private void w() {
        super.setData(this.f69502x4);
        setCurrentMonth(Calendar.getInstance().get(2) + 1);
    }

    public void setCurrentMonth(int i11) {
        int iMin = Math.min(Math.max(i11, 1), 12);
        this.f69503y4 = iMin;
        setItemIndex(iMin - 1);
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker, com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setData(List<String> list) {
        throw new RuntimeException("Set data will not allow here!");
    }

    public WheelMonthPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69502x4 = f69501z4;
        w();
    }
}

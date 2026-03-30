package com.tplink.libtpcontrols.wheelpicker.widget.curved;

import android.content.Context;
import android.util.AttributeSet;
import com.tplink.libtpcontrols.wheelpicker.view.WheelCurvedPicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WheelDayPicker extends WheelCurvedPicker {
    private static final HashMap<Integer, List<String>> C4 = new HashMap<>();
    private static final Calendar D4 = Calendar.getInstance();
    private int A4;
    private int B4;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private List<String> f69492x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private int f69493y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private int f69494z4;

    public WheelDayPicker(Context context) {
        super(context);
        this.f69492x4 = new ArrayList();
        Calendar calendar = D4;
        this.f69493y4 = calendar.get(5);
        this.f69494z4 = calendar.get(2) + 1;
        this.A4 = calendar.get(1);
        w();
    }

    private void setMonth(int i11) {
        int iMin = Math.min(Math.max(i11, 1), 12);
        this.f69494z4 = iMin;
        D4.set(2, iMin - 1);
    }

    private void setYear(int i11) {
        int iMin = Math.min(Math.max(i11, 1), 2147483646);
        this.A4 = iMin;
        D4.set(1, iMin);
    }

    private void w() {
        x();
        y();
    }

    private void x() {
        List<String> list;
        int actualMaximum = D4.getActualMaximum(5);
        if (actualMaximum == this.B4) {
            return;
        }
        this.B4 = actualMaximum;
        HashMap<Integer, List<String>> map = C4;
        if (map.containsKey(Integer.valueOf(actualMaximum))) {
            list = map.get(Integer.valueOf(actualMaximum));
        } else {
            ArrayList arrayList = new ArrayList();
            for (int i11 = 1; i11 <= actualMaximum; i11++) {
                arrayList.add(String.valueOf(i11));
            }
            C4.put(Integer.valueOf(actualMaximum), arrayList);
            list = arrayList;
        }
        this.f69492x4 = list;
        super.setData(list);
    }

    private void y() {
        setItemIndex(this.f69493y4 - 1);
    }

    public void setCurrentDay(int i11) {
        this.f69493y4 = Math.min(Math.max(i11, 1), this.B4);
        y();
    }

    public void setCurrentMonth(int i11) {
        setMonth(i11);
        x();
    }

    public void setCurrentYear(int i11) {
        setYear(i11);
        x();
    }

    public void setCurrentYearAndMonth(int i11, int i12) {
        setYear(i11);
        setMonth(i12);
        x();
        p();
    }

    @Override // com.tplink.libtpcontrols.wheelpicker.view.WheelCrossPicker, com.tplink.libtpcontrols.wheelpicker.core.AbstractWheelPicker
    public void setData(List<String> list) {
        throw new RuntimeException("Set data will not allow here!");
    }

    public WheelDayPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69492x4 = new ArrayList();
        Calendar calendar = D4;
        this.f69493y4 = calendar.get(5);
        this.f69494z4 = calendar.get(2) + 1;
        this.A4 = calendar.get(1);
        w();
    }
}

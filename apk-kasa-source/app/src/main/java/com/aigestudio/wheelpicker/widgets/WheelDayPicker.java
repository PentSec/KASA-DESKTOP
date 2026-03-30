package com.aigestudio.wheelpicker.widgets;

import android.content.Context;
import android.util.AttributeSet;
import com.aigestudio.wheelpicker.WheelPicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class WheelDayPicker extends WheelPicker {
    private static final Map<Integer, List<Integer>> B4 = new HashMap();
    private int A4;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private Calendar f2237x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private int f2238y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private int f2239z4;

    public WheelDayPicker(Context context) {
        this(context, null);
    }

    private void m() {
        this.f2237x4.set(1, this.f2238y4);
        this.f2237x4.set(2, this.f2239z4);
        int actualMaximum = this.f2237x4.getActualMaximum(5);
        List<Integer> arrayList = B4.get(Integer.valueOf(actualMaximum));
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            for (int i11 = 1; i11 <= actualMaximum; i11++) {
                arrayList.add(Integer.valueOf(i11));
            }
            B4.put(Integer.valueOf(actualMaximum), arrayList);
        }
        super.setData(arrayList);
    }

    private void n() {
        setSelectedItemPosition(this.A4 - 1);
    }

    public int getCurrentDay() {
        return Integer.valueOf(String.valueOf(getData().get(getCurrentItemPosition()))).intValue();
    }

    public int getMonth() {
        return this.f2239z4;
    }

    public int getSelectedDay() {
        return this.A4;
    }

    public int getYear() {
        return this.f2238y4;
    }

    @Override // com.aigestudio.wheelpicker.WheelPicker
    public void setData(List list) {
        throw new UnsupportedOperationException("You can not invoke setData in WheelDayPicker");
    }

    public void setMonth(int i11) {
        this.f2239z4 = i11 - 1;
        m();
    }

    public void setSelectedDay(int i11) {
        this.A4 = i11;
        n();
    }

    public void setYear(int i11) {
        this.f2238y4 = i11;
        m();
    }

    public void setYearAndMonth(int i11, int i12) {
        this.f2238y4 = i11;
        this.f2239z4 = i12 - 1;
        m();
    }

    public WheelDayPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Calendar calendar = Calendar.getInstance();
        this.f2237x4 = calendar;
        this.f2238y4 = calendar.get(1);
        this.f2239z4 = this.f2237x4.get(2);
        m();
        this.A4 = this.f2237x4.get(5);
        n();
    }
}

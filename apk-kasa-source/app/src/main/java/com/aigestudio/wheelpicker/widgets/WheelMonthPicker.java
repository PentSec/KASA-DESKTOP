package com.aigestudio.wheelpicker.widgets;

import android.content.Context;
import android.util.AttributeSet;
import com.aigestudio.wheelpicker.WheelPicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WheelMonthPicker extends WheelPicker {

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private int f2240x4;

    public WheelMonthPicker(Context context) {
        this(context, null);
    }

    private void m() {
        setSelectedItemPosition(this.f2240x4 - 1);
    }

    public int getCurrentMonth() {
        return Integer.valueOf(String.valueOf(getData().get(getCurrentItemPosition()))).intValue();
    }

    public int getSelectedMonth() {
        return this.f2240x4;
    }

    @Override // com.aigestudio.wheelpicker.WheelPicker
    public void setData(List list) {
        throw new UnsupportedOperationException("You can not invoke setData in WheelMonthPicker");
    }

    public void setSelectedMonth(int i11) {
        this.f2240x4 = i11;
        m();
    }

    public WheelMonthPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 1; i11 <= 12; i11++) {
            arrayList.add(Integer.valueOf(i11));
        }
        super.setData(arrayList);
        this.f2240x4 = Calendar.getInstance().get(2) + 1;
        m();
    }
}

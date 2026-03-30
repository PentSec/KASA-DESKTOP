package com.aigestudio.wheelpicker.widgets;

import android.content.Context;
import android.util.AttributeSet;
import com.aigestudio.wheelpicker.WheelPicker;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class WheelYearPicker extends WheelPicker {

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    private int f2241x4;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    private int f2242y4;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    private int f2243z4;

    public WheelYearPicker(Context context) {
        this(context, null);
    }

    private void m() {
        setSelectedItemPosition(this.f2243z4 - this.f2241x4);
    }

    private void n() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = this.f2241x4; i11 <= this.f2242y4; i11++) {
            arrayList.add(Integer.valueOf(i11));
        }
        super.setData(arrayList);
    }

    public int getCurrentYear() {
        return Integer.valueOf(String.valueOf(getData().get(getCurrentItemPosition()))).intValue();
    }

    public int getSelectedYear() {
        return this.f2243z4;
    }

    public int getYearEnd() {
        return this.f2242y4;
    }

    public int getYearStart() {
        return this.f2241x4;
    }

    @Override // com.aigestudio.wheelpicker.WheelPicker
    public void setData(List list) {
        throw new UnsupportedOperationException("You can not invoke setData in WheelYearPicker");
    }

    public void setSelectedYear(int i11) {
        this.f2243z4 = i11;
        m();
    }

    public void setYearEnd(int i11) {
        this.f2242y4 = i11;
        n();
    }

    public void setYearFrame(int i11, int i12) {
        this.f2241x4 = i11;
        this.f2242y4 = i12;
        this.f2243z4 = getCurrentYear();
        n();
        m();
    }

    public void setYearStart(int i11) {
        this.f2241x4 = i11;
        this.f2243z4 = getCurrentYear();
        n();
        m();
    }

    public WheelYearPicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2241x4 = 1000;
        this.f2242y4 = 3000;
        n();
        this.f2243z4 = Calendar.getInstance().get(1);
        m();
    }
}

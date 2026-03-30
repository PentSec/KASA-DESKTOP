package com.aigestudio.wheelpicker.widgets;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aigestudio.wheelpicker.WheelPicker;
import d.c;
import d.d;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class WheelDatePicker extends LinearLayout implements WheelPicker.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final SimpleDateFormat f2227o = new SimpleDateFormat("yyyy-M-d", Locale.getDefault());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WheelYearPicker f2228a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WheelMonthPicker f2229b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WheelDayPicker f2230c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f2231d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f2232e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f2233f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f2234g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f2235i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f2236k;

    public interface a {
    }

    public WheelDatePicker(Context context) {
        this(context, null);
    }

    private void b() {
        String strValueOf = String.valueOf(this.f2228a.getData().get(r0.size() - 1));
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < strValueOf.length(); i11++) {
            sb2.append("0");
        }
        this.f2228a.setMaximumWidthText(sb2.toString());
    }

    @Override // com.aigestudio.wheelpicker.WheelPicker.a
    public void a(WheelPicker wheelPicker, Object obj, int i11) {
        if (wheelPicker.getId() == c.wheel_date_picker_year) {
            int iIntValue = ((Integer) obj).intValue();
            this.f2234g = iIntValue;
            this.f2230c.setYear(iIntValue);
        } else if (wheelPicker.getId() == c.wheel_date_picker_month) {
            int iIntValue2 = ((Integer) obj).intValue();
            this.f2235i = iIntValue2;
            this.f2230c.setMonth(iIntValue2);
        }
        this.f2236k = this.f2230c.getCurrentDay();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f2234g);
        sb2.append("-");
        sb2.append(this.f2235i);
        sb2.append("-");
        sb2.append(this.f2236k);
    }

    public Date getCurrentDate() {
        try {
            return f2227o.parse(this.f2234g + "-" + this.f2235i + "-" + this.f2236k);
        } catch (ParseException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public int getCurrentDay() {
        return this.f2230c.getCurrentDay();
    }

    @Deprecated
    public int getCurrentItemPosition() {
        throw new UnsupportedOperationException("You can not get position of current item fromWheelDatePicker");
    }

    public int getCurrentMonth() {
        return this.f2229b.getCurrentMonth();
    }

    public int getCurrentYear() {
        return this.f2228a.getCurrentYear();
    }

    public int getCurtainColor() {
        if (this.f2228a.getCurtainColor() == this.f2229b.getCurtainColor() && this.f2229b.getCurtainColor() == this.f2230c.getCurtainColor()) {
            return this.f2228a.getCurtainColor();
        }
        throw new RuntimeException("Can not get curtain color correctly from WheelDatePicker!");
    }

    @Deprecated
    public List getData() {
        throw new UnsupportedOperationException("You can not get data source from WheelDatePicker");
    }

    public int getIndicatorColor() {
        if (this.f2228a.getCurtainColor() == this.f2229b.getCurtainColor() && this.f2229b.getCurtainColor() == this.f2230c.getCurtainColor()) {
            return this.f2228a.getCurtainColor();
        }
        throw new RuntimeException("Can not get indicator color correctly from WheelDatePicker!");
    }

    public int getIndicatorSize() {
        if (this.f2228a.getIndicatorSize() == this.f2229b.getIndicatorSize() && this.f2229b.getIndicatorSize() == this.f2230c.getIndicatorSize()) {
            return this.f2228a.getIndicatorSize();
        }
        throw new RuntimeException("Can not get indicator size correctly from WheelDatePicker!");
    }

    @Deprecated
    public int getItemAlign() {
        throw new UnsupportedOperationException("You can not get item align from WheelDatePicker");
    }

    public int getItemAlignDay() {
        return this.f2230c.getItemAlign();
    }

    public int getItemAlignMonth() {
        return this.f2229b.getItemAlign();
    }

    public int getItemAlignYear() {
        return this.f2228a.getItemAlign();
    }

    public int getItemSpace() {
        if (this.f2228a.getItemSpace() == this.f2229b.getItemSpace() && this.f2229b.getItemSpace() == this.f2230c.getItemSpace()) {
            return this.f2228a.getItemSpace();
        }
        throw new RuntimeException("Can not get item space correctly from WheelDatePicker!");
    }

    public int getItemTextColor() {
        if (this.f2228a.getItemTextColor() == this.f2229b.getItemTextColor() && this.f2229b.getItemTextColor() == this.f2230c.getItemTextColor()) {
            return this.f2228a.getItemTextColor();
        }
        throw new RuntimeException("Can not get color of item text correctly fromWheelDatePicker!");
    }

    public int getItemTextSize() {
        if (this.f2228a.getItemTextSize() == this.f2229b.getItemTextSize() && this.f2229b.getItemTextSize() == this.f2230c.getItemTextSize()) {
            return this.f2228a.getItemTextSize();
        }
        throw new RuntimeException("Can not get size of item text correctly fromWheelDatePicker!");
    }

    @Deprecated
    public String getMaximumWidthText() {
        throw new UnsupportedOperationException("You can not get maximum width text fromWheelDatePicker");
    }

    @Deprecated
    public int getMaximumWidthTextPosition() {
        throw new UnsupportedOperationException("You can not get maximum width text positionfrom WheelDatePicker");
    }

    public int getMonth() {
        return getSelectedMonth();
    }

    public int getSelectedDay() {
        return this.f2230c.getSelectedDay();
    }

    @Deprecated
    public int getSelectedItemPosition() {
        throw new UnsupportedOperationException("You can not get position of selected item fromWheelDatePicker");
    }

    public int getSelectedItemTextColor() {
        if (this.f2228a.getSelectedItemTextColor() == this.f2229b.getSelectedItemTextColor() && this.f2229b.getSelectedItemTextColor() == this.f2230c.getSelectedItemTextColor()) {
            return this.f2228a.getSelectedItemTextColor();
        }
        throw new RuntimeException("Can not get color of selected item text correctly fromWheelDatePicker!");
    }

    public int getSelectedMonth() {
        return this.f2229b.getSelectedMonth();
    }

    public int getSelectedYear() {
        return this.f2228a.getSelectedYear();
    }

    public TextView getTextViewDay() {
        return this.f2233f;
    }

    public TextView getTextViewMonth() {
        return this.f2232e;
    }

    public TextView getTextViewYear() {
        return this.f2231d;
    }

    public Typeface getTypeface() {
        if (this.f2228a.getTypeface().equals(this.f2229b.getTypeface()) && this.f2229b.getTypeface().equals(this.f2230c.getTypeface())) {
            return this.f2228a.getTypeface();
        }
        throw new RuntimeException("Can not get typeface correctly from WheelDatePicker!");
    }

    public int getVisibleItemCount() {
        if (this.f2228a.getVisibleItemCount() == this.f2229b.getVisibleItemCount() && this.f2229b.getVisibleItemCount() == this.f2230c.getVisibleItemCount()) {
            return this.f2228a.getVisibleItemCount();
        }
        throw new ArithmeticException("Can not get visible item count correctly fromWheelDatePicker!");
    }

    public WheelDayPicker getWheelDayPicker() {
        return this.f2230c;
    }

    public WheelMonthPicker getWheelMonthPicker() {
        return this.f2229b;
    }

    public WheelYearPicker getWheelYearPicker() {
        return this.f2228a;
    }

    public int getYear() {
        return getSelectedYear();
    }

    public int getYearEnd() {
        return this.f2228a.getYearEnd();
    }

    public int getYearStart() {
        return this.f2228a.getYearStart();
    }

    public void setAtmospheric(boolean z11) {
        this.f2228a.setAtmospheric(z11);
        this.f2229b.setAtmospheric(z11);
        this.f2230c.setAtmospheric(z11);
    }

    public void setCurtain(boolean z11) {
        this.f2228a.setCurtain(z11);
        this.f2229b.setCurtain(z11);
        this.f2230c.setCurtain(z11);
    }

    public void setCurtainColor(int i11) {
        this.f2228a.setCurtainColor(i11);
        this.f2229b.setCurtainColor(i11);
        this.f2230c.setCurtainColor(i11);
    }

    public void setCurved(boolean z11) {
        this.f2228a.setCurved(z11);
        this.f2229b.setCurved(z11);
        this.f2230c.setCurved(z11);
    }

    public void setCyclic(boolean z11) {
        this.f2228a.setCyclic(z11);
        this.f2229b.setCyclic(z11);
        this.f2230c.setCyclic(z11);
    }

    @Deprecated
    public void setData(List list) {
        throw new UnsupportedOperationException("You don't need to set data source forWheelDatePicker");
    }

    public void setDebug(boolean z11) {
        this.f2228a.setDebug(z11);
        this.f2229b.setDebug(z11);
        this.f2230c.setDebug(z11);
    }

    public void setIndicator(boolean z11) {
        this.f2228a.setIndicator(z11);
        this.f2229b.setIndicator(z11);
        this.f2230c.setIndicator(z11);
    }

    public void setIndicatorColor(int i11) {
        this.f2228a.setIndicatorColor(i11);
        this.f2229b.setIndicatorColor(i11);
        this.f2230c.setIndicatorColor(i11);
    }

    public void setIndicatorSize(int i11) {
        this.f2228a.setIndicatorSize(i11);
        this.f2229b.setIndicatorSize(i11);
        this.f2230c.setIndicatorSize(i11);
    }

    @Deprecated
    public void setItemAlign(int i11) {
        throw new UnsupportedOperationException("You don't need to set item align forWheelDatePicker");
    }

    public void setItemAlignDay(int i11) {
        this.f2230c.setItemAlign(i11);
    }

    public void setItemAlignMonth(int i11) {
        this.f2229b.setItemAlign(i11);
    }

    public void setItemAlignYear(int i11) {
        this.f2228a.setItemAlign(i11);
    }

    public void setItemSpace(int i11) {
        this.f2228a.setItemSpace(i11);
        this.f2229b.setItemSpace(i11);
        this.f2230c.setItemSpace(i11);
    }

    public void setItemTextColor(int i11) {
        this.f2228a.setItemTextColor(i11);
        this.f2229b.setItemTextColor(i11);
        this.f2230c.setItemTextColor(i11);
    }

    public void setItemTextSize(int i11) {
        this.f2228a.setItemTextSize(i11);
        this.f2229b.setItemTextSize(i11);
        this.f2230c.setItemTextSize(i11);
    }

    @Deprecated
    public void setMaximumWidthText(String str) {
        throw new UnsupportedOperationException("You don't need to set maximum width text forWheelDatePicker");
    }

    @Deprecated
    public void setMaximumWidthTextPosition(int i11) {
        throw new UnsupportedOperationException("You don't need to set maximum width textposition for WheelDatePicker");
    }

    public void setMonth(int i11) {
        this.f2235i = i11;
        this.f2229b.setSelectedMonth(i11);
        this.f2230c.setMonth(i11);
    }

    @Deprecated
    public void setOnItemSelectedListener(WheelPicker.a aVar) {
        throw new UnsupportedOperationException("You can not set OnItemSelectedListener forWheelDatePicker");
    }

    @Deprecated
    public void setOnWheelChangeListener(WheelPicker.b bVar) {
        throw new UnsupportedOperationException("WheelDatePicker unsupport setOnWheelChangeListener");
    }

    @Deprecated
    public void setSameWidth(boolean z11) {
        throw new UnsupportedOperationException("You don't need to set same width forWheelDatePicker");
    }

    public void setSelectedDay(int i11) {
        this.f2236k = i11;
        this.f2230c.setSelectedDay(i11);
    }

    @Deprecated
    public void setSelectedItemPosition(int i11) {
        throw new UnsupportedOperationException("You can not set position of selected item forWheelDatePicker");
    }

    public void setSelectedItemTextColor(int i11) {
        this.f2228a.setSelectedItemTextColor(i11);
        this.f2229b.setSelectedItemTextColor(i11);
        this.f2230c.setSelectedItemTextColor(i11);
    }

    public void setSelectedMonth(int i11) {
        this.f2235i = i11;
        this.f2229b.setSelectedMonth(i11);
        this.f2230c.setMonth(i11);
    }

    public void setSelectedYear(int i11) {
        this.f2234g = i11;
        this.f2228a.setSelectedYear(i11);
        this.f2230c.setYear(i11);
    }

    public void setTypeface(Typeface typeface) {
        this.f2228a.setTypeface(typeface);
        this.f2229b.setTypeface(typeface);
        this.f2230c.setTypeface(typeface);
    }

    public void setVisibleItemCount(int i11) {
        this.f2228a.setVisibleItemCount(i11);
        this.f2229b.setVisibleItemCount(i11);
        this.f2230c.setVisibleItemCount(i11);
    }

    public void setYear(int i11) {
        this.f2234g = i11;
        this.f2228a.setSelectedYear(i11);
        this.f2230c.setYear(i11);
    }

    public void setYearAndMonth(int i11, int i12) {
        this.f2234g = i11;
        this.f2235i = i12;
        this.f2228a.setSelectedYear(i11);
        this.f2229b.setSelectedMonth(i12);
        this.f2230c.setYearAndMonth(i11, i12);
    }

    public void setYearEnd(int i11) {
        this.f2228a.setYearEnd(i11);
    }

    public void setYearFrame(int i11, int i12) {
        this.f2228a.setYearFrame(i11, i12);
    }

    public void setYearStart(int i11) {
        this.f2228a.setYearStart(i11);
    }

    public WheelDatePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(d.view_wheel_date_picker, this);
        this.f2228a = (WheelYearPicker) findViewById(c.wheel_date_picker_year);
        this.f2229b = (WheelMonthPicker) findViewById(c.wheel_date_picker_month);
        this.f2230c = (WheelDayPicker) findViewById(c.wheel_date_picker_day);
        this.f2228a.setOnItemSelectedListener(this);
        this.f2229b.setOnItemSelectedListener(this);
        this.f2230c.setOnItemSelectedListener(this);
        b();
        this.f2229b.setMaximumWidthText("00");
        this.f2230c.setMaximumWidthText("00");
        this.f2231d = (TextView) findViewById(c.wheel_date_picker_year_tv);
        this.f2232e = (TextView) findViewById(c.wheel_date_picker_month_tv);
        this.f2233f = (TextView) findViewById(c.wheel_date_picker_day_tv);
        this.f2234g = this.f2228a.getCurrentYear();
        this.f2235i = this.f2229b.getCurrentMonth();
        this.f2236k = this.f2230c.getCurrentDay();
    }

    public void setOnDateSelectedListener(a aVar) {
    }
}

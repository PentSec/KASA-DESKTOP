package com.tplink.iot.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.NumberPicker;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes6.dex */
public class CustomTimePicker extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    NumberPicker f62481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    NumberPicker f62482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    NumberPicker f62483c;

    class a implements NumberPicker.Formatter {
        a() {
        }

        @Override // android.widget.NumberPicker.Formatter
        public String format(int i11) {
            if (i11 >= 10) {
                return String.valueOf(i11);
            }
            return "0" + i11;
        }
    }

    class b implements NumberPicker.Formatter {
        b() {
        }

        @Override // android.widget.NumberPicker.Formatter
        public String format(int i11) {
            if (i11 >= 10) {
                return String.valueOf(i11);
            }
            return "0" + i11;
        }
    }

    public CustomTimePicker(Context context) {
        super(context);
        a(context);
    }

    private void a(Context context) {
        View viewInflate = View.inflate(context, R.layout.widget_time_picker, this);
        this.f62481a = (NumberPicker) viewInflate.findViewById(R.id.time_picker_hour);
        this.f62482b = (NumberPicker) viewInflate.findViewById(R.id.time_picker_minute);
        this.f62483c = (NumberPicker) viewInflate.findViewById(R.id.am_pm);
        this.f62481a.setMinValue(0);
        this.f62481a.setMaxValue(23);
        this.f62481a.setFormatter(new a());
        this.f62481a.setDescendantFocusability(393216);
        this.f62482b.setMaxValue(59);
        this.f62482b.setMinValue(0);
        this.f62482b.setFormatter(new b());
        this.f62482b.setDescendantFocusability(393216);
    }

    public int getCurrentHour() {
        return this.f62481a.getValue();
    }

    public int getCurrentMinute() {
        return this.f62482b.getValue();
    }

    public void setCurrentHour(int i11) {
        this.f62481a.setValue(i11);
    }

    public void setCurrentMinute(int i11) {
        this.f62482b.setValue(i11);
    }

    public CustomTimePicker(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    public CustomTimePicker(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a(context);
    }
}

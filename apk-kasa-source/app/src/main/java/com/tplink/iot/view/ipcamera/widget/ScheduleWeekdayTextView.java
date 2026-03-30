package com.tplink.iot.view.ipcamera.widget;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.BindingAdapter;
import com.tplink.iot.Utils.u0;

/* JADX INFO: loaded from: classes5.dex */
public class ScheduleWeekdayTextView extends AppCompatTextView {
    public ScheduleWeekdayTextView(Context context) {
        super(context);
    }

    @BindingAdapter({"android:days"})
    public static void setText(ScheduleWeekdayTextView scheduleWeekdayTextView, int i11) {
        scheduleWeekdayTextView.setDays(i11);
    }

    public void setDays(int i11) {
        setText(u0.b(getContext(), i11, true));
        if (i11 == 0) {
            setTextColor(-13568);
        } else {
            setTextColor(-13421773);
        }
    }

    public ScheduleWeekdayTextView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScheduleWeekdayTextView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}

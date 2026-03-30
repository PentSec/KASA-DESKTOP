package com.tplink.iot.view.ipcamera.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.databinding.BindingAdapter;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class WeekdaySelectedView extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f54942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView[] f54943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f54944c;

    public WeekdaySelectedView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f54943b = new TextView[7];
        this.f54942a = context;
        a();
    }

    private void a() {
        View.inflate(this.f54942a, R.layout.layout_weekday_selected_view, this);
        this.f54943b[1] = (TextView) findViewById(R.id.monday);
        this.f54943b[2] = (TextView) findViewById(R.id.tuesday);
        this.f54943b[3] = (TextView) findViewById(R.id.wednesday);
        this.f54943b[4] = (TextView) findViewById(R.id.thursday);
        this.f54943b[5] = (TextView) findViewById(R.id.friday);
        this.f54943b[6] = (TextView) findViewById(R.id.saturday);
        this.f54943b[0] = (TextView) findViewById(R.id.sunday);
        this.f54944c = (TextView) findViewById(R.id.everyday);
    }

    private void setEverydaySelected(boolean z11) {
        TextView[] textViewArr = this.f54943b;
        int length = textViewArr.length;
        int i11 = 0;
        while (true) {
            int i12 = 8;
            if (i11 >= length) {
                break;
            }
            TextView textView = textViewArr[i11];
            if (!z11) {
                i12 = 0;
            }
            textView.setVisibility(i12);
            i11++;
        }
        this.f54944c.setVisibility(z11 ? 0 : 8);
    }

    @BindingAdapter({"android:days"})
    public static void setText(WeekdaySelectedView weekdaySelectedView, boolean[] zArr) {
        weekdaySelectedView.setDays(zArr);
    }

    public void setDays(boolean[] zArr) {
        if (zArr == null || zArr.length != 7) {
            return;
        }
        boolean z11 = true;
        for (int i11 = 0; i11 < zArr.length; i11++) {
            this.f54943b[i11].setTextColor(zArr[i11] ? -13421773 : 1295990591);
            if (!zArr[i11]) {
                z11 = false;
            }
        }
        setEverydaySelected(z11);
    }
}

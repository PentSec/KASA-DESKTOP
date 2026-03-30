package com.tplink.iot.view.ipcamera.setting;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.kasa_android.R;

/* JADX INFO: loaded from: classes5.dex */
public class ScheduleWeekView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextView[] f53667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int[] f53668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f53669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean[] f53670d;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            ScheduleWeekView.this.f53670d[iIntValue] = !ScheduleWeekView.this.f53670d[iIntValue];
            if (ScheduleWeekView.this.f53670d[iIntValue]) {
                ScheduleWeekView scheduleWeekView = ScheduleWeekView.this;
                scheduleWeekView.f53667a[iIntValue].setBackground(scheduleWeekView.getResources().getDrawable(2131232459));
                ScheduleWeekView scheduleWeekView2 = ScheduleWeekView.this;
                scheduleWeekView2.f53667a[iIntValue].setTextColor(scheduleWeekView2.getResources().getColor(R.color.pure_white));
            } else {
                ScheduleWeekView scheduleWeekView3 = ScheduleWeekView.this;
                scheduleWeekView3.f53667a[iIntValue].setBackground(scheduleWeekView3.getResources().getDrawable(R.drawable.circle_white_bg));
                ScheduleWeekView scheduleWeekView4 = ScheduleWeekView.this;
                scheduleWeekView4.f53667a[iIntValue].setTextColor(scheduleWeekView4.getResources().getColor(R.color.common_iot_main_blue));
            }
            ScheduleWeekView.b(ScheduleWeekView.this);
        }
    }

    public interface b {
    }

    public ScheduleWeekView(Context context) {
        super(context);
        this.f53668b = new int[]{R.string.week_abbreviation_sunday, R.string.week_abbreviation_monday, R.string.week_abbreviation_tuesday, R.string.week_abbreviation_wednesday, R.string.week_abbreviation_thursday, R.string.week_abbreviation_friday, R.string.week_abbreviation_saturday};
        this.f53669c = 0;
        c(context);
    }

    static /* synthetic */ b b(ScheduleWeekView scheduleWeekView) {
        scheduleWeekView.getClass();
        return null;
    }

    private void c(Context context) {
        this.f53669c = z70.t.d(context) / 8;
        setOrientation(0);
        this.f53667a = new TextView[7];
        this.f53670d = new boolean[7];
        int i11 = 0;
        while (true) {
            TextView[] textViewArr = this.f53667a;
            if (i11 >= textViewArr.length) {
                return;
            }
            textViewArr[i11] = new TextView(context);
            addView(this.f53667a[i11]);
            this.f53670d[i11] = true;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f53667a[i11].getLayoutParams();
            int i12 = this.f53669c;
            layoutParams.width = (i12 / 8) * 7;
            layoutParams.height = (i12 / 8) * 7;
            if (i11 != 0) {
                layoutParams.setMargins(i12 / 4, 0, 0, 0);
            }
            this.f53667a[i11].setGravity(17);
            this.f53667a[i11].setText(this.f53668b[i11]);
            this.f53667a[i11].setBackground(getResources().getDrawable(2131232459));
            this.f53667a[i11].setTextColor(getResources().getColor(R.color.pure_white));
            this.f53667a[i11].setTag(Integer.valueOf(i11));
            this.f53667a[i11].setTextSize(2, 18.0f);
            this.f53667a[i11].setOnClickListener(new a());
            i11++;
        }
    }

    public boolean[] getChosenArray() {
        return this.f53670d;
    }

    public void setInitial(boolean[] zArr) {
        if (zArr == null || zArr.length != 7) {
            return;
        }
        this.f53670d = zArr;
        for (int i11 = 0; i11 < 7; i11++) {
            if (zArr[i11]) {
                this.f53667a[i11].setBackground(getResources().getDrawable(2131232459));
                this.f53667a[i11].setTextColor(getResources().getColor(R.color.pure_white));
            } else {
                this.f53667a[i11].setBackground(getResources().getDrawable(R.drawable.circle_white_bg));
                this.f53667a[i11].setTextColor(getResources().getColor(R.color.common_iot_main_blue));
            }
        }
    }

    public ScheduleWeekView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f53668b = new int[]{R.string.week_abbreviation_sunday, R.string.week_abbreviation_monday, R.string.week_abbreviation_tuesday, R.string.week_abbreviation_wednesday, R.string.week_abbreviation_thursday, R.string.week_abbreviation_friday, R.string.week_abbreviation_saturday};
        this.f53669c = 0;
        c(context);
    }

    public ScheduleWeekView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f53668b = new int[]{R.string.week_abbreviation_sunday, R.string.week_abbreviation_monday, R.string.week_abbreviation_tuesday, R.string.week_abbreviation_wednesday, R.string.week_abbreviation_thursday, R.string.week_abbreviation_friday, R.string.week_abbreviation_saturday};
        this.f53669c = 0;
        c(context);
    }

    public void setListener(b bVar) {
    }
}

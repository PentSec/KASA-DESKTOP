package com.tplink.hellotp.features.activitycenterold.list.index;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import java.util.Calendar;
import java.util.Date;
import u7.f;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DateIndexItemView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    TextView f11805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    TextView f11806b;

    public DateIndexItemView(Context context) {
        super(context);
    }

    private int b(int i11) {
        switch (i11) {
            case 1:
                return p.weekdays_sun;
            case 2:
                return p.weekdays_mon;
            case 3:
                return p.weekdays_tue;
            case 4:
                return p.weekdays_wed;
            case 5:
                return p.weekdays_thur;
            case 6:
                return p.weekdays_fri;
            case 7:
                return p.weekdays_sat;
            default:
                return -1;
        }
    }

    public void a(a aVar) {
        Resources resources = getResources();
        this.f11805a.setTextColor(resources.getColor(aVar.g() ? f.blue_robins_egg : f.warm_grey));
        this.f11806b.setTextColor(resources.getColor(aVar.g() ? f.blue_robins_egg : f.warm_grey));
        Date dateC = aVar.c();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(dateC.getTime());
        if (b(calendar.get(7)) != -1) {
            this.f11805a.setText(b(calendar.get(7)));
        }
        this.f11806b.setText(String.valueOf(calendar.get(5)));
        if (aVar.e()) {
            this.f11805a.setAlpha(1.0f);
            this.f11806b.setAlpha(1.0f);
        } else {
            this.f11805a.setAlpha(0.4f);
            this.f11806b.setAlpha(0.4f);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f11805a = (TextView) findViewById(i.week_days_view);
        this.f11806b = (TextView) findViewById(i.date_view);
    }

    public DateIndexItemView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DateIndexItemView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}

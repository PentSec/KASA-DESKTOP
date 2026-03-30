package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class WeekdayView extends LinearLayout {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f64792e = Color.parseColor("#252525");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f64793f = Color.parseColor("#6D6D6D");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Typeface f64794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Typeface f64795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f64796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private List<TextView> f64797d;

    public WeekdayView(Context context) {
        super(context);
        this.f64794a = Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Bold.ttf");
        this.f64795b = Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Light.ttf");
        this.f64797d = new ArrayList();
        a(context);
    }

    private void a(Context context) {
        setOrientation(0);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = 16;
        List listAsList = Arrays.asList(Integer.valueOf(rz.i.week_abbreviation_sunday), Integer.valueOf(rz.i.week_abbreviation_monday), Integer.valueOf(rz.i.week_abbreviation_tuesday), Integer.valueOf(rz.i.week_abbreviation_wednesday), Integer.valueOf(rz.i.week_abbreviation_thursday), Integer.valueOf(rz.i.week_abbreviation_friday), Integer.valueOf(rz.i.week_abbreviation_saturday));
        for (int i11 = 0; i11 < listAsList.size(); i11++) {
            TextView textView = new TextView(context);
            textView.setTextSize(2, 11.0f);
            textView.setText(((Integer) listAsList.get(i11)).intValue());
            textView.setTextColor(f64793f);
            textView.setTypeface(this.f64795b);
            if (i11 == 0) {
                addView(textView);
            } else {
                addView(textView, layoutParams);
            }
            this.f64797d.add(textView);
        }
    }

    private void b(int i11, boolean z11) {
        this.f64797d.get(i11).setTextColor(z11 ? f64792e : f64793f);
        this.f64797d.get(i11).setTypeface(z11 ? this.f64794a : this.f64795b);
    }

    public int getWeekdayTime() {
        return this.f64796c;
    }

    public void setWeekdayTime(int i11) {
        this.f64796c = i11;
        for (int i12 = 0; i12 < 7; i12++) {
            boolean z11 = true;
            if (((1 << i12) & i11) <= 0) {
                z11 = false;
            }
            b(i12, z11);
        }
    }

    public WeekdayView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f64794a = Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Bold.ttf");
        this.f64795b = Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Light.ttf");
        this.f64797d = new ArrayList();
        a(context);
    }

    public WeekdayView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64794a = Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Bold.ttf");
        this.f64795b = Typeface.createFromAsset(getContext().getAssets(), "Roboto/Roboto-Light.ttf");
        this.f64797d = new ArrayList();
        a(context);
    }
}

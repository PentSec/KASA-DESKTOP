package com.tplink.libbaseui.base.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class TextMarkLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String[] f64753a;

    public TextMarkLayout(Context context) {
        this(context, null);
    }

    private void a(Context context) {
        for (int i11 = 0; i11 < this.f64753a.length; i11++) {
            View viewInflate = LayoutInflater.from(context).inflate(rz.g.view_color_temperature_mark_text, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(rz.f.tv_mark)).setText(this.f64753a[i11]);
            addView(viewInflate, new LinearLayout.LayoutParams(-2, -2));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int i15 = 0;
        while (i15 < childCount) {
            View childAt = getChildAt(i15);
            int iA = i15 == 0 ? og0.b.a(getContext(), 12.0d) : og0.b.a(getContext(), 60.0d) * (i15 + 1);
            childAt.layout(paddingLeft, iA, measuredWidth, childAt.getMeasuredHeight() + iA);
            i15++;
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        setMeasuredDimension(i11, View.resolveSize(getPaddingTop() + getPaddingBottom() + og0.b.a(getContext(), 240.0d) + (getChildCount() > 0 ? getChildAt(0).getMeasuredHeight() : 0), i12));
    }

    public TextMarkLayout(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public TextMarkLayout(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64753a = new String[]{getContext().getString(rz.i.speaker_recommend_hint), getContext().getString(rz.i.color_temperature_white), getContext().getString(rz.i.color_temperature_daylight)};
        setOrientation(1);
        a(context);
    }
}

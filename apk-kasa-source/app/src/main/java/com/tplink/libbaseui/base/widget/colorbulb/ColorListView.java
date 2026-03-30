package com.tplink.libbaseui.base.widget.colorbulb;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import og0.b;
import rz.d;

/* JADX INFO: loaded from: classes6.dex */
public class ColorListView extends LinearLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<Integer> f64929a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<ColorPointView> f64930b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f64931c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private LinearLayout.LayoutParams f64932d;

    public interface a {
        void a(int i11, int i12);
    }

    public ColorListView(Context context) {
        this(context, null);
    }

    private void a() {
        this.f64930b = new ArrayList();
        this.f64929a = new ArrayList();
        this.f64932d = new LinearLayout.LayoutParams(-2, -2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view instanceof ColorPointView) {
            int iIntValue = ((Integer) view.getTag()).intValue();
            if (iIntValue < 0 || iIntValue >= this.f64930b.size() || this.f64931c == null || iIntValue >= this.f64929a.size()) {
                return;
            }
            this.f64931c.a(iIntValue, this.f64929a.get(iIntValue).intValue());
        }
    }

    public void setColorPresets(List<Integer> list) {
        removeAllViews();
        this.f64929a.clear();
        this.f64930b.clear();
        if (list == null || list.isEmpty()) {
            return;
        }
        this.f64929a.addAll(list);
        int i11 = 0;
        while (i11 < list.size()) {
            ColorPointView colorPointView = new ColorPointView(getContext(), b.a(getContext(), 48.0d), getResources().getColor(d.common_iot_main_blue), list.get(i11).intValue());
            colorPointView.setOnClickListener(this);
            colorPointView.setTag(Integer.valueOf(i11));
            this.f64932d.rightMargin = i11 == 0 ? 0 : b.a(getContext(), 10.0d);
            this.f64930b.add(colorPointView);
            addView(colorPointView, this.f64932d);
            i11++;
        }
    }

    public void setOnColorListCheckedListener(a aVar) {
        this.f64931c = aVar;
    }

    public ColorListView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ColorListView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        a();
    }
}

package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBottomTimePickerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f31497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LayoutTrvSunriseOffsetPickBinding f31498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f31499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LayoutTrvSunsetOffsetPickBinding f31500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f31501e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LayoutTrvTimeCombinePickBinding f31502f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f31503g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f31504i;

    protected FragmentBottomTimePickerBinding(Object obj, View view, int i11, TextView textView, LayoutTrvSunriseOffsetPickBinding layoutTrvSunriseOffsetPickBinding, TextView textView2, LayoutTrvSunsetOffsetPickBinding layoutTrvSunsetOffsetPickBinding, TextView textView3, LayoutTrvTimeCombinePickBinding layoutTrvTimeCombinePickBinding, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f31497a = textView;
        this.f31498b = layoutTrvSunriseOffsetPickBinding;
        this.f31499c = textView2;
        this.f31500d = layoutTrvSunsetOffsetPickBinding;
        this.f31501e = textView3;
        this.f31502f = layoutTrvTimeCombinePickBinding;
        this.f31503g = textView4;
        this.f31504i = textView5;
    }
}

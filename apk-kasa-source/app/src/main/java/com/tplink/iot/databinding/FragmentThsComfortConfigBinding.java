package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.ths.ComfortRangeView;
import com.tplink.iot.widget.ths.THSComfortRangeControlView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentThsComfortConfigBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final THSComfortRangeControlView f35830a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final THSComfortRangeControlView f35831b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ComfortRangeView f35832c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f35833d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f35834e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f35835f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35836g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f35837i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f35838k;

    protected FragmentThsComfortConfigBinding(Object obj, View view, int i11, THSComfortRangeControlView tHSComfortRangeControlView, THSComfortRangeControlView tHSComfortRangeControlView2, ComfortRangeView comfortRangeView, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i11);
        this.f35830a = tHSComfortRangeControlView;
        this.f35831b = tHSComfortRangeControlView2;
        this.f35832c = comfortRangeView;
        this.f35833d = relativeLayout;
        this.f35834e = tPSwitchCompat;
        this.f35835f = textView;
        this.f35836g = textView2;
        this.f35837i = textView3;
        this.f35838k = textView4;
    }
}

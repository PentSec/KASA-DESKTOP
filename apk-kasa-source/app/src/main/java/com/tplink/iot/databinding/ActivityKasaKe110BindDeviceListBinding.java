package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaKe110BindDeviceListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RecyclerView f27326a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27327b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f27328c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TitleBarView f27329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f27330e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f27331f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final LinearLayout f27332g;

    protected ActivityKasaKe110BindDeviceListBinding(Object obj, View view, int i11, RecyclerView recyclerView, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TitleBarView titleBarView, TextView textView, TextView textView2, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f27326a = recyclerView;
        this.f27327b = relativeLayout;
        this.f27328c = tPSwitchCompat;
        this.f27329d = titleBarView;
        this.f27330e = textView;
        this.f27331f = textView2;
        this.f27332g = linearLayout;
    }
}

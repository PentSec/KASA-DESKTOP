package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentBindTrvListBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f31433a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f31434b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RecyclerView f31435c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f31436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f31437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TitleBarView f31438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f31439g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f31440i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f31441k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31442o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f31443p;

    protected FragmentBindTrvListBinding(Object obj, View view, int i11, ImageView imageView, ImageView imageView2, RecyclerView recyclerView, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TitleBarView titleBarView, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout, ConstraintLayout constraintLayout) {
        super(obj, view, i11);
        this.f31433a = imageView;
        this.f31434b = imageView2;
        this.f31435c = recyclerView;
        this.f31436d = relativeLayout;
        this.f31437e = tPSwitchCompat;
        this.f31438f = titleBarView;
        this.f31439g = textView;
        this.f31440i = textView2;
        this.f31441k = textView3;
        this.f31442o = linearLayout;
        this.f31443p = constraintLayout;
    }
}

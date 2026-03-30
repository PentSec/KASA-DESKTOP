package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.CameraLoadingView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWhiteLampConfigBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final SeekBar f30592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f30593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30594c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f30596e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final CameraLoadingView f30598g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f30599i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30600k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f30601o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextView f30602p;

    protected ActivityWhiteLampConfigBinding(Object obj, View view, int i11, SeekBar seekBar, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, CameraLoadingView cameraLoadingView, LinearLayout linearLayout, RelativeLayout relativeLayout, TextView textView6, TextView textView7) {
        super(obj, view, i11);
        this.f30592a = seekBar;
        this.f30593b = textView;
        this.f30594c = textView2;
        this.f30595d = textView3;
        this.f30596e = textView4;
        this.f30597f = textView5;
        this.f30598g = cameraLoadingView;
        this.f30599i = linearLayout;
        this.f30600k = relativeLayout;
        this.f30601o = textView6;
        this.f30602p = textView7;
    }
}

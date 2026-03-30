package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPowerProtectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f28772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f28773b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f28774c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final SeekBar f28775d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f28776e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f28777f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f28778g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f28779i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f28780k;

    protected ActivityPowerProtectionBinding(Object obj, View view, int i11, View view2, TextView textView, RelativeLayout relativeLayout, SeekBar seekBar, TPSwitchCompat tPSwitchCompat, TextView textView2, TextView textView3, TextView textView4, TextView textView5) {
        super(obj, view, i11);
        this.f28772a = view2;
        this.f28773b = textView;
        this.f28774c = relativeLayout;
        this.f28775d = seekBar;
        this.f28776e = tPSwitchCompat;
        this.f28777f = textView2;
        this.f28778g = textView3;
        this.f28779i = textView4;
        this.f28780k = textView5;
    }
}

package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTrvEarlyStartBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f30315a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f30316b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f30317c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f30318d;

    protected ActivityTrvEarlyStartBinding(Object obj, View view, int i11, ImageView imageView, TPSwitchCompat tPSwitchCompat, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30315a = imageView;
        this.f30316b = tPSwitchCompat;
        this.f30317c = textView;
        this.f30318d = textView2;
    }
}

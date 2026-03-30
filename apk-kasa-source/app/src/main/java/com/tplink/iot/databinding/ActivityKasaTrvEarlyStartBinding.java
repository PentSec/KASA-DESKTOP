package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvEarlyStartBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final PAGView f27649a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27650b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f27651c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27652d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27653e;

    protected ActivityKasaTrvEarlyStartBinding(Object obj, View view, int i11, PAGView pAGView, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TextViewPlus textViewPlus, TextViewPlus textViewPlus2) {
        super(obj, view, i11);
        this.f27649a = pAGView;
        this.f27650b = relativeLayout;
        this.f27651c = tPSwitchCompat;
        this.f27652d = textViewPlus;
        this.f27653e = textViewPlus2;
    }
}

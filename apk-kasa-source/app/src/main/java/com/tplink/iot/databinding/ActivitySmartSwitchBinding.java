package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivitySmartSwitchBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f29801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f29804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f29805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f29806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f29807g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f29808i;

    protected ActivitySmartSwitchBinding(Object obj, View view, int i11, View view2, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ImageView imageView, TPSwitchCompat tPSwitchCompat, TPSwitchCompat tPSwitchCompat2, TextViewPlus textViewPlus) {
        super(obj, view, i11);
        this.f29801a = view2;
        this.f29802b = linearLayout;
        this.f29803c = linearLayout2;
        this.f29804d = linearLayout3;
        this.f29805e = imageView;
        this.f29806f = tPSwitchCompat;
        this.f29807g = tPSwitchCompat2;
        this.f29808i = textViewPlus;
    }
}

package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.devices.trv.viewmodel.TRVSettingsViewModel;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvNightModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final View f27671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final View f27672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27675e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27676f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final ConstraintLayout f27677g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final ImageView f27678i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f27679k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f27680o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27681p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f27682q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f27683r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Bindable
    protected TRVSettingsViewModel f27684s;

    protected ActivityKasaTrvNightModeBinding(Object obj, View view, int i11, View view2, View view3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextViewPlus textViewPlus, TextViewPlus textViewPlus2, ConstraintLayout constraintLayout3, ImageView imageView, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TextViewPlus textViewPlus3, TextViewPlus textViewPlus4) {
        super(obj, view, i11);
        this.f27671a = view2;
        this.f27672b = view3;
        this.f27673c = constraintLayout;
        this.f27674d = constraintLayout2;
        this.f27675e = textViewPlus;
        this.f27676f = textViewPlus2;
        this.f27677g = constraintLayout3;
        this.f27678i = imageView;
        this.f27679k = relativeLayout;
        this.f27680o = tPSwitchCompat;
        this.f27681p = textViewPlus3;
        this.f27682q = textViewPlus4;
    }
}

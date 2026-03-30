package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;
import com.tplink.libtpcontrols.materialnormalcompat.swicth.TPSwitchCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityTrvSetShutdownModeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f30360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f30361b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioGroup f30362c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RelativeLayout f30363d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPSwitchCompat f30364e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f30365f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f30366g;

    protected ActivityTrvSetShutdownModeBinding(Object obj, View view, int i11, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, RadioGroup radioGroup, RelativeLayout relativeLayout, TPSwitchCompat tPSwitchCompat, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f30360a = tPRadioButton;
        this.f30361b = tPRadioButton2;
        this.f30362c = radioGroup;
        this.f30363d = relativeLayout;
        this.f30364e = tPSwitchCompat;
        this.f30365f = textView;
        this.f30366g = textView2;
    }
}

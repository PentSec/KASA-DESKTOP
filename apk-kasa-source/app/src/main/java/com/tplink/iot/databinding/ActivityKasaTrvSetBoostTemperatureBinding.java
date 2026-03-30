package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.titlebar.TitleBarView;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaTrvSetBoostTemperatureBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RadioGroup f27766a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27767b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27768c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27769d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27770e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27771f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f27772g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TitleBarView f27773i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f27774k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NonNull
    public final TextView f27775o;

    protected ActivityKasaTrvSetBoostTemperatureBinding(Object obj, View view, int i11, RadioGroup radioGroup, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, TPRadioButton tPRadioButton3, TPRadioButton tPRadioButton4, TPRadioButton tPRadioButton5, TPRadioButton tPRadioButton6, TitleBarView titleBarView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f27766a = radioGroup;
        this.f27767b = tPRadioButton;
        this.f27768c = tPRadioButton2;
        this.f27769d = tPRadioButton3;
        this.f27770e = tPRadioButton4;
        this.f27771f = tPRadioButton5;
        this.f27772g = tPRadioButton6;
        this.f27773i = titleBarView;
        this.f27774k = textView;
        this.f27775o = textView2;
    }
}

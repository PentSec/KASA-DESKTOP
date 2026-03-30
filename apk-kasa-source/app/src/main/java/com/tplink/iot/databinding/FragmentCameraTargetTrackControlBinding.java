package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCameraTargetTrackControlBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final LinearLayout f31859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioGroup f31860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioButton f31861c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioButton f31862d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioButton f31863e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31864f;

    protected FragmentCameraTargetTrackControlBinding(Object obj, View view, int i11, LinearLayout linearLayout, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3) {
        super(obj, view, i11);
        this.f31859a = linearLayout;
        this.f31860b = radioGroup;
        this.f31861c = radioButton;
        this.f31862d = radioButton2;
        this.f31863e = radioButton3;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}

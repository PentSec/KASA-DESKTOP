package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.BulbBrightnessViewV2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentTurnOnCustomLightingBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f35969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f35970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioGroup f35971c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioButton f35972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioButton f35973e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final BulbBrightnessViewV2 f35974f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextView f35975g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f35976i;

    protected FragmentTurnOnCustomLightingBinding(Object obj, View view, int i11, ImageView imageView, LinearLayout linearLayout, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2, BulbBrightnessViewV2 bulbBrightnessViewV2, TextView textView) {
        super(obj, view, i11);
        this.f35969a = imageView;
        this.f35970b = linearLayout;
        this.f35971c = radioGroup;
        this.f35972d = radioButton;
        this.f35973e = radioButton2;
        this.f35974f = bulbBrightnessViewV2;
        this.f35975g = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}

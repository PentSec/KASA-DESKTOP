package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.viewgroup.RangeableLabelSeekbar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityAutoLightControlCustomBrightnessBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f25616a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioGroup f25617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioButton f25618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioButton f25619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioButton f25620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RadioButton f25621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RangeableLabelSeekbar f25622g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final TextView f25623i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextView f25624k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f25625o;

    protected ActivityAutoLightControlCustomBrightnessBinding(Object obj, View view, int i11, ImageView imageView, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RangeableLabelSeekbar rangeableLabelSeekbar, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f25616a = imageView;
        this.f25617b = radioGroup;
        this.f25618c = radioButton;
        this.f25619d = radioButton2;
        this.f25620e = radioButton3;
        this.f25621f = radioButton4;
        this.f25622g = rangeableLabelSeekbar;
        this.f25623i = textView;
        this.f25624k = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}

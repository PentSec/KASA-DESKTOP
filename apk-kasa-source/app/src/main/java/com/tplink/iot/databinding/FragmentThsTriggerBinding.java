package com.tplink.iot.databinding;

import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.viewgroup.RangeableLabelSeekbar;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentThsTriggerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final RadioGroup f35892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final RadioButton f35893b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final RadioButton f35894c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioButton f35895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final RadioButton f35896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final RangeableLabelSeekbar f35897f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final RangeableLabelSeekbar f35898g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final RangeableLabelSeekbar f35899i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final RangeableLabelSeekbar f35900k;

    protected FragmentThsTriggerBinding(Object obj, View view, int i11, RadioGroup radioGroup, RadioButton radioButton, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RangeableLabelSeekbar rangeableLabelSeekbar, RangeableLabelSeekbar rangeableLabelSeekbar2, RangeableLabelSeekbar rangeableLabelSeekbar3, RangeableLabelSeekbar rangeableLabelSeekbar4) {
        super(obj, view, i11);
        this.f35892a = radioGroup;
        this.f35893b = radioButton;
        this.f35894c = radioButton2;
        this.f35895d = radioButton3;
        this.f35896e = radioButton4;
        this.f35897f = rangeableLabelSeekbar;
        this.f35898g = rangeableLabelSeekbar2;
        this.f35899i = rangeableLabelSeekbar3;
        this.f35900k = rangeableLabelSeekbar4;
    }
}

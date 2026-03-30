package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.kasadevices.kasatrv.viewmodel.TRVSmartControlScheduleViewModel;
import com.tplink.iot.widget.trv.CircleScheduleEditView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentScheduleRuleClockBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f34656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final CircleScheduleEditView f34657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f34659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final ImageView f34660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34661f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f34662g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NonNull
    public final LinearLayout f34663i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f34664k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Bindable
    protected TRVSmartControlScheduleViewModel f34665o;

    protected FragmentScheduleRuleClockBinding(Object obj, View view, int i11, FrameLayout frameLayout, CircleScheduleEditView circleScheduleEditView, LinearLayout linearLayout, TextViewPlus textViewPlus, ImageView imageView, LinearLayout linearLayout2, TextViewPlus textViewPlus2, LinearLayout linearLayout3, TextViewPlus textViewPlus3) {
        super(obj, view, i11);
        this.f34656a = frameLayout;
        this.f34657b = circleScheduleEditView;
        this.f34658c = linearLayout;
        this.f34659d = textViewPlus;
        this.f34660e = imageView;
        this.f34661f = linearLayout2;
        this.f34662g = textViewPlus2;
        this.f34663i = linearLayout3;
        this.f34664k = textViewPlus3;
    }
}

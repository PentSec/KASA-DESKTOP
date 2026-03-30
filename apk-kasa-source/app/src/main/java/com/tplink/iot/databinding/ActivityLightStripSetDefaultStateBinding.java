package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libtpcontrols.materialnormalcompat.radio.TPRadioButton;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityLightStripSetDefaultStateBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final FrameLayout f28049a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f28050b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPRadioButton f28051c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final RadioGroup f28052d;

    protected ActivityLightStripSetDefaultStateBinding(Object obj, View view, int i11, FrameLayout frameLayout, TPRadioButton tPRadioButton, TPRadioButton tPRadioButton2, RadioGroup radioGroup) {
        super(obj, view, i11);
        this.f28049a = frameLayout;
        this.f28050b = tPRadioButton;
        this.f28051c = tPRadioButton2;
        this.f28052d = radioGroup;
    }
}

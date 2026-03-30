package com.tplink.iot.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.devices.wifiswitch.widget.BrightnessControllerView;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;

/* JADX INFO: loaded from: classes4.dex */
public abstract class LayoutBrightnessControllerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final BrightnessControllerView f36861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final SimpleTextSwitcher f36862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TPCheckboxCompat f36863c;

    protected LayoutBrightnessControllerBinding(Object obj, View view, int i11, BrightnessControllerView brightnessControllerView, SimpleTextSwitcher simpleTextSwitcher, TPCheckboxCompat tPCheckboxCompat) {
        super(obj, view, i11);
        this.f36861a = brightnessControllerView;
        this.f36862b = simpleTextSwitcher;
        this.f36863c = tPCheckboxCompat;
    }
}

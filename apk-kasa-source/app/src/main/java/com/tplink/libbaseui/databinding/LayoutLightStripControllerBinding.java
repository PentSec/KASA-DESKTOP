package com.tplink.libbaseui.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.colorbulb.SimpleTextSwitcher;
import com.tplink.libbaseui.base.widget.lightstrip.LightStripBrightnessController;
import com.tplink.libtpcontrols.materialnormalcompat.checkbox.TPCheckboxCompat;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LayoutLightStripControllerBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final SimpleTextSwitcher f65340a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPCheckboxCompat f65341b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final LightStripBrightnessController f65342c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f65343d;

    protected LayoutLightStripControllerBinding(Object obj, View view, int i11, SimpleTextSwitcher simpleTextSwitcher, TPCheckboxCompat tPCheckboxCompat, LightStripBrightnessController lightStripBrightnessController, TextView textView) {
        super(obj, view, i11);
        this.f65340a = simpleTextSwitcher;
        this.f65341b = tPCheckboxCompat;
        this.f65342c = lightStripBrightnessController;
        this.f65343d = textView;
    }
}

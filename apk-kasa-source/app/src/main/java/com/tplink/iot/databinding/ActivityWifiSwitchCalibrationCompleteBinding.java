package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityWifiSwitchCalibrationCompleteBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f30646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f30647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PAGView f30648c;

    protected ActivityWifiSwitchCalibrationCompleteBinding(Object obj, View view, int i11, TextView textView, ImageView imageView, PAGView pAGView) {
        super(obj, view, i11);
        this.f30646a = textView;
        this.f30647b = imageView;
        this.f30648c = pAGView;
    }
}

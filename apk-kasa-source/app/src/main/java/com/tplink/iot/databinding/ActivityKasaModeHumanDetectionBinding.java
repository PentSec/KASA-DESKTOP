package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.NoninteractiveCheckBox;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaModeHumanDetectionBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NoninteractiveCheckBox f27445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f27446b;

    protected ActivityKasaModeHumanDetectionBinding(Object obj, View view, int i11, NoninteractiveCheckBox noninteractiveCheckBox, ImageView imageView) {
        super(obj, view, i11);
        this.f27445a = noninteractiveCheckBox;
        this.f27446b = imageView;
    }
}

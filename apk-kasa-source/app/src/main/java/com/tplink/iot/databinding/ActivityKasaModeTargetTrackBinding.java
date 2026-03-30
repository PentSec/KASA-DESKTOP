package com.tplink.iot.databinding;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.NoninteractiveCheckBox;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityKasaModeTargetTrackBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final NoninteractiveCheckBox f27507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f27508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f27509c;

    protected ActivityKasaModeTargetTrackBinding(Object obj, View view, int i11, NoninteractiveCheckBox noninteractiveCheckBox, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f27507a = noninteractiveCheckBox;
        this.f27508b = textView;
        this.f27509c = textView2;
    }
}

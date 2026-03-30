package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentWifiSwitchDimmingJudgeBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f36043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PAGView f36044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PAGView f36045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f36046d;

    protected FragmentWifiSwitchDimmingJudgeBinding(Object obj, View view, int i11, ImageView imageView, PAGView pAGView, PAGView pAGView2, TextView textView) {
        super(obj, view, i11);
        this.f36043a = imageView;
        this.f36044b = pAGView;
        this.f36045c = pAGView2;
        this.f36046d = textView;
    }
}

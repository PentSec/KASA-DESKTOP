package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.PointTextView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentPowerProtectionHelpBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f33825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final PointTextView f33826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final PointTextView f33827c;

    protected FragmentPowerProtectionHelpBinding(Object obj, View view, int i11, ImageView imageView, PointTextView pointTextView, PointTextView pointTextView2) {
        super(obj, view, i11);
        this.f33825a = imageView;
        this.f33826b = pointTextView;
        this.f33827c = pointTextView2;
    }
}

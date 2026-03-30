package com.tplink.iot.databinding;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityCameraPreviewEmptyBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TextView f26125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f26126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f26127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final PAGView f26128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final LinearLayout f26129e;

    protected ActivityCameraPreviewEmptyBinding(Object obj, View view, int i11, TextView textView, TextView textView2, TextView textView3, PAGView pAGView, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f26125a = textView;
        this.f26126b = textView2;
        this.f26127c = textView3;
        this.f26128d = pAGView;
        this.f26129e = linearLayout;
    }
}

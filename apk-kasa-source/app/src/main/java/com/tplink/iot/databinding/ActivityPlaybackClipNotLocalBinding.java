package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityPlaybackClipNotLocalBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f28722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28723b;

    protected ActivityPlaybackClipNotLocalBinding(Object obj, View view, int i11, ImageView imageView, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f28722a = imageView;
        this.f28723b = linearLayout;
    }
}

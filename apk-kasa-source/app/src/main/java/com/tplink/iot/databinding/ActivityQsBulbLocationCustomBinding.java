package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.databinding.ViewDataBinding;
import com.tplink.iot.widget.FlowTagLayout;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ActivityQsBulbLocationCustomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f28900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FlowTagLayout f28901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f28902c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f28903d;

    protected ActivityQsBulbLocationCustomBinding(Object obj, View view, int i11, DrawableEditText drawableEditText, FlowTagLayout flowTagLayout, ImageView imageView, LinearLayout linearLayout) {
        super(obj, view, i11);
        this.f28900a = drawableEditText;
        this.f28901b = flowTagLayout;
        this.f28902c = imageView;
        this.f28903d = linearLayout;
    }
}

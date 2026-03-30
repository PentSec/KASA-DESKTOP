package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentButtonInstallGuideBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final ImageView f31519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TextView f31520b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f31521c;

    protected FragmentButtonInstallGuideBinding(Object obj, View view, int i11, ImageView imageView, TextView textView) {
        super(obj, view, i11);
        this.f31519a = imageView;
        this.f31520b = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}

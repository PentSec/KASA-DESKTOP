package com.tplink.iot.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.DrawableEditText;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentCommonRenameBottomBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final DrawableEditText f32455a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final ImageView f32456b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f32457c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final TextView f32458d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f32459e;

    protected FragmentCommonRenameBottomBinding(Object obj, View view, int i11, DrawableEditText drawableEditText, ImageView imageView, TextView textView, TextView textView2) {
        super(obj, view, i11);
        this.f32455a = drawableEditText;
        this.f32456b = imageView;
        this.f32457c = textView;
        this.f32458d = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}

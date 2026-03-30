package com.tplink.iot.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.libbaseui.base.widget.TPRefreshableButton2;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaSubgQsFirmwareRestartGuideBinding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButton2 f33186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final FrameLayout f33187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final ImageView f33188c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final LinearLayout f33189d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextView f33190e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33191f;

    protected FragmentKasaSubgQsFirmwareRestartGuideBinding(Object obj, View view, int i11, TPRefreshableButton2 tPRefreshableButton2, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i11);
        this.f33186a = tPRefreshableButton2;
        this.f33187b = frameLayout;
        this.f33188c = imageView;
        this.f33189d = linearLayout;
        this.f33190e = textView;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}

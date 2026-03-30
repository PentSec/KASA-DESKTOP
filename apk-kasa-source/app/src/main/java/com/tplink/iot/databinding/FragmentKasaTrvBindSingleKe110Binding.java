package com.tplink.iot.databinding;

import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.ViewDataBinding;
import com.tplink.hellotp.ui.TextViewPlus;
import com.tplink.iot.mfa.accountsetting.view.turnonoff.TPRefreshableButtonFullScreenWidth;

/* JADX INFO: loaded from: classes4.dex */
public abstract class FragmentKasaTrvBindSingleKe110Binding extends ViewDataBinding {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final Button f33270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NonNull
    public final TPRefreshableButtonFullScreenWidth f33271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final TextView f33272c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NonNull
    public final ImageView f33273d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final TextViewPlus f33274e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NonNull
    public final TextView f33275f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Bindable
    protected View.OnClickListener f33276g;

    protected FragmentKasaTrvBindSingleKe110Binding(Object obj, View view, int i11, Button button, TPRefreshableButtonFullScreenWidth tPRefreshableButtonFullScreenWidth, TextView textView, ImageView imageView, TextViewPlus textViewPlus, TextView textView2) {
        super(obj, view, i11);
        this.f33270a = button;
        this.f33271b = tPRefreshableButtonFullScreenWidth;
        this.f33272c = textView;
        this.f33273d = imageView;
        this.f33274e = textViewPlus;
        this.f33275f = textView2;
    }

    public abstract void d(@Nullable View.OnClickListener onClickListener);
}
